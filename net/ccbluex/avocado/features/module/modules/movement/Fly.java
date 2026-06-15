/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.movement;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.StepEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.event.async.GeneralKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.FlyMode;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.aac.AAC1910;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.aac.AAC305;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.aac.AAC316;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.aac.AAC3312;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.aac.AAC3312Glide;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.aac.AAC3313;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.blocksmc.BlocksMC;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.blocksmc.BlocksMC2;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.hypixel.BoostHypixel;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.hypixel.FreeHypixel;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.hypixel.Hypixel;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.ncp.NCP;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.ncp.OldNCP;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.Collide;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.CubeCraft;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.Fireball;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.Flag;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.FlyBlockPacket;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.HAC;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.HawkEye;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.Jetpack;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.Jump;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.KeepAlive;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.MineSecure;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.Minesucht;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.NeruxVace;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.TNTFlag;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.other.WatchCat;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.spartan.BugSpartan;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.spartan.Spartan;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.spartan.Spartan2;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.vanilla.SmoothVanilla;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.vanilla.Vanilla;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.verus.Verus;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.verus.VerusGlide;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.vulcan.Vulcan;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.vulcan.VulcanGhost;
import net.ccbluex.avocado.features.module.modules.movement.flymodes.vulcan.VulcanOld;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\bH\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u009f\u0001\u001a\u00030\u00a0\u0001H\u0016J\n\u0010\u00a1\u0001\u001a\u00030\u00a0\u0001H\u0016J\b\u0010\u00b8\u0001\u001a\u00030\u00a0\u0001J\n\u0010\u00b9\u0001\u001a\u00030\u0094\u0001H\u0002R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\u001a\u0004\b\u0018\u0010\u0019*\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b \u0010\fR\u001b\u0010\"\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b#\u0010\u001dR\u001b\u0010&\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b'\u0010\u001dR\u001b\u0010)\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b*\u0010\fR\u001b\u0010-\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b.\u0010\u001dR\u001b\u00100\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b1\u0010\u001dR\u001b\u00103\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b4\u0010\fR\u001b\u00106\u001a\u0002078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b8\u00109R\u001b\u0010<\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b>\u0010%\u001a\u0004\b=\u0010\u001dR\u001b\u0010?\u001a\u0002078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u0010;\u001a\u0004\b@\u00109R\u001b\u0010B\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bD\u0010,\u001a\u0004\bC\u0010\fR\u001b\u0010E\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bG\u0010,\u001a\u0004\bF\u0010\fR\u001b\u0010H\u001a\u0002078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bJ\u0010;\u001a\u0004\bI\u00109R\u001b\u0010K\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bM\u0010%\u001a\u0004\bL\u0010\u001dR\u001b\u0010N\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010%\u001a\u0004\bO\u0010\u001dR\u001b\u0010Q\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bS\u0010,\u001a\u0004\bR\u0010\fR\u001b\u0010T\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bV\u0010,\u001a\u0004\bU\u0010\fR\u001b\u0010W\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bY\u0010%\u001a\u0004\bX\u0010\u001dR\u001b\u0010Z\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\\\u0010%\u001a\u0004\b[\u0010\u001dR\u001b\u0010]\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b_\u0010,\u001a\u0004\b^\u0010\fR\u001b\u0010`\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bb\u0010,\u001a\u0004\ba\u0010\fR\u001b\u0010c\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\be\u0010,\u001a\u0004\bd\u0010\fR\u001b\u0010f\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bg\u0010\u0019R\u001b\u0010j\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bl\u0010%\u001a\u0004\bk\u0010\u001dR\u001b\u0010m\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bo\u0010,\u001a\u0004\bn\u0010\fR\u001b\u0010p\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\br\u0010i\u001a\u0004\bq\u0010\u0019R\u001b\u0010s\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bu\u0010,\u001a\u0004\bt\u0010\fR\u001b\u0010v\u001a\u0002078FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bx\u0010;\u001a\u0004\bw\u00109R\u001b\u0010y\u001a\u00020\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b{\u0010i\u001a\u0004\bz\u0010\u0019R\u001b\u0010|\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b~\u0010%\u001a\u0004\b}\u0010\u001dR\u0014\u0010\u007f\u001a\u00030\u0080\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001e\u0010\u0083\u0001\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0085\u0001\u0010,\u001a\u0005\b\u0084\u0001\u0010\fR\u001e\u0010\u0086\u0001\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0088\u0001\u0010\u000e\u001a\u0005\b\u0087\u0001\u0010\fR\u001e\u0010\u0089\u0001\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u008a\u0001\u0010\f\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\"\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001X\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R \u0010\u0093\u0001\u001a\u00030\u0094\u0001X\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R$\u0010\u009a\u0001\u001a\u00030\u0094\u00012\b\u0010\u0099\u0001\u001a\u00030\u0094\u0001@BX\u0086\u000e\u00a2\u0006\n\n\u0000\u001a\u0006\b\u009b\u0001\u0010\u0096\u0001R\u0010\u0010\u009c\u0001\u001a\u00030\u009d\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u00a2\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00a3\u0001\u0010\u00a4\u0001R\u0018\u0010\u00a6\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00a7\u0001\u0010\u00a4\u0001R\u0018\u0010\u00a8\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00a9\u0001\u0010\u00a4\u0001R\u0018\u0010\u00aa\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00ab\u0001\u0010\u00a4\u0001R\u0018\u0010\u00ac\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00ad\u0001\u0010\u00a4\u0001R\u0018\u0010\u00ae\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00af\u0001\u0010\u00a4\u0001R\u0018\u0010\u00b0\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00b1\u0001\u0010\u00a4\u0001R\u0018\u0010\u00b2\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00b3\u0001\u0010\u00a4\u0001R\u0018\u0010\u00b4\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00b5\u0001\u0010\u00a4\u0001R\u0018\u0010\u00b6\u0001\u001a\u00030\u00a0\u0001\u00a2\u0006\r\n\u0003\u0010\u00a5\u0001\u001a\u0006\b\u00b7\u0001\u0010\u00a4\u0001R\u0016\u0010\u00ba\u0001\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00bb\u0001\u0010\u0019R\u0017\u0010\u00bc\u0001\u001a\u00020\u00068BX\u0082\u0004\u00a2\u0006\b\u001a\u0006\b\u00bd\u0001\u0010\u00be\u0001\u00a8\u0006\u00bf\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/movement/Fly;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "flyModes", "", "Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "[Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "deprecatedMode", "showDeprecated", "", "getShowDeprecated", "()Z", "showDeprecated$delegate", "Lnet/ccbluex/avocado/config/Value;", "modesList", "modeValue", "Lnet/ccbluex/avocado/config/ListValue;", "getModeValue", "()Lnet/ccbluex/avocado/config/ListValue;", "mode", "", "getMode$delegate", "(Lnet/ccbluex/avocado/features/module/modules/movement/Fly;)Ljava/lang/Object;", "getMode", "()Ljava/lang/String;", "vanillaSpeed", "", "getVanillaSpeed", "()F", "vanillaSpeed$delegate", "vanillaKickBypass", "getVanillaKickBypass", "vanillaKickBypass$delegate", "ncpMotion", "getNcpMotion", "ncpMotion$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "aacSpeed", "getAacSpeed", "aacSpeed$delegate", "aacFast", "getAacFast", "aacFast$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "aacMotion", "getAacMotion", "aacMotion$delegate", "aacMotion2", "getAacMotion2", "aacMotion2$delegate", "hypixelBoost", "getHypixelBoost", "hypixelBoost$delegate", "hypixelBoostDelay", "", "getHypixelBoostDelay", "()I", "hypixelBoostDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "hypixelBoostTimer", "getHypixelBoostTimer", "hypixelBoostTimer$delegate", "neruxVaceTicks", "getNeruxVaceTicks", "neruxVaceTicks$delegate", "damage", "getDamage", "damage$delegate", "timerSlow", "getTimerSlow", "timerSlow$delegate", "boostTicksValue", "getBoostTicksValue", "boostTicksValue$delegate", "boostMotion", "getBoostMotion", "boostMotion$delegate", "yBoost", "getYBoost", "yBoost$delegate", "stable", "getStable", "stable$delegate", "timerSlowed", "getTimerSlowed", "timerSlowed$delegate", "boostSpeed", "getBoostSpeed", "boostSpeed$delegate", "extraBoost", "getExtraBoost", "extraBoost$delegate", "stopOnLanding", "getStopOnLanding", "stopOnLanding$delegate", "stopOnNoMove", "getStopOnNoMove", "stopOnNoMove$delegate", "debugFly", "getDebugFly", "debugFly$delegate", "pitchMode", "getPitchMode", "pitchMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "rotationPitch", "getRotationPitch", "rotationPitch$delegate", "invertYaw", "getInvertYaw", "invertYaw$delegate", "autoFireball", "getAutoFireball", "autoFireball$delegate", "swing", "getSwing", "swing$delegate", "fireballTry", "getFireballTry", "fireballTry$delegate", "fireBallThrowMode", "getFireBallThrowMode", "fireBallThrowMode$delegate", "edgeThreshold", "getEdgeThreshold", "edgeThreshold$delegate", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "getOptions", "()Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "autoJump", "getAutoJump", "autoJump$delegate", "mark", "getMark", "mark$delegate", "wasFired", "getWasFired", "setWasFired", "(Z)V", "firePosition", "Lnet/minecraft/util/BlockPos;", "getFirePosition", "()Lnet/minecraft/util/BlockPos;", "setFirePosition", "(Lnet/minecraft/util/BlockPos;)V", "jumpY", "", "getJumpY", "()D", "setJumpY", "(D)V", "value", "startY", "getStartY", "groundTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "wasFlying", "onEnable", "", "onDisable", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onTick", "getOnTick", "onTick1", "getOnTick1", "onRender3D", "getOnRender3D", "onPacket", "getOnPacket", "onBB", "getOnBB", "onJump", "getOnJump", "onStep", "getOnStep", "onMotion", "getOnMotion", "onMove", "getOnMove", "handleVanillaKickBypass", "calculateGround", "tag", "getTag", "modeModule", "getModeModule", "()Lnet/ccbluex/avocado/features/module/modules/movement/flymodes/FlyMode;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFly.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Fly.kt\nnet/ccbluex/avocado/features/module/modules/movement/Fly\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,329:1\n1#2:330\n1137#3,2:331\n3829#3:333\n4344#3,2:334\n11165#3:342\n11500#3,3:343\n1557#4:336\n1628#4,3:337\n37#5,2:340\n37#5,2:346\n22#6,7:348\n22#6,7:355\n22#6,7:362\n22#6,7:369\n22#6,7:376\n22#6,7:383\n22#6,7:390\n22#6,7:397\n22#6,7:404\n*S KotlinDebug\n*F\n+ 1 Fly.kt\nnet/ccbluex/avocado/features/module/modules/movement/Fly\n*L\n99#1:331,2\n100#1:333\n100#1:334,2\n105#1:342\n105#1:343,3\n100#1:336\n100#1:337,3\n100#1:340,2\n105#1:346,2\n220#1:348,7\n224#1:355,7\n235#1:362,7\n249#1:369,7\n255#1:376,7\n261#1:383,7\n265#1:390,7\n269#1:397,7\n273#1:404,7\n*E\n"})
public final class Fly
extends Module {
    @NotNull
    public static final Fly INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final FlyMode[] flyModes;
    @NotNull
    private static final FlyMode[] deprecatedMode;
    @NotNull
    private static final Value showDeprecated$delegate;
    @NotNull
    private static FlyMode[] modesList;
    @NotNull
    private static final ListValue modeValue;
    @NotNull
    private static final Value vanillaSpeed$delegate;
    @NotNull
    private static final Value vanillaKickBypass$delegate;
    @NotNull
    private static final FloatValue ncpMotion$delegate;
    @NotNull
    private static final FloatValue aacSpeed$delegate;
    @NotNull
    private static final BoolValue aacFast$delegate;
    @NotNull
    private static final FloatValue aacMotion$delegate;
    @NotNull
    private static final FloatValue aacMotion2$delegate;
    @NotNull
    private static final BoolValue hypixelBoost$delegate;
    @NotNull
    private static final IntValue hypixelBoostDelay$delegate;
    @NotNull
    private static final FloatValue hypixelBoostTimer$delegate;
    @NotNull
    private static final IntValue neruxVaceTicks$delegate;
    @NotNull
    private static final BoolValue damage$delegate;
    @NotNull
    private static final BoolValue timerSlow$delegate;
    @NotNull
    private static final IntValue boostTicksValue$delegate;
    @NotNull
    private static final FloatValue boostMotion$delegate;
    @NotNull
    private static final FloatValue yBoost$delegate;
    @NotNull
    private static final BoolValue stable$delegate;
    @NotNull
    private static final BoolValue timerSlowed$delegate;
    @NotNull
    private static final FloatValue boostSpeed$delegate;
    @NotNull
    private static final FloatValue extraBoost$delegate;
    @NotNull
    private static final BoolValue stopOnLanding$delegate;
    @NotNull
    private static final BoolValue stopOnNoMove$delegate;
    @NotNull
    private static final BoolValue debugFly$delegate;
    @NotNull
    private static final ListValue pitchMode$delegate;
    @NotNull
    private static final FloatValue rotationPitch$delegate;
    @NotNull
    private static final BoolValue invertYaw$delegate;
    @NotNull
    private static final ListValue autoFireball$delegate;
    @NotNull
    private static final BoolValue swing$delegate;
    @NotNull
    private static final IntValue fireballTry$delegate;
    @NotNull
    private static final ListValue fireBallThrowMode$delegate;
    @NotNull
    private static final FloatValue edgeThreshold$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final BoolValue autoJump$delegate;
    @NotNull
    private static final Value mark$delegate;
    private static boolean wasFired;
    @Nullable
    private static BlockPos firePosition;
    private static double jumpY;
    private static double startY;
    @NotNull
    private static final MSTimer groundTimer;
    private static boolean wasFlying;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onTick1;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onBB;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onStep;
    @NotNull
    private static final Unit onMotion;
    @NotNull
    private static final Unit onMove;

    private Fly() {
        super("Fly", Category.MOVEMENT, 47, false, null, null, false, false, false, false, 1016, null);
    }

    private final boolean getShowDeprecated() {
        return (Boolean)showDeprecated$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @NotNull
    public final ListValue getModeValue() {
        return modeValue;
    }

    @NotNull
    public final String getMode() {
        return (String)modeValue.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private static Object getMode$delegate(Fly fly) {
        return modeValue;
    }

    public final float getVanillaSpeed() {
        return ((Number)vanillaSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final boolean getVanillaKickBypass() {
        return (Boolean)vanillaKickBypass$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    public final float getNcpMotion() {
        return ((Number)ncpMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    public final float getAacSpeed() {
        return ((Number)aacSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    public final boolean getAacFast() {
        return (Boolean)aacFast$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    public final float getAacMotion() {
        return ((Number)aacMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    public final float getAacMotion2() {
        return ((Number)aacMotion2$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    public final boolean getHypixelBoost() {
        return (Boolean)hypixelBoost$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    public final int getHypixelBoostDelay() {
        return ((Number)hypixelBoostDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    public final float getHypixelBoostTimer() {
        return ((Number)hypixelBoostTimer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    public final int getNeruxVaceTicks() {
        return ((Number)neruxVaceTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).intValue();
    }

    public final boolean getDamage() {
        return (Boolean)damage$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    public final boolean getTimerSlow() {
        return (Boolean)timerSlow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    public final int getBoostTicksValue() {
        return ((Number)boostTicksValue$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    public final float getBoostMotion() {
        return ((Number)boostMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).floatValue();
    }

    public final float getYBoost() {
        return ((Number)yBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).floatValue();
    }

    public final boolean getStable() {
        return (Boolean)stable$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    public final boolean getTimerSlowed() {
        return (Boolean)timerSlowed$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    public final float getBoostSpeed() {
        return ((Number)boostSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[20])).floatValue();
    }

    public final float getExtraBoost() {
        return ((Number)extraBoost$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[21])).floatValue();
    }

    public final boolean getStopOnLanding() {
        return (Boolean)stopOnLanding$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[22]);
    }

    public final boolean getStopOnNoMove() {
        return (Boolean)stopOnNoMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    public final boolean getDebugFly() {
        return (Boolean)debugFly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[24]);
    }

    @NotNull
    public final String getPitchMode() {
        return (String)pitchMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25]);
    }

    public final float getRotationPitch() {
        return ((Number)rotationPitch$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[26])).floatValue();
    }

    public final boolean getInvertYaw() {
        return (Boolean)invertYaw$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[27]);
    }

    @NotNull
    public final String getAutoFireball() {
        return (String)autoFireball$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28]);
    }

    public final boolean getSwing() {
        return (Boolean)swing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[29]);
    }

    public final int getFireballTry() {
        return ((Number)fireballTry$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[30])).intValue();
    }

    @NotNull
    public final String getFireBallThrowMode() {
        return (String)fireBallThrowMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[31]);
    }

    public final float getEdgeThreshold() {
        return ((Number)edgeThreshold$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[32])).floatValue();
    }

    @NotNull
    public final RotationSettings getOptions() {
        return options;
    }

    public final boolean getAutoJump() {
        return (Boolean)autoJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[33]);
    }

    private final boolean getMark() {
        return (Boolean)mark$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[34]);
    }

    public final boolean getWasFired() {
        return wasFired;
    }

    public final void setWasFired(boolean bl) {
        wasFired = bl;
    }

    @Nullable
    public final BlockPos getFirePosition() {
        return firePosition;
    }

    public final void setFirePosition(@Nullable BlockPos blockPos) {
        firePosition = blockPos;
    }

    public final double getJumpY() {
        return jumpY;
    }

    public final void setJumpY(double d2) {
        jumpY = d2;
    }

    public final double getStartY() {
        return startY;
    }

    @Override
    public void onEnable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        startY = thePlayer.posY;
        jumpY = thePlayer.posY;
        wasFlying = this.getMc().thePlayer.capabilities.isFlying;
        this.getModeModule().onEnable();
    }

    @Override
    public void onDisable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (!(StringsKt.startsWith$default(this.getMode(), "AAC", false, 2, null) || Intrinsics.areEqual(this.getMode(), "Hypixel") || Intrinsics.areEqual(this.getMode(), "VerusGlide") || Intrinsics.areEqual(this.getMode(), "SmoothVanilla") || Intrinsics.areEqual(this.getMode(), "Vanilla") || Intrinsics.areEqual(this.getMode(), "Rewinside") || Intrinsics.areEqual(this.getMode(), "Fireball") || Intrinsics.areEqual(this.getMode(), "Collide") || Intrinsics.areEqual(this.getMode(), "Jump"))) {
            if (Intrinsics.areEqual(this.getMode(), "CubeCraft")) {
                PlayerExtensionKt.stopXZ(thePlayer);
            } else {
                PlayerExtensionKt.stop(thePlayer);
            }
        }
        wasFired = false;
        firePosition = null;
        thePlayer.capabilities.isFlying = wasFlying;
        this.getMc().timer.timerSpeed = 1.0f;
        thePlayer.speedInAir = 0.02f;
        this.getModeModule().onDisable();
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnTick1() {
        return onTick1;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnBB() {
        return onBB;
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnStep() {
        return onStep;
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    public final void handleVanillaKickBypass() {
        double posY;
        if (!this.getVanillaKickBypass() || !groundTimer.hasTimePassed(1000)) {
            return;
        }
        double ground = this.calculateGround() + 0.5;
        for (posY = this.getMc().thePlayer.posY; posY > ground; posY -= 8.0) {
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, posY, this.getMc().thePlayer.posZ, true), false, 2, null);
            if (posY - 8.0 < ground) break;
        }
        PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, ground, this.getMc().thePlayer.posZ, true), false, 2, null);
        for (posY = ground; posY < this.getMc().thePlayer.posY; posY += 8.0) {
            PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, posY, this.getMc().thePlayer.posZ, true), false, 2, null);
            if (posY + 8.0 > this.getMc().thePlayer.posY) break;
        }
        PacketUtils.sendPacket$default(new C03PacketPlayer.C04PacketPlayerPosition(this.getMc().thePlayer.posX, this.getMc().thePlayer.posY, this.getMc().thePlayer.posZ, true), false, 2, null);
        groundTimer.reset();
    }

    private final double calculateGround() {
        AxisAlignedBB playerBoundingBox = this.getMc().thePlayer.getEntityBoundingBox();
        double blockHeight = 0.05;
        for (double ground = this.getMc().thePlayer.posY; ground > 0.0; ground -= blockHeight) {
            AxisAlignedBB customBox = AxisAlignedBB.fromBounds(playerBoundingBox.maxX, ground + blockHeight, playerBoundingBox.maxZ, playerBoundingBox.minX, ground, playerBoundingBox.minZ);
            if (!this.getMc().theWorld.checkBlockCollision(customBox)) continue;
            if (blockHeight <= 0.05) {
                return ground + blockHeight;
            }
            ground += blockHeight;
            blockHeight = 0.05;
        }
        return 0.0;
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getMode();
    }

    private final FlyMode getModeModule() {
        FlyMode flyMode;
        block1: {
            FlyMode[] flyModeArray = flyModes;
            int n = flyModeArray.length;
            for (int j = 0; j < n; ++j) {
                FlyMode flyMode2;
                FlyMode it = flyMode2 = flyModeArray[j];
                boolean bl = false;
                if (!Intrinsics.areEqual(it.getModeName(), INSTANCE.getMode())) continue;
                flyMode = flyMode2;
                break block1;
            }
            flyMode = null;
        }
        Intrinsics.checkNotNull(flyMode);
        return flyMode;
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
        FlyMode[] $this$first$iv;
        ListValue listValue;
        block4: {
            FlyMode[] flyModeArray = modesList;
            listValue = modeValue;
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
        listValue = modeValue;
        boolean $i$f$filter = false;
        void var3_5 = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (FlyMode element$iv$iv : $this$filterTo$iv$iv) {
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
            FlyMode element$iv$iv;
            element$iv$iv = (FlyMode)item$iv$iv;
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

    private static final boolean vanillaSpeed_delegate$lambda$5() {
        String[] stringArray = new String[]{"Vanilla", "KeepAlive", "MineSecure", "BugSpartan"};
        return ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    private static final boolean vanillaKickBypass_delegate$lambda$6() {
        String[] stringArray = new String[]{"Vanilla", "SmoothVanilla"};
        return ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    private static final boolean ncpMotion_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "NCP");
    }

    private static final boolean aacSpeed_delegate$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AAC1.9.10");
    }

    private static final boolean aacFast_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AAC3.0.5");
    }

    private static final boolean aacMotion_delegate$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AAC3.3.12");
    }

    private static final boolean aacMotion2_delegate$lambda$11() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AAC3.3.13");
    }

    private static final boolean hypixelBoost_delegate$lambda$12() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Hypixel");
    }

    private static final boolean hypixelBoostDelay_delegate$lambda$13() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Hypixel") && INSTANCE.getHypixelBoost();
    }

    private static final boolean hypixelBoostTimer_delegate$lambda$14() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Hypixel") && INSTANCE.getHypixelBoost();
    }

    private static final boolean neruxVaceTicks_delegate$lambda$15() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "NeruxVace");
    }

    private static final boolean damage_delegate$lambda$16() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Verus");
    }

    private static final boolean timerSlow_delegate$lambda$17() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Verus");
    }

    private static final boolean boostTicksValue_delegate$lambda$18() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Verus");
    }

    private static final boolean boostMotion_delegate$lambda$19() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Verus");
    }

    private static final boolean yBoost_delegate$lambda$20() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Verus");
    }

    private static final boolean stable_delegate$lambda$21() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean timerSlowed_delegate$lambda$22() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean boostSpeed_delegate$lambda$23() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean extraBoost_delegate$lambda$24() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean stopOnLanding_delegate$lambda$25() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean stopOnNoMove_delegate$lambda$26() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean debugFly_delegate$lambda$27() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") || Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC2");
    }

    private static final boolean pitchMode_delegate$lambda$28() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean rotationPitch_delegate$lambda$29() {
        return !Intrinsics.areEqual(INSTANCE.getPitchMode(), "Smart") && Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean invertYaw_delegate$lambda$30() {
        return !Intrinsics.areEqual(INSTANCE.getPitchMode(), "Smart") && Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean autoFireball_delegate$lambda$31() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean swing_delegate$lambda$32() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean fireballTry_delegate$lambda$33() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean fireBallThrowMode_delegate$lambda$34() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean edgeThreshold_delegate$lambda$35() {
        return Intrinsics.areEqual(INSTANCE.getFireBallThrowMode(), "Edge") && Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean options$lambda$36() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final boolean autoJump_delegate$lambda$37() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Fireball");
    }

    private static final Unit onUpdate$lambda$38(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onUpdate();
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$39(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.getModeModule().onTick();
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$40(Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!INSTANCE.getMark() || Intrinsics.areEqual(INSTANCE.getMode(), "Vanilla") || Intrinsics.areEqual(INSTANCE.getMode(), "SmoothVanilla")) {
            return Unit.INSTANCE;
        }
        double y = startY + 2.0 + (Intrinsics.areEqual(INSTANCE.getMode(), "BoostHypixel") ? 0.42 : 0.0);
        RenderUtils.INSTANCE.drawPlatform(y, Fly.INSTANCE.getMc().thePlayer.getEntityBoundingBox().maxY < y ? new Color(0, 255, 0, 90) : new Color(255, 0, 0, 90), 1.0);
        INSTANCE.getModeModule().onRender3D(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$41(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Fly.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onPacket(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onBB$lambda$42(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Fly.INSTANCE.getMc().thePlayer == null) {
            return Unit.INSTANCE;
        }
        INSTANCE.getModeModule().onBB(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onJump$lambda$43(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        INSTANCE.getModeModule().onJump(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onStep$lambda$44(StepEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        INSTANCE.getModeModule().onStep(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onMotion$lambda$45(MotionEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        INSTANCE.getModeModule().onMotion(event2);
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$46(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        INSTANCE.getModeModule().onMove(event2);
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
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Fly.class, "showDeprecated", "getShowDeprecated()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "vanillaSpeed", "getVanillaSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "vanillaKickBypass", "getVanillaKickBypass()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "ncpMotion", "getNcpMotion()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "aacSpeed", "getAacSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "aacFast", "getAacFast()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "aacMotion", "getAacMotion()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "aacMotion2", "getAacMotion2()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "hypixelBoost", "getHypixelBoost()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "hypixelBoostDelay", "getHypixelBoostDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "hypixelBoostTimer", "getHypixelBoostTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "neruxVaceTicks", "getNeruxVaceTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "damage", "getDamage()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "timerSlow", "getTimerSlow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "boostTicksValue", "getBoostTicksValue()I", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "boostMotion", "getBoostMotion()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "yBoost", "getYBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "stable", "getStable()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "timerSlowed", "getTimerSlowed()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "boostSpeed", "getBoostSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "extraBoost", "getExtraBoost()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "stopOnLanding", "getStopOnLanding()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "stopOnNoMove", "getStopOnNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "debugFly", "getDebugFly()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "pitchMode", "getPitchMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "rotationPitch", "getRotationPitch()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "invertYaw", "getInvertYaw()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "autoFireball", "getAutoFireball()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "fireballTry", "getFireballTry()I", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "fireBallThrowMode", "getFireBallThrowMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "edgeThreshold", "getEdgeThreshold()F", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "autoJump", "getAutoJump()Z", 0)), Reflection.property1(new PropertyReference1Impl(Fly.class, "mark", "getMark()Z", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new Fly();
        objectArray = new FlyMode[]{Vanilla.INSTANCE, SmoothVanilla.INSTANCE, NCP.INSTANCE, OldNCP.INSTANCE, AAC1910.INSTANCE, AAC305.INSTANCE, AAC316.INSTANCE, AAC3312.INSTANCE, AAC3312Glide.INSTANCE, AAC3313.INSTANCE, CubeCraft.INSTANCE, Hypixel.INSTANCE, BoostHypixel.INSTANCE, FreeHypixel.INSTANCE, NeruxVace.INSTANCE, Minesucht.INSTANCE, BlocksMC.INSTANCE, BlocksMC2.INSTANCE, Spartan.INSTANCE, Spartan2.INSTANCE, BugSpartan.INSTANCE, Vulcan.INSTANCE, VulcanOld.INSTANCE, VulcanGhost.INSTANCE, Verus.INSTANCE, VerusGlide.INSTANCE, MineSecure.INSTANCE, HawkEye.INSTANCE, HAC.INSTANCE, WatchCat.INSTANCE, FlyBlockPacket.INSTANCE, TNTFlag.INSTANCE, Jetpack.INSTANCE, KeepAlive.INSTANCE, Collide.INSTANCE, Jump.INSTANCE, Flag.INSTANCE, Fireball.INSTANCE};
        flyModes = objectArray;
        objectArray = new FlyMode[]{Spartan.INSTANCE, Spartan2.INSTANCE, BugSpartan.INSTANCE, MineSecure.INSTANCE, HawkEye.INSTANCE, HAC.INSTANCE, WatchCat.INSTANCE, NeruxVace.INSTANCE, Minesucht.INSTANCE, BlocksMC.INSTANCE, BlocksMC2.INSTANCE, Hypixel.INSTANCE, BoostHypixel.INSTANCE, FreeHypixel.INSTANCE, NCP.INSTANCE, OldNCP.INSTANCE, AAC1910.INSTANCE, AAC305.INSTANCE, AAC316.INSTANCE, AAC3312.INSTANCE, AAC3312Glide.INSTANCE, AAC3313.INSTANCE, CubeCraft.INSTANCE};
        deprecatedMode = objectArray;
        showDeprecated$delegate = Configurable.boolean$default(INSTANCE, "DeprecatedMode", true, null, 4, null).onChanged(Fly::showDeprecated_delegate$lambda$3);
        modesList = flyModes;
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
        Object $this$toTypedArray$iv = (String[])collection;
        boolean $i$f$toTypedArray = false;
        String[] thisCollection$iv = $this$toTypedArray$iv;
        modeValue = Configurable.choices$default(configurable, string, thisCollection$iv.toArray(new String[0]), "Vanilla", null, 8, null);
        vanillaSpeed$delegate = Configurable.float$default(INSTANCE, "VanillaSpeed", 2.0f, RangesKt.rangeTo(0.0f, 10.0f), null, Fly::vanillaSpeed_delegate$lambda$5, 8, null).subjective();
        vanillaKickBypass$delegate = INSTANCE.boolean("VanillaKickBypass", false, Fly::vanillaKickBypass_delegate$lambda$6).subjective();
        ncpMotion$delegate = Configurable.float$default(INSTANCE, "NCPMotion", 0.0f, RangesKt.rangeTo(0.0f, 1.0f), null, Fly::ncpMotion_delegate$lambda$7, 8, null);
        aacSpeed$delegate = Configurable.float$default(INSTANCE, "AAC1.9.10-Speed", 0.3f, RangesKt.rangeTo(0.0f, 1.0f), null, Fly::aacSpeed_delegate$lambda$8, 8, null);
        aacFast$delegate = INSTANCE.boolean("AAC3.0.5-Fast", true, Fly::aacFast_delegate$lambda$9);
        aacMotion$delegate = Configurable.float$default(INSTANCE, "AAC3.3.12-Motion", 10.0f, RangesKt.rangeTo(0.1f, 10.0f), null, Fly::aacMotion_delegate$lambda$10, 8, null);
        aacMotion2$delegate = Configurable.float$default(INSTANCE, "AAC3.3.13-Motion", 10.0f, RangesKt.rangeTo(0.1f, 10.0f), null, Fly::aacMotion2_delegate$lambda$11, 8, null);
        hypixelBoost$delegate = INSTANCE.boolean("Hypixel-Boost", true, Fly::hypixelBoost_delegate$lambda$12);
        hypixelBoostDelay$delegate = Configurable.int$default(INSTANCE, "Hypixel-BoostDelay", 1200, new IntRange(50, 2000), null, Fly::hypixelBoostDelay_delegate$lambda$13, 8, null);
        hypixelBoostTimer$delegate = Configurable.float$default(INSTANCE, "Hypixel-BoostTimer", 1.0f, RangesKt.rangeTo(0.1f, 5.0f), null, Fly::hypixelBoostTimer_delegate$lambda$14, 8, null);
        neruxVaceTicks$delegate = Configurable.int$default(INSTANCE, "NeruxVace-Ticks", 6, new IntRange(2, 20), null, Fly::neruxVaceTicks_delegate$lambda$15, 8, null);
        damage$delegate = INSTANCE.boolean("Damage", false, Fly::damage_delegate$lambda$16);
        timerSlow$delegate = INSTANCE.boolean("TimerSlow", true, Fly::timerSlow_delegate$lambda$17);
        boostTicksValue$delegate = Configurable.int$default(INSTANCE, "BoostTicks", 20, new IntRange(1, 30), null, Fly::boostTicksValue_delegate$lambda$18, 8, null);
        boostMotion$delegate = Configurable.float$default(INSTANCE, "BoostMotion", 6.5f, RangesKt.rangeTo(1.0f, 9.85f), null, Fly::boostMotion_delegate$lambda$19, 8, null);
        yBoost$delegate = Configurable.float$default(INSTANCE, "YBoost", 0.42f, RangesKt.rangeTo(0.0f, 10.0f), null, Fly::yBoost_delegate$lambda$20, 8, null);
        stable$delegate = INSTANCE.boolean("Stable", false, Fly::stable_delegate$lambda$21);
        timerSlowed$delegate = INSTANCE.boolean("TimerSlowed", true, Fly::timerSlowed_delegate$lambda$22);
        boostSpeed$delegate = Configurable.float$default(INSTANCE, "BoostSpeed", 6.0f, RangesKt.rangeTo(1.0f, 15.0f), null, Fly::boostSpeed_delegate$lambda$23, 8, null);
        extraBoost$delegate = Configurable.float$default(INSTANCE, "ExtraSpeed", 1.0f, RangesKt.rangeTo(0.0f, 2.0f), null, Fly::extraBoost_delegate$lambda$24, 8, null);
        stopOnLanding$delegate = INSTANCE.boolean("StopOnLanding", true, Fly::stopOnLanding_delegate$lambda$25);
        stopOnNoMove$delegate = INSTANCE.boolean("StopOnNoMove", false, Fly::stopOnNoMove_delegate$lambda$26);
        debugFly$delegate = INSTANCE.boolean("Debug", false, Fly::debugFly_delegate$lambda$27);
        $this$toTypedArray$iv = new String[]{"Custom", "Smart"};
        pitchMode$delegate = INSTANCE.choices("PitchMode", (String[])$this$toTypedArray$iv, "Custom", Fly::pitchMode_delegate$lambda$28);
        rotationPitch$delegate = Configurable.float$default(INSTANCE, "Pitch", 90.0f, RangesKt.rangeTo(0.0f, 90.0f), null, Fly::rotationPitch_delegate$lambda$29, 8, null);
        invertYaw$delegate = INSTANCE.boolean("InvertYaw", true, Fly::invertYaw_delegate$lambda$30);
        $this$toTypedArray$iv = new String[]{"Off", "Pick", "Spoof", "Switch"};
        autoFireball$delegate = INSTANCE.choices("AutoFireball", (String[])$this$toTypedArray$iv, "Spoof", Fly::autoFireball_delegate$lambda$31);
        swing$delegate = INSTANCE.boolean("Swing", true, Fly::swing_delegate$lambda$32);
        fireballTry$delegate = Configurable.int$default(INSTANCE, "MaxFireballTry", 1, new IntRange(0, 2), null, Fly::fireballTry_delegate$lambda$33, 8, null);
        $this$toTypedArray$iv = new String[]{"Normal", "Edge"};
        fireBallThrowMode$delegate = INSTANCE.choices("FireballThrow", (String[])$this$toTypedArray$iv, "Normal", Fly::fireBallThrowMode_delegate$lambda$34);
        edgeThreshold$delegate = Configurable.float$default(INSTANCE, "EdgeThreshold", 1.05f, RangesKt.rangeTo(1.0f, 2.0f), null, Fly::edgeThreshold_delegate$lambda$35, 8, null);
        options = new RotationSettings(INSTANCE, null, Fly::options$lambda$36, 2, null);
        autoJump$delegate = INSTANCE.boolean("AutoJump", true, Fly::autoJump_delegate$lambda$37);
        mark$delegate = Configurable.boolean$default(INSTANCE, "Mark", true, null, 4, null).subjective();
        groundTimer = new MSTimer();
        $this$toTypedArray$iv = INSTANCE;
        Function1<Event, Unit> action$iv = Fly::onUpdate$lambda$38;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onTick$lambda$39;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        ExtensionsKt.loopSequence$default(INSTANCE, null, false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        if (!Intrinsics.areEqual(Fly.INSTANCE.getMode(), "Fireball") || !Fly.INSTANCE.getWasFired()) ** GOTO lbl15
                        this.label = 1;
                        v0 = GeneralKt.waitTicks(2, this);
                        if (v0 == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl14
                    }
                    case 1: {
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl14:
                        // 2 sources

                        Fly.INSTANCE.setState(false);
lbl15:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 7, null);
        onTick1 = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onRender3D$lambda$40;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onPacket$lambda$41;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onBB$lambda$42;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBB = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onJump$lambda$43;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onStep$lambda$44;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StepEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStep = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onMotion$lambda$45;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Fly::onMove$lambda$46;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
    }
}

