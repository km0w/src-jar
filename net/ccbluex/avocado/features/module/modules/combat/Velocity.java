/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.BlockBBEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.JumpEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.exploit.Disabler;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.rotation.RaycastUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.minecraft.block.BlockAir;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u00c9\u0001\u001a\u00030\u00ca\u0001H\u0016J\n\u0010\u00cb\u0001\u001a\u00030\u00ca\u0001H\u0016J\u0013\u0010\u00d4\u0001\u001a\u00020\u000b2\b\u0010\u00d5\u0001\u001a\u00030\u00d6\u0001H\u0002J\n\u0010\u00d7\u0001\u001a\u00030\u00d8\u0001H\u0002J\u0013\u0010\u00e3\u0001\u001a\u00030\u00ca\u00012\u0007\u0010\u00e4\u0001\u001a\u00020\u000bH\u0002J\n\u0010\u00e5\u0001\u001a\u00030\u00ca\u0001H\u0002J\t\u0010\u00ee\u0001\u001a\u00020\u000bH\u0002J\u0014\u0010\u00ef\u0001\u001a\u00030\u00ca\u00012\b\u0010\u00f0\u0001\u001a\u00030\u00f1\u0001H\u0002J\u0016\u0010\u00f2\u0001\u001a\u0005\u0018\u00010\u00f3\u00012\b\b\u0002\u0010'\u001a\u00020\u000eH\u0002J\u0014\u0010\u00f4\u0001\u001a\u00030\u00ca\u00012\b\u0010\u00f5\u0001\u001a\u00030\u00d8\u0001H\u0002J\f\u0010\u00f6\u0001\u001a\u0005\u0018\u00010\u00f7\u0001H\u0002J\n\u0010\u00f8\u0001\u001a\u00030\u00ca\u0001H\u0002J\t\u0010\u00f9\u0001\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0017\u0010\u0010R\u001b\u0010\u0019\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001a\u0010\u0010R\u001b\u0010\u001c\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001d\u0010\u0010R\u001b\u0010\u001f\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b \u0010\u0010R\u001b\u0010\"\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001b\u0010'\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010\u0012\u001a\u0004\b(\u0010\u0010R\u001b\u0010*\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b+\u0010$R\u001b\u0010-\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010\u0012\u001a\u0004\b.\u0010\u0010R\u000e\u00100\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u00101\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\u0012\u001a\u0004\b2\u0010\u0010R\u001b\u00104\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010&\u001a\u0004\b5\u0010$R\u001b\u00107\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\u0012\u001a\u0004\b8\u0010\u0010R\u001b\u0010:\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b;\u0010$R\u001b\u0010=\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\u001b\u0010C\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010B\u001a\u0004\bG\u0010@R\u001b\u0010I\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010B\u001a\u0004\bJ\u0010@R\u001b\u0010L\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bN\u0010OR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u0010Q\u001a\u0004\bS\u0010OR\u001b\u0010U\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bW\u0010&\u001a\u0004\bV\u0010$R\u001b\u0010X\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bZ\u0010B\u001a\u0004\bY\u0010@R\u001b\u0010[\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b]\u0010B\u001a\u0004\b\\\u0010@R\u001b\u0010^\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b`\u0010&\u001a\u0004\b_\u0010$R\u001b\u0010a\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bc\u0010B\u001a\u0004\bb\u0010@R\u001b\u0010d\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bf\u0010B\u001a\u0004\be\u0010@R\u001b\u0010g\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bi\u0010&\u001a\u0004\bh\u0010$R\u001b\u0010j\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bl\u0010B\u001a\u0004\bk\u0010@R\u001b\u0010m\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bo\u0010&\u001a\u0004\bn\u0010$R\u001b\u0010p\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\br\u0010B\u001a\u0004\bq\u0010@R\u001a\u0010s\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bt\u0010$\"\u0004\bu\u0010vR\u001b\u0010w\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\by\u0010\u0012\u001a\u0004\bx\u0010\u0010R\u001b\u0010z\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b|\u0010B\u001a\u0004\b{\u0010@R\u001b\u0010}\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u007f\u0010\u0012\u001a\u0004\b~\u0010\u0010R\u001e\u0010\u0080\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0082\u0001\u0010&\u001a\u0005\b\u0081\u0001\u0010$R\u001e\u0010\u0083\u0001\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0085\u0001\u0010B\u001a\u0005\b\u0084\u0001\u0010@R\u0010\u0010\u0086\u0001\u001a\u00030\u0087\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0088\u0001\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0012\u001a\u0005\b\u0089\u0001\u0010\u0010R\u001e\u0010\u008b\u0001\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0012\u001a\u0005\b\u008c\u0001\u0010\u0010R\u001e\u0010\u008e\u0001\u001a\u00020M8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0090\u0001\u0010Q\u001a\u0005\b\u008f\u0001\u0010OR\u001e\u0010\u0091\u0001\u001a\u00020>8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0093\u0001\u0010B\u001a\u0005\b\u0092\u0001\u0010@R\u001e\u0010\u0094\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0096\u0001\u0010&\u001a\u0005\b\u0095\u0001\u0010$R\u001e\u0010\u0097\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0099\u0001\u0010&\u001a\u0005\b\u0098\u0001\u0010$R\u001e\u0010\u009a\u0001\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u0012\u001a\u0005\b\u009b\u0001\u0010\u0010R\u001e\u0010\u009d\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009f\u0001\u0010\t\u001a\u0005\b\u009e\u0001\u0010\u0007R\u001e\u0010\u00a0\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a2\u0001\u0010\t\u001a\u0005\b\u00a1\u0001\u0010\u0007R\u0010\u0010\u00a3\u0001\u001a\u00030\u00a4\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a5\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a6\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a7\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a8\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00a9\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u00aa\u0001\u001a\u00030\u00ab\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00ac\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R9\u0010\u00ad\u0001\u001a,\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u00af\u0001\u0012\u0005\u0012\u00030\u00ab\u00010\u00ae\u0001j\u0015\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u00af\u0001\u0012\u0005\u0012\u00030\u00ab\u0001`\u00b0\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b1\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b2\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b3\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b4\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b5\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b6\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b7\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b8\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00b9\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00ba\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00bb\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00bc\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00bd\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00be\u0001\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u00bf\u0001\u001a\u000e\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u00af\u00010\u00c0\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c1\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c2\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c3\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c4\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c5\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c6\u0001\u001a\u00020>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u00c7\u0001\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00c8\u0001\u0010\u0007R\u0018\u0010\u00cc\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00cd\u0001\u0010\u00ce\u0001R\u0018\u0010\u00d0\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00d1\u0001\u0010\u00ce\u0001R\u0018\u0010\u00d2\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00d3\u0001\u0010\u00ce\u0001R\u0018\u0010\u00d9\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00da\u0001\u0010\u00ce\u0001R\u0018\u0010\u00db\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00dc\u0001\u0010\u00ce\u0001R\u0018\u0010\u00dd\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00de\u0001\u0010\u00ce\u0001R\u0018\u0010\u00df\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00e0\u0001\u0010\u00ce\u0001R\u0018\u0010\u00e1\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00e2\u0001\u0010\u00ce\u0001R\u0018\u0010\u00e6\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00e7\u0001\u0010\u00ce\u0001R\u0018\u0010\u00e8\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00e9\u0001\u0010\u00ce\u0001R\u0018\u0010\u00ea\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00eb\u0001\u0010\u00ce\u0001R\u0018\u0010\u00ec\u0001\u001a\u00030\u00ca\u0001\u00a2\u0006\r\n\u0003\u0010\u00cf\u0001\u001a\u0006\b\u00ed\u0001\u0010\u00ce\u0001\u00a8\u0006\u00fa\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/Velocity;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "grimUseC06", "", "grimCanCancel", "horizontal", "", "getHorizontal", "()F", "horizontal$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "vertical", "getVertical", "vertical$delegate", "intave14Timer1", "getIntave14Timer1", "intave14Timer1$delegate", "intave14Timer2", "getIntave14Timer2", "intave14Timer2$delegate", "reverseStrength", "getReverseStrength", "reverseStrength$delegate", "reverse2Strength", "getReverse2Strength", "reverse2Strength$delegate", "onLook", "getOnLook", "()Z", "onLook$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "range", "getRange", "range$delegate", "onlyWhenFacing", "getOnlyWhenFacing", "onlyWhenFacing$delegate", "maxAngleDifference", "getMaxAngleDifference", "maxAngleDifference$delegate", "wasOnGround", "aacPushXZReducer", "getAacPushXZReducer", "aacPushXZReducer$delegate", "aacPushYReducer", "getAacPushYReducer", "aacPushYReducer$delegate", "aacv4MotionReducer", "getAacv4MotionReducer", "aacv4MotionReducer$delegate", "legitDisableInAir", "getLegitDisableInAir", "legitDisableInAir$delegate", "chance", "", "getChance", "()I", "chance$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "jumpCooldownMode", "getJumpCooldownMode", "jumpCooldownMode$delegate", "ticksUntilJump", "getTicksUntilJump", "ticksUntilJump$delegate", "hitsUntilJump", "getHitsUntilJump", "hitsUntilJump$delegate", "hurtTimeRange", "Lkotlin/ranges/IntRange;", "getHurtTimeRange", "()Lkotlin/ranges/IntRange;", "hurtTimeRange$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "predictionAClicks", "getPredictionAClicks", "predictionAClicks$delegate", "airDelay", "getAirDelay", "airDelay$delegate", "airDelayTicks", "getAirDelayTicks", "airDelayTicks$delegate", "watchdogReduceChance", "getWatchdogReduceChance", "watchdogReduceChance$delegate", "watchdogReduceLegitTiming", "getWatchdogReduceLegitTiming", "watchdogReduceLegitTiming$delegate", "watchdogReduceHitsUntilJump", "getWatchdogReduceHitsUntilJump", "watchdogReduceHitsUntilJump$delegate", "watchdogReduceTicksUntilJump", "getWatchdogReduceTicksUntilJump", "watchdogReduceTicksUntilJump$delegate", "watchdogReduceDelay", "getWatchdogReduceDelay", "watchdogReduceDelay$delegate", "watchdogReduceDelayTicks", "getWatchdogReduceDelayTicks", "watchdogReduceDelayTicks$delegate", "watchdogReduceJumpReset", "getWatchdogReduceJumpReset", "watchdogReduceJumpReset$delegate", "spoofDelay", "getSpoofDelay", "spoofDelay$delegate", "delayMode", "getDelayMode", "setDelayMode", "(Z)V", "reduceFactor", "getReduceFactor", "reduceFactor$delegate", "hurtTime", "getHurtTime", "hurtTime$delegate", "reduceRange", "getReduceRange", "reduceRange$delegate", "pauseOnExplosion", "getPauseOnExplosion", "pauseOnExplosion$delegate", "ticksToPause", "getTicksToPause", "ticksToPause$delegate", "limitMaxMotionValue", "Lnet/ccbluex/avocado/config/BoolValue;", "maxXZMotion", "getMaxXZMotion", "maxXZMotion$delegate", "maxYMotion", "getMaxYMotion", "maxYMotion$delegate", "clicks", "getClicks", "clicks$delegate", "hurtTimeToClick", "getHurtTimeToClick", "hurtTimeToClick$delegate", "whenFacingEnemyOnly", "getWhenFacingEnemyOnly", "whenFacingEnemyOnly$delegate", "ignoreBlocking", "getIgnoreBlocking", "ignoreBlocking$delegate", "clickRange", "getClickRange", "clickRange$delegate", "swingMode", "getSwingMode", "swingMode$delegate", "velocityState", "getVelocityState", "velocityState$delegate", "velocityTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "hasReceivedVelocity", "reverseHurt", "jump", "limitUntilJump", "intaveTick", "lastAttackTime", "", "intaveDamageTick", "packets", "Ljava/util/LinkedHashMap;", "Lnet/minecraft/network/Packet;", "Lkotlin/collections/LinkedHashMap;", "timerTicks", "transaction", "absorbedVelocity", "pauseTicks", "jumpFlag", "delayTicksLeft", "airDelayTicksLeft", "delayedVelocityActive", "reduceActive", "reduceVelocityTicks", "reduceOffGroundTicks", "reduceTicksSinceTeleport", "active", "receiving", "delayedPackets", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "ticksSinceTeleport", "ticksSinceVelocity", "offGroundTicks", "watchdogReduceHitsCount", "watchdogReduceTicksCount", "watchdogReduceLastHurtTime", "tag", "getTag", "onDisable", "", "onEnable", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onGameTick", "getOnGameTick", "onAttack", "getOnAttack", "checkAir", "blockPos", "Lnet/minecraft/util/BlockPos;", "getMovementDirection", "", "onPacket", "getOnPacket", "onTick", "getOnTick", "onDelayPacket", "getOnDelayPacket", "onWorld", "getOnWorld", "onGameLoop", "getOnGameLoop", "sendPacketsByOrder", "velocity", "reset", "onJump", "getOnJump", "onMove", "getOnMove", "onStrafe", "getOnStrafe", "onBlockBB", "getOnBlockBB", "shouldJump", "handleVelocity", "event", "Lnet/ccbluex/avocado/event/PacketEvent;", "getNearestEntityInRange", "Lnet/minecraft/entity/Entity;", "reduceXZ", "factor", "getNearestPlayerTarget", "Lnet/minecraft/entity/player/EntityPlayer;", "releaseDelayedPackets", "isInBadPosition", "Avocado"})
@SourceDebugExtension(value={"SMAP\nVelocity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Velocity.kt\nnet/ccbluex/avocado/features/module/modules/combat/Velocity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 PlayerExtension.kt\nnet/ccbluex/avocado/utils/extensions/PlayerExtensionKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,1308:1\n774#2:1309\n865#2,2:1310\n2341#2,14:1312\n1#3:1326\n317#4,15:1327\n317#4,15:1342\n22#5,7:1357\n22#5,7:1364\n22#5,7:1371\n22#5,7:1378\n22#5,7:1385\n22#5,7:1392\n22#5,7:1399\n22#5,7:1406\n22#5,7:1413\n22#5,7:1420\n22#5,7:1427\n22#5,7:1434\n*S KotlinDebug\n*F\n+ 1 Velocity.kt\nnet/ccbluex/avocado/features/module/modules/combat/Velocity\n*L\n1248#1:1309\n1248#1:1310,2\n1250#1:1312,14\n668#1:1327,15\n707#1:1342,15\n281#1:1357,7\n648#1:1364,7\n711#1:1371,7\n769#1:1378,7\n992#1:1385,7\n1018#1:1392,7\n1043#1:1399,7\n1047#1:1406,7\n1069#1:1413,7\n1089#1:1420,7\n1098#1:1427,7\n1140#1:1434,7\n*E\n"})
public final class Velocity
extends Module {
    @NotNull
    public static final Velocity INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue mode$delegate;
    private static final boolean grimUseC06;
    private static boolean grimCanCancel;
    @NotNull
    private static final FloatValue horizontal$delegate;
    @NotNull
    private static final FloatValue vertical$delegate;
    @NotNull
    private static final FloatValue intave14Timer1$delegate;
    @NotNull
    private static final FloatValue intave14Timer2$delegate;
    @NotNull
    private static final FloatValue reverseStrength$delegate;
    @NotNull
    private static final FloatValue reverse2Strength$delegate;
    @NotNull
    private static final BoolValue onLook$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final BoolValue onlyWhenFacing$delegate;
    @NotNull
    private static final FloatValue maxAngleDifference$delegate;
    private static boolean wasOnGround;
    @NotNull
    private static final FloatValue aacPushXZReducer$delegate;
    @NotNull
    private static final BoolValue aacPushYReducer$delegate;
    @NotNull
    private static final FloatValue aacv4MotionReducer$delegate;
    @NotNull
    private static final BoolValue legitDisableInAir$delegate;
    @NotNull
    private static final IntValue chance$delegate;
    @NotNull
    private static final ListValue jumpCooldownMode$delegate;
    @NotNull
    private static final IntValue ticksUntilJump$delegate;
    @NotNull
    private static final IntValue hitsUntilJump$delegate;
    @NotNull
    private static final IntRangeValue hurtTimeRange$delegate;
    @NotNull
    private static final IntRangeValue predictionAClicks$delegate;
    @NotNull
    private static final BoolValue airDelay$delegate;
    @NotNull
    private static final IntValue airDelayTicks$delegate;
    @NotNull
    private static final IntValue watchdogReduceChance$delegate;
    @NotNull
    private static final BoolValue watchdogReduceLegitTiming$delegate;
    @NotNull
    private static final IntValue watchdogReduceHitsUntilJump$delegate;
    @NotNull
    private static final IntValue watchdogReduceTicksUntilJump$delegate;
    @NotNull
    private static final BoolValue watchdogReduceDelay$delegate;
    @NotNull
    private static final IntValue watchdogReduceDelayTicks$delegate;
    @NotNull
    private static final BoolValue watchdogReduceJumpReset$delegate;
    @NotNull
    private static final IntValue spoofDelay$delegate;
    private static boolean delayMode;
    @NotNull
    private static final FloatValue reduceFactor$delegate;
    @NotNull
    private static final IntValue hurtTime$delegate;
    @NotNull
    private static final FloatValue reduceRange$delegate;
    @NotNull
    private static final BoolValue pauseOnExplosion$delegate;
    @NotNull
    private static final IntValue ticksToPause$delegate;
    @NotNull
    private static final BoolValue limitMaxMotionValue;
    @NotNull
    private static final FloatValue maxXZMotion$delegate;
    @NotNull
    private static final FloatValue maxYMotion$delegate;
    @NotNull
    private static final IntRangeValue clicks$delegate;
    @NotNull
    private static final IntValue hurtTimeToClick$delegate;
    @NotNull
    private static final BoolValue whenFacingEnemyOnly$delegate;
    @NotNull
    private static final BoolValue ignoreBlocking$delegate;
    @NotNull
    private static final FloatValue clickRange$delegate;
    @NotNull
    private static final ListValue swingMode$delegate;
    @NotNull
    private static final ListValue velocityState$delegate;
    @NotNull
    private static final MSTimer velocityTimer;
    private static boolean hasReceivedVelocity;
    private static boolean reverseHurt;
    private static boolean jump;
    private static int limitUntilJump;
    private static int intaveTick;
    private static long lastAttackTime;
    private static int intaveDamageTick;
    @NotNull
    private static final LinkedHashMap<Packet<?>, Long> packets;
    private static int timerTicks;
    private static boolean transaction;
    private static boolean absorbedVelocity;
    private static int pauseTicks;
    private static boolean jumpFlag;
    private static int delayTicksLeft;
    private static int airDelayTicksLeft;
    private static boolean delayedVelocityActive;
    private static boolean reduceActive;
    private static int reduceVelocityTicks;
    private static int reduceOffGroundTicks;
    private static int reduceTicksSinceTeleport;
    private static boolean active;
    private static boolean receiving;
    @NotNull
    private static final ConcurrentLinkedDeque<Packet<?>> delayedPackets;
    private static int ticksSinceTeleport;
    private static int ticksSinceVelocity;
    private static int offGroundTicks;
    private static int watchdogReduceHitsCount;
    private static int watchdogReduceTicksCount;
    private static int watchdogReduceLastHurtTime;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onGameTick;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onDelayPacket;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onJump;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit onStrafe;
    @NotNull
    private static final Unit onBlockBB;

    private Velocity() {
        super("Velocity", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final float getHorizontal() {
        return ((Number)horizontal$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final float getVertical() {
        return ((Number)vertical$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final float getIntave14Timer1() {
        return ((Number)intave14Timer1$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final float getIntave14Timer2() {
        return ((Number)intave14Timer2$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final float getReverseStrength() {
        return ((Number)reverseStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final float getReverse2Strength() {
        return ((Number)reverse2Strength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final boolean getOnLook() {
        return (Boolean)onLook$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final boolean getOnlyWhenFacing() {
        return (Boolean)onlyWhenFacing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final float getMaxAngleDifference() {
        return ((Number)maxAngleDifference$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final float getAacPushXZReducer() {
        return ((Number)aacPushXZReducer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final boolean getAacPushYReducer() {
        return (Boolean)aacPushYReducer$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final float getAacv4MotionReducer() {
        return ((Number)aacv4MotionReducer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).floatValue();
    }

    private final boolean getLegitDisableInAir() {
        return (Boolean)legitDisableInAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final int getChance() {
        return ((Number)chance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    private final String getJumpCooldownMode() {
        return (String)jumpCooldownMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16]);
    }

    private final int getTicksUntilJump() {
        return ((Number)ticksUntilJump$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17])).intValue();
    }

    private final int getHitsUntilJump() {
        return ((Number)hitsUntilJump$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[18])).intValue();
    }

    private final IntRange getHurtTimeRange() {
        return (IntRange)hurtTimeRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[19]);
    }

    private final IntRange getPredictionAClicks() {
        return (IntRange)predictionAClicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[20]);
    }

    private final boolean getAirDelay() {
        return (Boolean)airDelay$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    private final int getAirDelayTicks() {
        return ((Number)airDelayTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[22])).intValue();
    }

    private final int getWatchdogReduceChance() {
        return ((Number)watchdogReduceChance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[23])).intValue();
    }

    private final boolean getWatchdogReduceLegitTiming() {
        return (Boolean)watchdogReduceLegitTiming$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[24]);
    }

    private final int getWatchdogReduceHitsUntilJump() {
        return ((Number)watchdogReduceHitsUntilJump$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25])).intValue();
    }

    private final int getWatchdogReduceTicksUntilJump() {
        return ((Number)watchdogReduceTicksUntilJump$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[26])).intValue();
    }

    private final boolean getWatchdogReduceDelay() {
        return (Boolean)watchdogReduceDelay$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[27]);
    }

    private final int getWatchdogReduceDelayTicks() {
        return ((Number)watchdogReduceDelayTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28])).intValue();
    }

    private final boolean getWatchdogReduceJumpReset() {
        return (Boolean)watchdogReduceJumpReset$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[29]);
    }

    private final int getSpoofDelay() {
        return ((Number)spoofDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[30])).intValue();
    }

    public final boolean getDelayMode() {
        return delayMode;
    }

    public final void setDelayMode(boolean bl) {
        delayMode = bl;
    }

    private final float getReduceFactor() {
        return ((Number)reduceFactor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[31])).floatValue();
    }

    private final int getHurtTime() {
        return ((Number)hurtTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[32])).intValue();
    }

    private final float getReduceRange() {
        return ((Number)reduceRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[33])).floatValue();
    }

    private final boolean getPauseOnExplosion() {
        return (Boolean)pauseOnExplosion$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[34]);
    }

    private final int getTicksToPause() {
        return ((Number)ticksToPause$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[35])).intValue();
    }

    private final float getMaxXZMotion() {
        return ((Number)maxXZMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[36])).floatValue();
    }

    private final float getMaxYMotion() {
        return ((Number)maxYMotion$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[37])).floatValue();
    }

    private final IntRange getClicks() {
        return (IntRange)clicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[38]);
    }

    private final int getHurtTimeToClick() {
        return ((Number)hurtTimeToClick$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[39])).intValue();
    }

    private final boolean getWhenFacingEnemyOnly() {
        return (Boolean)whenFacingEnemyOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[40]);
    }

    private final boolean getIgnoreBlocking() {
        return (Boolean)ignoreBlocking$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[41]);
    }

    private final float getClickRange() {
        return ((Number)clickRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[42])).floatValue();
    }

    private final String getSwingMode() {
        return (String)swingMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[43]);
    }

    private final String getVelocityState() {
        return (String)velocityState$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[44]);
    }

    @Override
    @NotNull
    public String getTag() {
        Object object;
        if (Intrinsics.areEqual(this.getMode(), "Simple") || Intrinsics.areEqual(this.getMode(), "Legit")) {
            int horizontalPercentage = (int)(this.getHorizontal() * (float)100);
            int verticalPercentage = (int)(this.getVertical() * (float)100);
            object = horizontalPercentage + "% " + verticalPercentage + "%";
        } else {
            object = this.getMode();
        }
        return object;
    }

    @Override
    public void onDisable() {
        pauseTicks = 0;
        if (this.getMc().thePlayer != null) {
            this.getMc().thePlayer.speedInAir = 0.02f;
        }
        timerTicks = 0;
        this.getMc().timer.timerSpeed = 1.0f;
        jumpFlag = false;
        delayTicksLeft = 0;
        airDelayTicksLeft = 0;
        delayedVelocityActive = false;
        reduceActive = false;
        reduceTicksSinceTeleport = 0;
        if (!delayedPackets.isEmpty()) {
            this.releaseDelayedPackets();
        }
        active = false;
        receiving = false;
        watchdogReduceHitsCount = 0;
        watchdogReduceTicksCount = 0;
        watchdogReduceLastHurtTime = 0;
        this.reset();
    }

    @Override
    public void onEnable() {
        jumpFlag = false;
        delayTicksLeft = 0;
        airDelayTicksLeft = 0;
        delayedVelocityActive = false;
        reduceActive = false;
        reduceVelocityTicks = 0;
        reduceOffGroundTicks = 0;
        reduceTicksSinceTeleport = 0;
        jump = false;
        active = false;
        receiving = false;
        delayedPackets.clear();
        ticksSinceTeleport = 0;
        ticksSinceVelocity = 0;
        offGroundTicks = 0;
        hasReceivedVelocity = false;
        watchdogReduceHitsCount = 0;
        watchdogReduceTicksCount = 0;
        watchdogReduceLastHurtTime = 0;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnGameTick() {
        return onGameTick;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    private final boolean checkAir(BlockPos blockPos) {
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return false;
        }
        WorldClient world = worldClient;
        if (!world.isAirBlock(blockPos)) {
            return false;
        }
        timerTicks = 20;
        Packet[] packetArray = new Packet[]{new C03PacketPlayer(true), new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, blockPos, EnumFacing.DOWN)};
        PacketUtils.sendPackets$default(packetArray, false, 2, null);
        world.setBlockToAir(blockPos);
        return true;
    }

    private final double getMovementDirection() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return 0.0;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        float moveYaw = thePlayer.rotationYaw;
        if (!(thePlayer.moveForward == 0.0f) && thePlayer.moveStrafing == 0.0f) {
            moveYaw += (float)(thePlayer.moveForward > 0.0f ? 0 : 180);
        } else if (!(thePlayer.moveForward == 0.0f) && !(thePlayer.moveStrafing == 0.0f)) {
            moveYaw = thePlayer.moveForward > 0.0f ? (moveYaw += (float)(thePlayer.moveStrafing > 0.0f ? -45 : 45)) : (moveYaw -= (float)(thePlayer.moveStrafing > 0.0f ? -45 : 45));
            moveYaw += (float)(thePlayer.moveForward > 0.0f ? 0 : 180);
        } else if (!(thePlayer.moveStrafing == 0.0f) && thePlayer.moveForward == 0.0f) {
            moveYaw += (float)(thePlayer.moveStrafing > 0.0f ? -90 : 90);
        }
        return Math.floorMod((int)moveYaw, 360);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnDelayPacket() {
        return onDelayPacket;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @NotNull
    public final Unit getOnGameLoop() {
        return onGameLoop;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void sendPacketsByOrder(boolean velocity) {
        LinkedHashMap<Packet<?>, Long> linkedHashMap = packets;
        synchronized (linkedHashMap) {
            boolean bl = false;
            Set<Map.Entry<Packet<?>, Long>> set = packets.entrySet();
            Intrinsics.checkNotNullExpressionValue(set, "<get-entries>(...)");
            boolean bl2 = CollectionsKt.removeAll((Iterable)set, arg_0 -> Velocity.sendPacketsByOrder$lambda$64$lambda$63(velocity, arg_0));
        }
    }

    private final void reset() {
        this.sendPacketsByOrder(true);
        packets.clear();
    }

    @NotNull
    public final Unit getOnJump() {
        return onJump;
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    @NotNull
    public final Unit getOnBlockBB() {
        return onBlockBB;
    }

    private final boolean shouldJump() {
        String string = this.getJumpCooldownMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        return Intrinsics.areEqual(string2, "ticks") ? limitUntilJump >= this.getTicksUntilJump() : (Intrinsics.areEqual(string2, "receivedhits") ? limitUntilJump >= this.getHitsUntilJump() : false);
    }

    private final void handleVelocity(PacketEvent event2) {
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S12PacketEntityVelocity) {
            event2.cancelEvent();
            if (this.getHorizontal() == 0.0f && this.getVertical() == 0.0f) {
                return;
            }
            if (!(this.getHorizontal() == 0.0f)) {
                double distXZ;
                double motionX = PacketUtilsKt.getRealMotionX((S12PacketEntityVelocity)packet);
                double motionZ = PacketUtilsKt.getRealMotionZ((S12PacketEntityVelocity)packet);
                if (((Boolean)limitMaxMotionValue.get()).booleanValue() && (distXZ = Math.sqrt(motionX * motionX + motionZ * motionZ)) > (double)this.getMaxXZMotion()) {
                    double ratioXZ = (double)this.getMaxXZMotion() / distXZ;
                    motionX *= ratioXZ;
                    motionZ *= ratioXZ;
                }
                this.getMc().thePlayer.motionX = motionX * (double)this.getHorizontal();
                this.getMc().thePlayer.motionZ = motionZ * (double)this.getHorizontal();
            }
            if (!(this.getVertical() == 0.0f)) {
                double motionY = PacketUtilsKt.getRealMotionY((S12PacketEntityVelocity)packet);
                if (((Boolean)limitMaxMotionValue.get()).booleanValue()) {
                    motionY = RangesKt.coerceAtMost(motionY, (double)this.getMaxYMotion() + 7.5E-4);
                }
                this.getMc().thePlayer.motionY = motionY * (double)this.getVertical();
            }
        } else if (packet instanceof S27PacketExplosion) {
            if (!(this.getHorizontal() == 0.0f) && !(this.getVertical() == 0.0f)) {
                ((S27PacketExplosion)packet).field_149152_f = 0.0f;
                ((S27PacketExplosion)packet).field_149153_g = 0.0f;
                ((S27PacketExplosion)packet).field_149159_h = 0.0f;
                return;
            }
            S27PacketExplosion motionY = (S27PacketExplosion)packet;
            motionY.field_149152_f *= this.getHorizontal();
            motionY = (S27PacketExplosion)packet;
            motionY.field_149153_g *= this.getVertical();
            motionY = (S27PacketExplosion)packet;
            motionY.field_149159_h *= this.getHorizontal();
            if (((Boolean)limitMaxMotionValue.get()).booleanValue()) {
                float distXZ = (float)Math.sqrt(((S27PacketExplosion)packet).field_149152_f * ((S27PacketExplosion)packet).field_149152_f + ((S27PacketExplosion)packet).field_149159_h * ((S27PacketExplosion)packet).field_149159_h);
                float distY = ((S27PacketExplosion)packet).field_149153_g;
                float maxYMotion = this.getMaxYMotion() + 7.5E-4f;
                if (distXZ > this.getMaxXZMotion()) {
                    float ratioXZ = this.getMaxXZMotion() / distXZ;
                    S27PacketExplosion s27PacketExplosion = (S27PacketExplosion)packet;
                    s27PacketExplosion.field_149152_f *= ratioXZ;
                    s27PacketExplosion = (S27PacketExplosion)packet;
                    s27PacketExplosion.field_149159_h *= ratioXZ;
                }
                if (distY > maxYMotion) {
                    S27PacketExplosion s27PacketExplosion = (S27PacketExplosion)packet;
                    s27PacketExplosion.field_149153_g *= maxYMotion / distY;
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Entity getNearestEntityInRange(float range) {
        v0 = this.getMc().thePlayer;
        if (v0 == null) {
            return null;
        }
        player = v0;
        v1 = this.getMc().theWorld.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(v1, "loadedEntityList");
        $this$filter$iv = v1;
        $i$f$filter = false;
        var5_5 = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (Entity)element$iv$iv;
            $i$a$-filter-Velocity$getNearestEntityInRange$1 = false;
            if (!EntityUtils.INSTANCE.isSelected(it, true)) ** GOTO lbl-1000
            v2 = player;
            Intrinsics.checkNotNull(it);
            if (PlayerExtensionKt.getDistanceToEntityBox(v2, it) <= (double)range) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            if (!v3) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$minByOrNull$iv = (List)destination$iv$iv;
        $i$f$minByOrNull = false;
        iterator$iv = $this$minByOrNull$iv.iterator();
        if (!iterator$iv.hasNext()) {
            v4 = null;
        } else {
            minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v4 = minElem$iv;
            } else {
                it = (Entity)minElem$iv;
                $i$a$-minByOrNull-Velocity$getNearestEntityInRange$2 = false;
                v5 = player;
                Intrinsics.checkNotNull(it);
                minValue$iv = PlayerExtensionKt.getDistanceToEntityBox(v5, it);
                do {
                    e$iv = iterator$iv.next();
                    it = (Entity)e$iv;
                    $i$a$-minByOrNull-Velocity$getNearestEntityInRange$2 = false;
                    v6 = player;
                    Intrinsics.checkNotNull(it);
                    v$iv = PlayerExtensionKt.getDistanceToEntityBox(v6, it);
                    if (Double.compare(minValue$iv, v$iv) <= 0) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v4 = minElem$iv;
            }
        }
        return v4;
    }

    static /* synthetic */ Entity getNearestEntityInRange$default(Velocity velocity, float f, int n, Object object) {
        if ((n & 1) != 0) {
            f = velocity.getRange();
        }
        return velocity.getNearestEntityInRange(f);
    }

    private final void reduceXZ(double factor) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        player.motionX *= factor;
        player.motionZ *= factor;
    }

    private final EntityPlayer getNearestPlayerTarget() {
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        EntityPlayer best = null;
        double bestDist = Double.MAX_VALUE;
        for (EntityPlayer entity : world.playerEntities) {
            double dist;
            if (entity == null || Intrinsics.areEqual(entity, thePlayer) || entity.isDead || !((dist = thePlayer.getDistanceSqToEntity(entity)) < bestDist)) continue;
            bestDist = dist;
            best = entity;
        }
        return best;
    }

    private final void releaseDelayedPackets() {
        if (delayedPackets.isEmpty() || receiving) {
            return;
        }
        receiving = true;
        active = false;
        NetHandlerPlayClient netHandlerPlayClient = this.getMc().getNetHandler();
        if (netHandlerPlayClient == null) {
            return;
        }
        NetHandlerPlayClient netHandler = netHandlerPlayClient;
        while (!delayedPackets.isEmpty()) {
            Packet<?> packet = delayedPackets.poll();
            try {
                Packet<?> packet2 = packet;
                if (packet2 instanceof S12PacketEntityVelocity) {
                    ((S12PacketEntityVelocity)packet).processPacket(netHandler);
                    continue;
                }
                if (packet2 instanceof S08PacketPlayerPosLook) {
                    ((S08PacketPlayerPosLook)packet).processPacket(netHandler);
                    continue;
                }
                if (packet2 instanceof S19PacketEntityStatus) {
                    ((S19PacketEntityStatus)packet).processPacket(netHandler);
                    continue;
                }
                if (!(packet2 instanceof S32PacketConfirmTransaction)) continue;
                ((S32PacketConfirmTransaction)packet).processPacket(netHandler);
            }
            catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        receiving = false;
    }

    private final boolean isInBadPosition() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        return thePlayer.isInWeb || thePlayer.isOnLadder() || thePlayer.isInWater() || thePlayer.isInLava();
    }

    private static final boolean horizontal_delegate$lambda$0() {
        String[] stringArray = new String[]{"Simple", "AAC", "Legit", "Polar"};
        return ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    private static final boolean vertical_delegate$lambda$1() {
        String[] stringArray = new String[]{"Simple", "Legit", "Polar"};
        return ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    private static final boolean intave14Timer1_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave14");
    }

    private static final boolean intave14Timer2_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave14");
    }

    private static final boolean reverseStrength_delegate$lambda$4() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Reverse");
    }

    private static final boolean reverse2Strength_delegate$lambda$5() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "SmoothReverse");
    }

    private static final boolean onLook_delegate$lambda$6() {
        String[] stringArray = new String[]{"Reverse", "SmoothReverse"};
        return ArraysKt.contains(stringArray, INSTANCE.getMode());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean range_delegate$lambda$7() {
        if (!INSTANCE.getOnLook()) return false;
        String[] stringArray = new String[]{"Reverse", "SmoothReverse"};
        if (!ArraysKt.contains(stringArray, INSTANCE.getMode())) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean maxAngleDifference_delegate$lambda$8() {
        if (INSTANCE.getOnlyWhenFacing()) return true;
        if (!INSTANCE.getOnLook()) return false;
        String[] stringArray = new String[]{"Reverse", "SmoothReverse"};
        if (!ArraysKt.contains(stringArray, INSTANCE.getMode())) return false;
        return true;
    }

    private static final boolean aacPushXZReducer_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AACPush");
    }

    private static final boolean aacPushYReducer_delegate$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AACPush");
    }

    private static final boolean aacv4MotionReducer_delegate$lambda$11() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "AACv4");
    }

    private static final boolean legitDisableInAir_delegate$lambda$12() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Legit");
    }

    private static final boolean chance_delegate$lambda$13() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Jump") || Intrinsics.areEqual(INSTANCE.getMode(), "Legit");
    }

    private static final boolean jumpCooldownMode_delegate$lambda$14() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Jump");
    }

    private static final boolean ticksUntilJump_delegate$lambda$15() {
        return Intrinsics.areEqual(INSTANCE.getJumpCooldownMode(), "Ticks") && Intrinsics.areEqual(INSTANCE.getMode(), "Jump");
    }

    private static final boolean hitsUntilJump_delegate$lambda$16() {
        return Intrinsics.areEqual(INSTANCE.getJumpCooldownMode(), "ReceivedHits") && Intrinsics.areEqual(INSTANCE.getMode(), "Jump");
    }

    private static final boolean hurtTimeRange_delegate$lambda$17() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "GhostBlock");
    }

    private static final boolean predictionAClicks_delegate$lambda$18() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "PredictionA");
    }

    private static final boolean airDelay_delegate$lambda$19() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "JumpReset");
    }

    private static final boolean airDelayTicks_delegate$lambda$20() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "JumpReset") && INSTANCE.getAirDelay();
    }

    private static final boolean watchdogReduceChance_delegate$lambda$21() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce");
    }

    private static final boolean watchdogReduceLegitTiming_delegate$lambda$22() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce");
    }

    private static final boolean watchdogReduceHitsUntilJump_delegate$lambda$23() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce");
    }

    private static final boolean watchdogReduceTicksUntilJump_delegate$lambda$24() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce");
    }

    private static final boolean watchdogReduceDelay_delegate$lambda$25() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce");
    }

    private static final boolean watchdogReduceDelayTicks_delegate$lambda$26() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce") && INSTANCE.getWatchdogReduceDelay();
    }

    private static final boolean watchdogReduceJumpReset_delegate$lambda$27() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "WatchdogReduce");
    }

    private static final boolean spoofDelay_delegate$lambda$28() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Delay");
    }

    private static final boolean reduceFactor_delegate$lambda$29() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "IntaveReduce") || Intrinsics.areEqual(INSTANCE.getMode(), "IntaveA");
    }

    private static final boolean hurtTime_delegate$lambda$30() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "IntaveReduce");
    }

    private static final boolean reduceRange_delegate$lambda$31() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Reduce");
    }

    private static final boolean ticksToPause_delegate$lambda$32() {
        return INSTANCE.getPauseOnExplosion();
    }

    private static final boolean limitMaxMotionValue$lambda$33() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Simple");
    }

    private static final boolean maxXZMotion_delegate$lambda$34() {
        return limitMaxMotionValue.isActive();
    }

    private static final boolean maxYMotion_delegate$lambda$35() {
        return limitMaxMotionValue.isActive();
    }

    private static final boolean clicks_delegate$lambda$36() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Click");
    }

    private static final boolean hurtTimeToClick_delegate$lambda$37() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Click");
    }

    private static final boolean whenFacingEnemyOnly_delegate$lambda$38() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Click");
    }

    private static final boolean ignoreBlocking_delegate$lambda$39() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Click");
    }

    private static final boolean clickRange_delegate$lambda$40() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Click");
    }

    private static final boolean swingMode_delegate$lambda$41() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Click");
    }

    private static final Unit onUpdate$lambda$44(UpdateEvent it) {
        EntityPlayer it2;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isInWeb || thePlayer.isDead) {
            return Unit.INSTANCE;
        }
        int n = ticksSinceTeleport;
        ticksSinceTeleport = n + 1;
        n = ticksSinceVelocity;
        ticksSinceVelocity = n + 1;
        if (!thePlayer.onGround) {
            n = offGroundTicks;
            offGroundTicks = n + 1;
        } else {
            offGroundTicks = 0;
        }
        if (StringsKt.equals(INSTANCE.getMode(), "WatchdogReduce", true) && active) {
            Double wdrDistance;
            EntityPlayer wdrTarget;
            EntityPlayer entityPlayer = wdrTarget = INSTANCE.getNearestPlayerTarget();
            if (entityPlayer != null) {
                it2 = entityPlayer;
                boolean bl = false;
                v2 = thePlayer.getDistanceSqToEntity(it2);
            } else {
                v2 = wdrDistance = null;
            }
            if (thePlayer.onGround || ticksSinceTeleport < 3 || thePlayer.isSwingInProgress || wdrTarget != null && wdrDistance != null && wdrDistance <= 10.24 || offGroundTicks > 20) {
                INSTANCE.releaseDelayedPackets();
            }
        }
        if (StringsKt.equals(INSTANCE.getMode(), "Reduce", true)) {
            boolean shouldReset;
            Double d2;
            EntityPlayer target;
            if (!thePlayer.onGround) {
                int wdrTarget = reduceOffGroundTicks;
                reduceOffGroundTicks = wdrTarget + 1;
            } else {
                reduceOffGroundTicks = 0;
            }
            if (reduceActive) {
                int wdrTarget = reduceVelocityTicks;
                reduceVelocityTicks = wdrTarget + 1;
            }
            EntityPlayer entityPlayer = target = INSTANCE.getNearestPlayerTarget();
            if (entityPlayer != null) {
                it2 = entityPlayer;
                boolean bl = false;
                d2 = thePlayer.getDistanceSqToEntity(it2);
            } else {
                d2 = null;
            }
            Double targetDistance = d2;
            double maxRangeSq = INSTANCE.getReduceRange() * INSTANCE.getReduceRange();
            if (target != null && targetDistance != null && targetDistance <= maxRangeSq && thePlayer.isSwingInProgress && reduceVelocityTicks < 3 && !thePlayer.onGround) {
                boolean canReduce;
                boolean inBadPos = INSTANCE.isInBadPosition();
                boolean bl = canReduce = !inBadPos && reduceTicksSinceTeleport >= 3;
                if (canReduce) {
                    thePlayer.swingItem();
                    Velocity.INSTANCE.getMc().playerController.attackEntity(thePlayer, target);
                    thePlayer.motionX *= 0.6;
                    thePlayer.motionZ *= 0.6;
                    thePlayer.setSprinting(false);
                }
            }
            boolean bl = shouldReset = thePlayer.onGround || thePlayer.isSwingInProgress || target != null && targetDistance != null && targetDistance <= maxRangeSq || reduceOffGroundTicks > 20 || reduceTicksSinceTeleport < 3;
            if (shouldReset && reduceActive) {
                reduceActive = false;
            }
            int n2 = reduceTicksSinceTeleport;
            reduceTicksSinceTeleport = n2 + 1;
        }
        if (StringsKt.equals(INSTANCE.getMode(), "JumpReset", true) && jumpFlag && thePlayer.onGround) {
            thePlayer.motionY = 0.42;
            jumpFlag = false;
            ClientUtilsKt.chat("\u00a77[Velocity] JumpReset");
        }
        if (delayedVelocityActive) {
            if (airDelayTicksLeft > 0) {
                int n3 = airDelayTicksLeft;
                airDelayTicksLeft = n3 + -1;
                if (airDelayTicksLeft <= 0) {
                    delayedVelocityActive = false;
                }
            } else if (delayTicksLeft > 0) {
                int n4 = delayTicksLeft;
                delayTicksLeft = n4 + -1;
                if (delayTicksLeft <= 0) {
                    delayedVelocityActive = false;
                }
            } else {
                delayedVelocityActive = false;
            }
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "glitch": {
                thePlayer.noClip = hasReceivedVelocity;
                if (thePlayer.hurtTime == 7) {
                    thePlayer.motionY = 0.4;
                }
                hasReceivedVelocity = false;
                break;
            }
            case "grimc07": {
                if (!grimCanCancel) {
                    return Unit.INSTANCE;
                }
                if (grimUseC06) {
                    PacketUtils.sendPacket$default(new C03PacketPlayer.C06PacketPlayerPosLook(thePlayer.posX, thePlayer.posY, thePlayer.posZ, thePlayer.rotationYaw, thePlayer.rotationPitch, thePlayer.onGround), false, 2, null);
                } else {
                    PacketUtils.sendPacket$default(new C03PacketPlayer(thePlayer.onGround), false, 2, null);
                }
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, new BlockPos(thePlayer), EnumFacing.DOWN), false, 2, null);
                grimCanCancel = false;
                break;
            }
            case "intave13keeplow": {
                switch (thePlayer.hurtTime) {
                    case 10: {
                        if (!thePlayer.onGround) break;
                        wasOnGround = true;
                        break;
                    }
                    case 0: {
                        wasOnGround = false;
                        break;
                    }
                    case 9: {
                        if (!wasOnGround) break;
                        thePlayer.motionY = 0.0;
                    }
                }
                break;
            }
            case "intave13reverse": {
                if (thePlayer.hurtTime <= 0) break;
                thePlayer.setSprinting(false);
                MovementUtils.INSTANCE.setSpeed(0.05f);
                break;
            }
            case "intave13old": {
                if (thePlayer.hurtTime == 0 || thePlayer.hurtTime != 6) break;
                MovementUtils.INSTANCE.setSpeed(0.17f);
                break;
            }
            case "intave13wall": {
                float velocity = (float)Random.Default.nextDouble(0.3045, 0.3345);
                if (!thePlayer.isCollidedHorizontally || thePlayer.onGround || thePlayer.isCollidedVertically || thePlayer.isInWeb || thePlayer.isInWater() || thePlayer.isInLava() || thePlayer.hurtTime == 0) break;
                MovementUtils.INSTANCE.setSpeed(velocity);
                break;
            }
            case "reverse": {
                Entity nearbyEntity = Velocity.getNearestEntityInRange$default(INSTANCE, 0.0f, 1, null);
                if (!hasReceivedVelocity) {
                    return Unit.INSTANCE;
                }
                if (nearbyEntity == null) break;
                if (!thePlayer.onGround) {
                    if (INSTANCE.getOnLook() && !EntityUtils.INSTANCE.isLookingOnEntities(nearbyEntity, INSTANCE.getMaxAngleDifference())) {
                        return Unit.INSTANCE;
                    }
                    MovementUtils.INSTANCE.setSpeed(MovementUtils.INSTANCE.getSpeed() * INSTANCE.getReverseStrength());
                    break;
                }
                if (!velocityTimer.hasTimePassed(80)) break;
                hasReceivedVelocity = false;
                break;
            }
            case "smoothreverse": {
                Entity nearbyEntity = Velocity.getNearestEntityInRange$default(INSTANCE, 0.0f, 1, null);
                if (!hasReceivedVelocity) break;
                if (nearbyEntity == null) {
                    thePlayer.speedInAir = 0.02f;
                    reverseHurt = false;
                    break;
                }
                if (INSTANCE.getOnLook() && !EntityUtils.INSTANCE.isLookingOnEntities(nearbyEntity, INSTANCE.getMaxAngleDifference())) {
                    hasReceivedVelocity = false;
                    thePlayer.speedInAir = 0.02f;
                    reverseHurt = false;
                    break;
                }
                if (thePlayer.hurtTime > 0) {
                    reverseHurt = true;
                }
                if (!thePlayer.onGround) {
                    thePlayer.speedInAir = reverseHurt ? INSTANCE.getReverse2Strength() : 0.02f;
                    break;
                }
                if (!velocityTimer.hasTimePassed(80)) break;
                hasReceivedVelocity = false;
                thePlayer.speedInAir = 0.02f;
                reverseHurt = false;
                break;
            }
            case "aac": {
                if (!hasReceivedVelocity || !velocityTimer.hasTimePassed(80)) break;
                thePlayer.motionX *= (double)INSTANCE.getHorizontal();
                thePlayer.motionZ *= (double)INSTANCE.getHorizontal();
                hasReceivedVelocity = false;
                break;
            }
            case "aacv4": {
                if (thePlayer.hurtTime <= 0 || thePlayer.onGround) break;
                float reduce2 = INSTANCE.getAacv4MotionReducer();
                thePlayer.motionX *= (double)reduce2;
                thePlayer.motionZ *= (double)reduce2;
                break;
            }
            case "aacpush": {
                if (jump) {
                    if (thePlayer.onGround) {
                        jump = false;
                    }
                } else {
                    if (thePlayer.hurtTime > 0 && !(thePlayer.motionX == 0.0) && !(thePlayer.motionZ == 0.0)) {
                        thePlayer.onGround = true;
                    }
                    if (thePlayer.hurtResistantTime > 0 && INSTANCE.getAacPushYReducer() && !Speed.INSTANCE.handleEvents()) {
                        thePlayer.motionY -= 0.014999993;
                    }
                }
                if (thePlayer.hurtResistantTime < 19) break;
                float reduce3 = INSTANCE.getAacPushXZReducer();
                thePlayer.motionX /= (double)reduce3;
                thePlayer.motionZ /= (double)reduce3;
                break;
            }
            case "aaczero": {
                if (thePlayer.hurtTime > 0) {
                    if (!hasReceivedVelocity || thePlayer.onGround || thePlayer.fallDistance > 2.0f) {
                        return Unit.INSTANCE;
                    }
                    thePlayer.motionY -= 1.0;
                    thePlayer.isAirBorne = true;
                    thePlayer.onGround = true;
                    break;
                }
                hasReceivedVelocity = false;
                break;
            }
            case "polar": 
            case "legit": {
                if (INSTANCE.getLegitDisableInAir() && !MovementUtils.INSTANCE.isOnGround(0.5)) {
                    return Unit.INSTANCE;
                }
                if (Velocity.INSTANCE.getMc().thePlayer.maxHurtResistantTime != Velocity.INSTANCE.getMc().thePlayer.hurtResistantTime || Velocity.INSTANCE.getMc().thePlayer.maxHurtResistantTime == 0) {
                    return Unit.INSTANCE;
                }
                if (RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 100, 1, null) >= INSTANCE.getChance()) break;
                float horizontal = INSTANCE.getHorizontal() / 100.0f;
                float vertical = INSTANCE.getVertical() / 100.0f;
                thePlayer.motionX *= (double)horizontal;
                thePlayer.motionZ *= (double)horizontal;
                thePlayer.motionY *= (double)vertical;
                break;
            }
            case "intave14": {
                if (thePlayer.hurtTime <= 0) break;
                int horizontal = thePlayer.hurtTime;
                if (horizontal == 9) {
                    Velocity.INSTANCE.getMc().timer.timerSpeed = INSTANCE.getIntave14Timer1();
                    break;
                }
                boolean bl = 3 <= horizontal ? horizontal < 9 : false;
                if (bl) {
                    Velocity.INSTANCE.getMc().timer.timerSpeed = INSTANCE.getIntave14Timer2();
                    break;
                }
                Velocity.INSTANCE.getMc().timer.timerSpeed = 1.0f;
                break;
            }
            case "intave14.3.3": {
                if (thePlayer.hurtTime == 10) {
                    INSTANCE.reduceXZ(-1.0);
                    break;
                }
                if (thePlayer.hurtTime != 9 || !thePlayer.onGround) break;
                INSTANCE.reduceXZ(0.9);
                break;
            }
            case "predictiona": {
                if (!hasReceivedVelocity) break;
                if (!thePlayer.isJumping && thePlayer.isSprinting() && thePlayer.onGround && thePlayer.hurtTime == 9) {
                    PlayerExtensionKt.tryJump(thePlayer);
                    limitUntilJump = 0;
                }
                hasReceivedVelocity = false;
                break;
            }
            case "intavea": {
                if (!hasReceivedVelocity) break;
                int horizontal = intaveTick;
                intaveTick = horizontal + 1;
                if (thePlayer.hurtTime != 2) break;
                horizontal = intaveDamageTick;
                intaveDamageTick = horizontal + 1;
                if (thePlayer.onGround && intaveTick % 2 == 0 && intaveDamageTick <= 10) {
                    PlayerExtensionKt.tryJump(thePlayer);
                    intaveTick = 0;
                }
                hasReceivedVelocity = false;
                break;
            }
            case "intaveb": {
                Entity target = Velocity.getNearestEntityInRange$default(INSTANCE, 0.0f, 1, null);
                if (target == null || thePlayer.hurtTime <= 0) break;
                thePlayer.setSprinting(false);
                if (thePlayer.hurtTime > 6) break;
                Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
                float yaw = MathHelper.wrapAngleTo180_float(rotation != null ? rotation.getYaw() : thePlayer.rotationYaw);
                thePlayer.motionX = -Math.sin((double)yaw * (Math.PI / 180)) * 0.02;
                thePlayer.motionZ = Math.cos((double)yaw * (Math.PI / 180)) * 0.02;
                break;
            }
            case "intavereduce": {
                if (!hasReceivedVelocity) {
                    return Unit.INSTANCE;
                }
                int n5 = intaveTick;
                intaveTick = n5 + 1;
                if (Velocity.INSTANCE.getMc().thePlayer.hurtTime != 2) break;
                n5 = intaveDamageTick;
                intaveDamageTick = n5 + 1;
                if (thePlayer.onGround && intaveTick % 2 == 0 && intaveDamageTick <= 10) {
                    PlayerExtensionKt.tryJump(thePlayer);
                    intaveTick = 0;
                }
                hasReceivedVelocity = false;
                break;
            }
            case "hypixel": {
                if (!hasReceivedVelocity || !thePlayer.onGround) break;
                absorbedVelocity = false;
                break;
            }
            case "hypixelair": {
                if (!hasReceivedVelocity) break;
                if (thePlayer.onGround) {
                    PlayerExtensionKt.tryJump(thePlayer);
                }
                hasReceivedVelocity = false;
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onGameTick$lambda$54$lambda$49(Ref.ObjectRef $result, MovingObjectPosition it) {
        Entity entity;
        Intrinsics.checkNotNullParameter(it, "it");
        Ref.ObjectRef objectRef = $result;
        Entity entity2 = it.entityHit;
        if (entity2 != null) {
            void it2;
            Entity entity3;
            Entity entity4 = entity3 = entity2;
            Ref.ObjectRef objectRef2 = objectRef;
            boolean bl = false;
            boolean bl2 = EntityUtils.INSTANCE.isSelected((Entity)it2, true);
            objectRef = objectRef2;
            entity = bl2 ? entity3 : null;
        } else {
            entity = null;
        }
        objectRef.element = entity;
        return Unit.INSTANCE;
    }

    private static final Unit onGameTick$lambda$54$lambda$51(EntityPlayerSP $thePlayer) {
        String string = INSTANCE.getSwingMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "normal")) {
            $thePlayer.swingItem();
        } else if (Intrinsics.areEqual(string2, "packet")) {
            PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit onGameTick$lambda$54(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (Velocity.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "PredictionA")) {
            if (thePlayer.hurtTime != 10 || thePlayer.isBlocking() || KillAura.INSTANCE.getBlockStatus()) {
                return Unit.INSTANCE;
            }
            Entity target = null;
            MovingObjectPosition movingObjectPosition = Velocity.INSTANCE.getMc().objectMouseOver;
            Entity entity = target = movingObjectPosition != null ? movingObjectPosition.entityHit : null;
            if (target == null) {
                Entity entity2 = INSTANCE.getNearestEntityInRange(3.0f);
                if (entity2 != null) {
                    Entity entity3;
                    Entity it2 = entity3 = entity2;
                    boolean bl = false;
                    v3 = EntityUtils.INSTANCE.isSelected(it2, true) ? entity3 : null;
                } else {
                    v3 = target = null;
                }
            }
            if (target == null) {
                return Unit.INSTANCE;
            }
            int n = RangesKt.random(INSTANCE.getPredictionAClicks(), (Random)Random.Default);
            for (int j = 0; j < n; ++j) {
                int it3 = j;
                boolean bl = false;
                EntityPlayerSP entityPlayerSP2 = thePlayer;
                Entity entity4 = target;
                Boolean affectMovementBySprint$iv = true;
                boolean $i$f$attackEntityWithModifiedSprint = false;
                boolean bl2 = false;
                thePlayer.swingItem();
                MovementUtils.INSTANCE.setAffectSprintOnAttack(affectMovementBySprint$iv);
                try {
                    PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
                    if (playerControllerMP != null) {
                        void entity$iv;
                        void $this$attackEntityWithModifiedSprint$iv;
                        playerControllerMP.attackEntity((EntityPlayer)$this$attackEntityWithModifiedSprint$iv, (Entity)entity$iv);
                    }
                }
                catch (Exception any$iv) {
                    any$iv.printStackTrace();
                }
                MovementUtils.INSTANCE.setAffectSprintOnAttack(null);
                CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.LEFT);
            }
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(INSTANCE.getMode(), "Click") || thePlayer.hurtTime != INSTANCE.getHurtTimeToClick() || INSTANCE.getIgnoreBlocking() && (thePlayer.isBlocking() || KillAura.INSTANCE.getBlockStatus())) {
            return Unit.INSTANCE;
        }
        Entity entity = null;
        MovingObjectPosition movingObjectPosition = Velocity.INSTANCE.getMc().objectMouseOver;
        Entity entity5 = entity = movingObjectPosition != null ? movingObjectPosition.entityHit : null;
        if (entity == null) {
            if (INSTANCE.getWhenFacingEnemyOnly()) {
                Ref.ObjectRef result2 = new Ref.ObjectRef();
                Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
                if (rotation == null) {
                    rotation = PlayerExtensionKt.getRotation(thePlayer);
                }
                RaycastUtils.INSTANCE.runWithModifiedRaycastResult(rotation, INSTANCE.getClickRange(), 0.0, arg_0 -> Velocity.onGameTick$lambda$54$lambda$49(result2, arg_0));
                entity = result2.element;
            } else {
                Entity entity6 = INSTANCE.getNearestEntityInRange(INSTANCE.getClickRange());
                if (entity6 != null) {
                    Entity entity7;
                    Entity it4 = entity7 = entity6;
                    boolean bl = false;
                    if (EntityUtils.INSTANCE.isSelected(it4, true)) {
                        // empty if block
                    }
                }
            }
        }
        if (entity == null) {
            return Unit.INSTANCE;
        }
        Function0<Unit> swingHand = () -> Velocity.onGameTick$lambda$54$lambda$51(thePlayer);
        int n = RangesKt.random(INSTANCE.getClicks(), (Random)Random.Default);
        for (int j = 0; j < n; ++j) {
            int it5 = j;
            boolean bl = false;
            EntityPlayerSP entity$iv = thePlayer;
            Entity affectMovementBySprint$iv = entity;
            Boolean affectMovementBySprint$iv2 = true;
            boolean $i$f$attackEntityWithModifiedSprint = false;
            boolean bl3 = false;
            swingHand.invoke();
            MovementUtils.INSTANCE.setAffectSprintOnAttack(affectMovementBySprint$iv2);
            try {
                PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
                if (playerControllerMP != null) {
                    void entity$iv2;
                    void $this$attackEntityWithModifiedSprint$iv;
                    playerControllerMP.attackEntity((EntityPlayer)$this$attackEntityWithModifiedSprint$iv, (Entity)entity$iv2);
                }
            }
            catch (Exception any$iv) {
                any$iv.printStackTrace();
            }
            MovementUtils.INSTANCE.setAffectSprintOnAttack(null);
            CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.LEFT);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onAttack$lambda$55(AttackEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        if (Intrinsics.areEqual(string, "intavereduce")) {
            if (player.hurtTime == INSTANCE.getHurtTime() && System.currentTimeMillis() - lastAttackTime <= 8000L) {
                player.motionX *= (double)INSTANCE.getReduceFactor();
                player.motionZ *= (double)INSTANCE.getReduceFactor();
            }
            lastAttackTime = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$57(PacketEvent event2) {
        Packet<?> packet;
        block100: {
            Packet<?> p;
            Intrinsics.checkNotNullParameter(event2, "event");
            EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return Unit.INSTANCE;
            }
            EntityPlayerSP thePlayer = entityPlayerSP;
            packet = event2.getPacket();
            if (!INSTANCE.handleEvents()) {
                return Unit.INSTANCE;
            }
            if (pauseTicks > 0) {
                int n = pauseTicks;
                pauseTicks = n + -1;
                return Unit.INSTANCE;
            }
            if (event2.isCancelled()) {
                return Unit.INSTANCE;
            }
            if (StringsKt.equals(INSTANCE.getMode(), "WatchdogReduce", true)) {
                p = packet;
                if (p instanceof S32PacketConfirmTransaction) {
                    if (active && INSTANCE.getWatchdogReduceDelay()) {
                        delayedPackets.offer(p);
                        event2.cancelEvent();
                    }
                } else if (p instanceof S08PacketPlayerPosLook && active && INSTANCE.getWatchdogReduceDelay()) {
                    delayedPackets.offer(p);
                    event2.cancelEvent();
                }
            }
            if (packet instanceof S19PacketEntityStatus && Intrinsics.areEqual(((S19PacketEntityStatus)packet).getEntity(Velocity.INSTANCE.getMc().theWorld), thePlayer) && ((S19PacketEntityStatus)packet).getOpCode() == 2) {
                ticksSinceVelocity = 0;
            }
            if ((!(packet instanceof S12PacketEntityVelocity) || thePlayer.getEntityId() != ((S12PacketEntityVelocity)packet).entityID || ((S12PacketEntityVelocity)packet).motionY <= 0 || ((S12PacketEntityVelocity)packet).motionX == 0 && ((S12PacketEntityVelocity)packet).motionZ == 0) && (!(packet instanceof S27PacketExplosion) || !(thePlayer.motionY + (double)((S27PacketExplosion)packet).field_149153_g > 0.0) || thePlayer.motionX + (double)((S27PacketExplosion)packet).field_149152_f == 0.0 && thePlayer.motionZ + (double)((S27PacketExplosion)packet).field_149159_h == 0.0)) break block100;
            velocityTimer.reset();
            p = INSTANCE.getVelocityState();
            if (Intrinsics.areEqual(p, "Ground") ? !thePlayer.onGround : Intrinsics.areEqual(p, "Air") && thePlayer.onGround) {
                return Unit.INSTANCE;
            }
            if (INSTANCE.getPauseOnExplosion() && packet instanceof S27PacketExplosion && thePlayer.motionY + (double)((S27PacketExplosion)packet).field_149153_g > 0.0 && (!(thePlayer.motionX + (double)((S27PacketExplosion)packet).field_149152_f == 0.0) || !(thePlayer.motionZ + (double)((S27PacketExplosion)packet).field_149159_h == 0.0))) {
                pauseTicks = INSTANCE.getTicksToPause();
            }
            if (INSTANCE.getOnlyWhenFacing()) {
                boolean inRange;
                double packetDirection = 0.0;
                Packet<?> packet2 = packet;
                if (packet2 instanceof S12PacketEntityVelocity) {
                    packetDirection = Math.atan2(((S12PacketEntityVelocity)packet).motionX, ((S12PacketEntityVelocity)packet).motionZ);
                } else if (packet2 instanceof S27PacketExplosion) {
                    packetDirection = Math.atan2(thePlayer.motionX + (double)((S27PacketExplosion)packet).field_149152_f, thePlayer.motionZ + (double)((S27PacketExplosion)packet).field_149159_h);
                }
                double degreePlayer = INSTANCE.getMovementDirection();
                double degreePacket = Math.floorMod((int)MathExtensionsKt.toDegrees(packetDirection), 360);
                double angle = Math.abs(degreePacket + degreePlayer);
                angle = Math.floorMod((int)angle, 360);
                double d2 = (double)180 - (double)INSTANCE.getMaxAngleDifference() / 2.0;
                boolean bl = angle <= (double)180 + (double)INSTANCE.getMaxAngleDifference() / 2.0 ? d2 <= angle : (inRange = false);
                if (!inRange) {
                    return Unit.INSTANCE;
                }
            }
            String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            switch (string) {
                case "simple": {
                    INSTANCE.handleVelocity(event2);
                    break;
                }
                case "aac": 
                case "aaczero": 
                case "predictiona": 
                case "intavereduce": 
                case "reduce": 
                case "intave14.3.3": 
                case "reverse": 
                case "ghostblock": 
                case "intave14": 
                case "intaveb": 
                case "intavea": 
                case "jumpreset": 
                case "smoothreverse": {
                    hasReceivedVelocity = true;
                    break;
                }
                case "watchdogreduce": {
                    Double targetDistance;
                    EntityPlayer target;
                    EntityPlayer entityPlayer = target = INSTANCE.getNearestPlayerTarget();
                    if (entityPlayer != null) {
                        EntityPlayer it = entityPlayer;
                        boolean bl = false;
                        v4 = thePlayer.getDistanceSqToEntity(it);
                    } else {
                        v4 = targetDistance = null;
                    }
                    if (receiving || ticksSinceTeleport < 3 || thePlayer.isInWeb || thePlayer.isSwingInProgress || target != null && targetDistance != null && targetDistance <= 10.24) {
                        hasReceivedVelocity = true;
                        break;
                    }
                    if (!thePlayer.onGround && INSTANCE.getWatchdogReduceDelay()) {
                        delayedPackets.offer(packet);
                        active = true;
                        event2.cancelEvent();
                        ticksSinceVelocity = 0;
                        break;
                    }
                    hasReceivedVelocity = true;
                    break;
                }
                case "jump": {
                    hasReceivedVelocity = true;
                    break;
                }
                case "keepy": {
                    if (!(packet instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)packet).entityID != thePlayer.getEntityId()) break;
                    event2.cancelEvent();
                    thePlayer.motionY = (double)((S12PacketEntityVelocity)packet).motionY / 8000.0;
                    break;
                }
                case "grimc07": {
                    if (packet instanceof S12PacketEntityVelocity && thePlayer.getEntityId() == ((S12PacketEntityVelocity)packet).entityID) {
                        event2.cancelEvent();
                        grimCanCancel = true;
                        break;
                    }
                    if (!(packet instanceof S27PacketExplosion)) break;
                    event2.cancelEvent();
                    grimCanCancel = true;
                    break;
                }
                case "glitch": {
                    if (!thePlayer.onGround) {
                        return Unit.INSTANCE;
                    }
                    hasReceivedVelocity = true;
                    event2.cancelEvent();
                    break;
                }
                case "matrixreduce": {
                    if (!(packet instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)packet).entityID != thePlayer.getEntityId()) break;
                    ((S12PacketEntityVelocity)packet).motionX = (int)((double)((S12PacketEntityVelocity)packet).getMotionX() * 0.33);
                    ((S12PacketEntityVelocity)packet).motionZ = (int)((double)((S12PacketEntityVelocity)packet).getMotionZ() * 0.33);
                    if (!thePlayer.onGround) break;
                    ((S12PacketEntityVelocity)packet).motionX = (int)((double)((S12PacketEntityVelocity)packet).getMotionX() * 0.86);
                    ((S12PacketEntityVelocity)packet).motionZ = (int)((double)((S12PacketEntityVelocity)packet).getMotionZ() * 0.86);
                    break;
                }
                case "blocksmc": {
                    if (!(packet instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)packet).entityID != thePlayer.getEntityId()) break;
                    hasReceivedVelocity = true;
                    event2.cancelEvent();
                    PacketUtils.sendPacket$default(new C0BPacketEntityAction(thePlayer, C0BPacketEntityAction.Action.START_SNEAKING), false, 2, null);
                    PacketUtils.sendPacket$default(new C0BPacketEntityAction(thePlayer, C0BPacketEntityAction.Action.STOP_SNEAKING), false, 2, null);
                    break;
                }
                case "grimc03": {
                    if (!PlayerExtensionKt.isMoving(thePlayer)) break;
                    hasReceivedVelocity = true;
                    event2.cancelEvent();
                    break;
                }
                case "hypixel": {
                    hasReceivedVelocity = true;
                    if (!thePlayer.onGround && !absorbedVelocity) {
                        event2.cancelEvent();
                        absorbedVelocity = true;
                        return Unit.INSTANCE;
                    }
                    if (!(packet instanceof S12PacketEntityVelocity) || ((S12PacketEntityVelocity)packet).entityID != thePlayer.getEntityId()) break;
                    ((S12PacketEntityVelocity)packet).motionX = (int)(thePlayer.motionX * (double)8000);
                    ((S12PacketEntityVelocity)packet).motionZ = (int)(thePlayer.motionZ * (double)8000);
                    break;
                }
                case "hypixelair": {
                    hasReceivedVelocity = true;
                    event2.cancelEvent();
                    break;
                }
                case "vulcan": {
                    event2.cancelEvent();
                    break;
                }
                case "s32packet": {
                    hasReceivedVelocity = true;
                    event2.cancelEvent();
                }
            }
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "BlocksMC") && hasReceivedVelocity && packet instanceof C0BPacketEntityAction) {
            hasReceivedVelocity = false;
            event2.cancelEvent();
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Vulcan")) {
            if (Disabler.INSTANCE.handleEvents() && Disabler.INSTANCE.getVerusCombat() && (!Disabler.INSTANCE.getOnlyCombat() || Disabler.INSTANCE.isOnCombat())) {
                return Unit.INSTANCE;
            }
            if (packet instanceof S32PacketConfirmTransaction) {
                event2.cancelEvent();
                PacketUtils.sendPacket(new C0FPacketConfirmTransaction(transaction ? 1 : -1, transaction ? (short)-1 : 1, transaction), false);
                boolean bl = transaction = !transaction;
            }
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "S32Packet") && packet instanceof S32PacketConfirmTransaction) {
            if (!hasReceivedVelocity) {
                return Unit.INSTANCE;
            }
            event2.cancelEvent();
            hasReceivedVelocity = false;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$58(GameTickEvent it) {
        BlockPos pos;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!Intrinsics.areEqual(INSTANCE.getMode(), "GrimC03")) {
            return Unit.INSTANCE;
        }
        if (timerTicks > 0 && Velocity.INSTANCE.getMc().timer.timerSpeed <= 1.0f) {
            float timerSpeed = 0.8f + 0.2f * (float)(20 - timerTicks) / (float)20;
            Velocity.INSTANCE.getMc().timer.timerSpeed = RangesKt.coerceAtMost(timerSpeed, 1.0f);
            timerTicks += -1;
        } else if (Velocity.INSTANCE.getMc().timer.timerSpeed <= 1.0f) {
            Velocity.INSTANCE.getMc().timer.timerSpeed = 1.0f;
        }
        if (hasReceivedVelocity && INSTANCE.checkAir(pos = new BlockPos(player.posX, player.posY, player.posZ))) {
            hasReceivedVelocity = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onDelayPacket$lambda$60(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (event2.isCancelled()) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Delay")) {
            if (packet instanceof S32PacketConfirmTransaction || packet instanceof S12PacketEntityVelocity) {
                event2.cancelEvent();
                LinkedHashMap<Packet<?>, Long> linkedHashMap = packets;
                synchronized (linkedHashMap) {
                    boolean bl = false;
                    ((Map)packets).put(packet, System.currentTimeMillis());
                    Unit unit = Unit.INSTANCE;
                }
            }
            delayMode = true;
        } else {
            delayMode = false;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$61(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        packets.clear();
        return Unit.INSTANCE;
    }

    private static final Unit onGameLoop$lambda$62(GameLoopEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Delay")) {
            INSTANCE.sendPacketsByOrder(false);
        }
        return Unit.INSTANCE;
    }

    private static final boolean sendPacketsByOrder$lambda$64$lambda$63(boolean $velocity, Map.Entry entry) {
        boolean bl;
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        Object k = entry.getKey();
        Intrinsics.checkNotNullExpressionValue(k, "component1(...)");
        Packet packet = (Packet)k;
        Object v = entry.getValue();
        Intrinsics.checkNotNullExpressionValue(v, "component2(...)");
        Long timestamp = (Long)v;
        if ($velocity || timestamp <= System.currentTimeMillis() - (long)INSTANCE.getSpoofDelay()) {
            PacketUtils.INSTANCE.schedulePacketProcess(packet);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    private static final Unit onJump$lambda$65(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP thePlayer = Velocity.INSTANCE.getMc().thePlayer;
        if (thePlayer == null || PlayerExtensionKt.isInLiquid(thePlayer) || thePlayer.isInWeb) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "aacpush")) {
            jump = true;
            if (!thePlayer.isCollidedVertically) {
                event2.cancelEvent();
            }
        } else if (Intrinsics.areEqual(string2, "aaczero") && thePlayer.hurtTime > 0) {
            event2.cancelEvent();
        }
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$66(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (jumpFlag && thePlayer.onGround) {
            event2.setY(0.42);
            jumpFlag = false;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onStrafe$lambda$67(StrafeEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (StringsKt.equals(INSTANCE.getMode(), "WatchdogReduce", true) && INSTANCE.getWatchdogReduceJumpReset()) {
            int n = watchdogReduceTicksCount;
            watchdogReduceTicksCount = n + 1;
            if (player.hurtTime == 9 && watchdogReduceLastHurtTime != 9 && player.isSprinting() && player.onGround && !Velocity.INSTANCE.getMc().gameSettings.keyBindJump.isKeyDown()) {
                boolean ticksCondition;
                n = watchdogReduceHitsCount;
                watchdogReduceHitsCount = n + 1;
                boolean hitsCondition = watchdogReduceHitsCount >= INSTANCE.getWatchdogReduceHitsUntilJump();
                boolean bl = ticksCondition = watchdogReduceTicksCount >= INSTANCE.getWatchdogReduceTicksUntilJump();
                if ((hitsCondition || ticksCondition) && new java.util.Random().nextInt(100) < INSTANCE.getWatchdogReduceChance()) {
                    jumpFlag = true;
                    ClientUtilsKt.chat("\u00a77[WatchdogReduce] Jumpreset (Hits: " + watchdogReduceHitsCount + ", Ticks: " + watchdogReduceTicksCount + ")");
                    watchdogReduceHitsCount = 0;
                    watchdogReduceTicksCount = 0;
                }
            }
            watchdogReduceLastHurtTime = player.hurtTime;
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Jump") && hasReceivedVelocity) {
            if (!player.isJumping && RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 100, 1, null) < INSTANCE.getChance() && INSTANCE.shouldJump() && player.isSprinting() && player.onGround && player.hurtTime == 9) {
                PlayerExtensionKt.tryJump(player);
                limitUntilJump = 0;
            }
            hasReceivedVelocity = false;
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getJumpCooldownMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = string;
        if (Intrinsics.areEqual(string2, "ticks")) {
            var3_4 = limitUntilJump;
            limitUntilJump = var3_4 + 1;
        } else if (Intrinsics.areEqual(string2, "receivedhits") && player.hurtTime == 9) {
            var3_4 = limitUntilJump;
            limitUntilJump = var3_4 + 1;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onBlockBB$lambda$68(BlockBBEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Velocity.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(INSTANCE.getMode(), "GhostBlock") && hasReceivedVelocity) {
            IntRange intRange = INSTANCE.getHurtTimeRange();
            int n = intRange.getFirst();
            int n2 = intRange.getLast();
            int n3 = player.hurtTime;
            boolean bl = n <= n3 ? n3 <= n2 : false;
            if (bl) {
                if (event2.getBlock() instanceof BlockAir && event2.getY() == (int)Velocity.INSTANCE.getMc().thePlayer.posY + 1) {
                    event2.setBoundingBox(new AxisAlignedBB(event2.getX(), event2.getY(), event2.getZ(), (double)event2.getX() + 1.0, (double)event2.getY() + 1.0, (double)event2.getZ() + 1.0));
                }
            } else if (player.hurtTime == 0) {
                hasReceivedVelocity = false;
            }
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Velocity.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "horizontal", "getHorizontal()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "vertical", "getVertical()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "intave14Timer1", "getIntave14Timer1()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "intave14Timer2", "getIntave14Timer2()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "reverseStrength", "getReverseStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "reverse2Strength", "getReverse2Strength()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "onLook", "getOnLook()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "onlyWhenFacing", "getOnlyWhenFacing()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "maxAngleDifference", "getMaxAngleDifference()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "aacPushXZReducer", "getAacPushXZReducer()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "aacPushYReducer", "getAacPushYReducer()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "aacv4MotionReducer", "getAacv4MotionReducer()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "legitDisableInAir", "getLegitDisableInAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "chance", "getChance()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "jumpCooldownMode", "getJumpCooldownMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "ticksUntilJump", "getTicksUntilJump()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "hitsUntilJump", "getHitsUntilJump()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "hurtTimeRange", "getHurtTimeRange()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "predictionAClicks", "getPredictionAClicks()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "airDelay", "getAirDelay()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "airDelayTicks", "getAirDelayTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceChance", "getWatchdogReduceChance()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceLegitTiming", "getWatchdogReduceLegitTiming()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceHitsUntilJump", "getWatchdogReduceHitsUntilJump()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceTicksUntilJump", "getWatchdogReduceTicksUntilJump()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceDelay", "getWatchdogReduceDelay()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceDelayTicks", "getWatchdogReduceDelayTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "watchdogReduceJumpReset", "getWatchdogReduceJumpReset()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "spoofDelay", "getSpoofDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "reduceFactor", "getReduceFactor()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "hurtTime", "getHurtTime()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "reduceRange", "getReduceRange()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "pauseOnExplosion", "getPauseOnExplosion()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "ticksToPause", "getTicksToPause()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "maxXZMotion", "getMaxXZMotion()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "maxYMotion", "getMaxYMotion()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "clicks", "getClicks()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "hurtTimeToClick", "getHurtTimeToClick()I", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "whenFacingEnemyOnly", "getWhenFacingEnemyOnly()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "ignoreBlocking", "getIgnoreBlocking()Z", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "clickRange", "getClickRange()F", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "swingMode", "getSwingMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Velocity.class, "velocityState", "getVelocityState()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Velocity();
        object = new String[]{"Simple", "AAC", "AACPush", "AACZero", "AACv4", "Reverse", "SmoothReverse", "Jump", "Glitch", "Legit", "Intave13KeepLow", "Intave13Reverse", "Intave13Wall", "Intave13Old", "GhostBlock", "Vulcan", "S32Packet", "MatrixReduce", "KeepY", "Polar", "Intave14", "IntaveReduce", "PredictionA", "IntaveA", "IntaveB", "Delay", "GrimC03", "GrimC07", "Hypixel", "HypixelAir", "Click", "BlocksMC", "Intave14.3.3", "JumpReset", "Reduce", "WatchdogReduce"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Simple", null, 8, null);
        grimUseC06 = true;
        horizontal$delegate = Configurable.float$default(INSTANCE, "Horizontal", 0.0f, RangesKt.rangeTo(-1.0f, 1.0f), null, Velocity::horizontal_delegate$lambda$0, 8, null);
        vertical$delegate = Configurable.float$default(INSTANCE, "Vertical", 0.0f, RangesKt.rangeTo(-1.0f, 1.0f), null, Velocity::vertical_delegate$lambda$1, 8, null);
        intave14Timer1$delegate = Configurable.float$default(INSTANCE, "Intave14-Timer1", 0.3f, RangesKt.rangeTo(0.1f, 2.0f), null, Velocity::intave14Timer1_delegate$lambda$2, 8, null);
        intave14Timer2$delegate = Configurable.float$default(INSTANCE, "Intave14-Timer2", 5.0f, RangesKt.rangeTo(1.0f, 10.0f), null, Velocity::intave14Timer2_delegate$lambda$3, 8, null);
        reverseStrength$delegate = Configurable.float$default(INSTANCE, "ReverseStrength", 1.0f, RangesKt.rangeTo(0.1f, 1.0f), null, Velocity::reverseStrength_delegate$lambda$4, 8, null);
        reverse2Strength$delegate = Configurable.float$default(INSTANCE, "SmoothReverseStrength", 0.05f, RangesKt.rangeTo(0.02f, 0.1f), null, Velocity::reverse2Strength_delegate$lambda$5, 8, null);
        onLook$delegate = INSTANCE.boolean("onLook", false, Velocity::onLook_delegate$lambda$6);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 3.0f, RangesKt.rangeTo(1.0f, 5.0f), null, Velocity::range_delegate$lambda$7, 8, null);
        onlyWhenFacing$delegate = Configurable.boolean$default(INSTANCE, "OnlyWhenFacing", false, null, 4, null);
        maxAngleDifference$delegate = Configurable.float$default(INSTANCE, "MaxAngleDifference", 120.0f, RangesKt.rangeTo(10.0f, 360.0f), null, Velocity::maxAngleDifference_delegate$lambda$8, 8, null);
        aacPushXZReducer$delegate = Configurable.float$default(INSTANCE, "AACPushXZReducer", 2.0f, RangesKt.rangeTo(1.0f, 3.0f), null, Velocity::aacPushXZReducer_delegate$lambda$9, 8, null);
        aacPushYReducer$delegate = INSTANCE.boolean("AACPushYReducer", true, Velocity::aacPushYReducer_delegate$lambda$10);
        aacv4MotionReducer$delegate = Configurable.float$default(INSTANCE, "AACv4MotionReducer", 0.62f, RangesKt.rangeTo(0.0f, 1.0f), null, Velocity::aacv4MotionReducer_delegate$lambda$11, 8, null);
        legitDisableInAir$delegate = INSTANCE.boolean("DisableInAir", true, Velocity::legitDisableInAir_delegate$lambda$12);
        chance$delegate = Configurable.int$default(INSTANCE, "Chance", 100, new IntRange(0, 100), null, Velocity::chance_delegate$lambda$13, 8, null);
        object = new String[]{"Ticks", "ReceivedHits"};
        jumpCooldownMode$delegate = INSTANCE.choices("JumpCooldownMode", (String[])object, "Ticks", Velocity::jumpCooldownMode_delegate$lambda$14);
        ticksUntilJump$delegate = Configurable.int$default(INSTANCE, "TicksUntilJump", 4, new IntRange(0, 20), null, Velocity::ticksUntilJump_delegate$lambda$15, 8, null);
        hitsUntilJump$delegate = Configurable.int$default(INSTANCE, "ReceivedHitsUntilJump", 2, new IntRange(0, 5), null, Velocity::hitsUntilJump_delegate$lambda$16, 8, null);
        hurtTimeRange$delegate = Configurable.intRange$default(INSTANCE, "HurtTime", new IntRange(1, 9), new IntRange(1, 10), null, Velocity::hurtTimeRange_delegate$lambda$17, 8, null);
        predictionAClicks$delegate = Configurable.intRange$default(INSTANCE, "PredictionAClicks", new IntRange(0, 2), new IntRange(0, 20), null, Velocity::predictionAClicks_delegate$lambda$18, 8, null);
        airDelay$delegate = INSTANCE.boolean("Air Delay", false, Velocity::airDelay_delegate$lambda$19);
        airDelayTicks$delegate = Configurable.int$default(INSTANCE, "Air Delay Ticks", 3, new IntRange(1, 20), null, Velocity::airDelayTicks_delegate$lambda$20, 8, null);
        watchdogReduceChance$delegate = Configurable.int$default(INSTANCE, "Chance", 100, new IntRange(0, 100), null, Velocity::watchdogReduceChance_delegate$lambda$21, 8, null);
        watchdogReduceLegitTiming$delegate = INSTANCE.boolean("Legit Timing", false, Velocity::watchdogReduceLegitTiming_delegate$lambda$22);
        watchdogReduceHitsUntilJump$delegate = Configurable.int$default(INSTANCE, "Hits Until Jump", 2, new IntRange(1, 10), null, Velocity::watchdogReduceHitsUntilJump_delegate$lambda$23, 8, null);
        watchdogReduceTicksUntilJump$delegate = Configurable.int$default(INSTANCE, "Ticks Until Jump", 2, new IntRange(1, 100), null, Velocity::watchdogReduceTicksUntilJump_delegate$lambda$24, 8, null);
        watchdogReduceDelay$delegate = INSTANCE.boolean("Delay", false, Velocity::watchdogReduceDelay_delegate$lambda$25);
        watchdogReduceDelayTicks$delegate = Configurable.int$default(INSTANCE, "Delay Ticks", 1, new IntRange(1, 20), null, Velocity::watchdogReduceDelayTicks_delegate$lambda$26, 8, null);
        watchdogReduceJumpReset$delegate = INSTANCE.boolean("JumpReset", true, Velocity::watchdogReduceJumpReset_delegate$lambda$27);
        spoofDelay$delegate = Configurable.int$default(INSTANCE, "SpoofDelay", 500, new IntRange(0, 5000), null, Velocity::spoofDelay_delegate$lambda$28, 8, null);
        reduceFactor$delegate = Configurable.float$default(INSTANCE, "Factor", 0.6f, RangesKt.rangeTo(0.6f, 1.0f), null, Velocity::reduceFactor_delegate$lambda$29, 8, null);
        hurtTime$delegate = Configurable.int$default(INSTANCE, "HurtTime", 9, new IntRange(1, 10), null, Velocity::hurtTime_delegate$lambda$30, 8, null);
        reduceRange$delegate = Configurable.float$default(INSTANCE, "ReduceRange", 3.0f, RangesKt.rangeTo(1.0f, 6.0f), null, Velocity::reduceRange_delegate$lambda$31, 8, null);
        pauseOnExplosion$delegate = Configurable.boolean$default(INSTANCE, "PauseOnExplosion", true, null, 4, null);
        ticksToPause$delegate = Configurable.int$default(INSTANCE, "TicksToPause", 20, new IntRange(1, 50), null, Velocity::ticksToPause_delegate$lambda$32, 8, null);
        limitMaxMotionValue = INSTANCE.boolean("LimitMaxMotion", false, Velocity::limitMaxMotionValue$lambda$33);
        maxXZMotion$delegate = Configurable.float$default(INSTANCE, "MaxXZMotion", 0.4f, RangesKt.rangeTo(0.0f, 1.9f), null, Velocity::maxXZMotion_delegate$lambda$34, 8, null);
        maxYMotion$delegate = Configurable.float$default(INSTANCE, "MaxYMotion", 0.36f, RangesKt.rangeTo(0.0f, 0.46f), null, Velocity::maxYMotion_delegate$lambda$35, 8, null);
        clicks$delegate = Configurable.intRange$default(INSTANCE, "Clicks", new IntRange(3, 5), new IntRange(1, 20), null, Velocity::clicks_delegate$lambda$36, 8, null);
        hurtTimeToClick$delegate = Configurable.int$default(INSTANCE, "HurtTimeToClick", 10, new IntRange(0, 10), null, Velocity::hurtTimeToClick_delegate$lambda$37, 8, null);
        whenFacingEnemyOnly$delegate = INSTANCE.boolean("WhenFacingEnemyOnly", true, Velocity::whenFacingEnemyOnly_delegate$lambda$38);
        ignoreBlocking$delegate = INSTANCE.boolean("IgnoreBlocking", false, Velocity::ignoreBlocking_delegate$lambda$39);
        clickRange$delegate = Configurable.float$default(INSTANCE, "ClickRange", 3.0f, RangesKt.rangeTo(1.0f, 6.0f), null, Velocity::clickRange_delegate$lambda$40, 8, null);
        object = new String[]{"Off", "Normal", "Packet"};
        swingMode$delegate = INSTANCE.choices("SwingMode", (String[])object, "Normal", Velocity::swingMode_delegate$lambda$41);
        object = new String[]{"Both", "Ground", "Air"};
        velocityState$delegate = Configurable.choices$default(INSTANCE, "State", (String[])object, "Both", null, 8, null);
        velocityTimer = new MSTimer();
        packets = new LinkedHashMap();
        delayedPackets = new ConcurrentLinkedDeque();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Velocity::onUpdate$lambda$44;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onGameTick$lambda$54;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onAttack$lambda$55;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        priority$iv = 1;
        action$iv = Velocity::onPacket$lambda$57;
        always$iv = false;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onTick$lambda$58;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onDelayPacket$lambda$60;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onDelayPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onWorld$lambda$61;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onGameLoop$lambda$62;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onJump$lambda$65;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onJump = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onMove$lambda$66;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onStrafe$lambda$67;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Velocity::onBlockBB$lambda$68;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(BlockBBEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onBlockBB = Unit.INSTANCE;
    }
}

