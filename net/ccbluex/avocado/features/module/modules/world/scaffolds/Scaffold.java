/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.world.scaffolds;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import java.util.Comparator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntRangeValue;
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
import net.ccbluex.avocado.event.MoveEvent;
import net.ccbluex.avocado.event.MovementInputEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.SneakSlowDownEvent;
import net.ccbluex.avocado.event.StrafeEvent;
import net.ccbluex.avocado.event.async.ExtensionsKt;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.StrafeFix;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Tower;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.block.PlaceInfo;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.InputExtensionsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.MovingObjectExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.extensions.RangeIterator;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.PlaceRotation;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationSettingsWithRotationModes;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.ccbluex.avocado.utils.timing.DelayTimer;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickDelayTimer;
import net.ccbluex.avocado.utils.timing.TimeUtils;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldSettings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bT\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t*\u0002\u00fc\u0001\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u00f3\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u00a2\u0002\u001a\u00030\u00a3\u0002H\u0016J\b\u0010\u00b2\u0002\u001a\u00030\u00a3\u0002J\u001d\u0010\u00b3\u0002\u001a\u00030\u00a3\u00022\b\u0010\u00b4\u0002\u001a\u00030\u008a\u00022\u0007\u0010\u00b5\u0002\u001a\u00020\u0015H\u0002J\u001c\u0010\u00b6\u0002\u001a\u00030\u00a3\u00022\u0007\u0010\u00b7\u0002\u001a\u00020\u000f2\u0007\u0010\u00b8\u0002\u001a\u00020\u000fH\u0002J\u0014\u0010\u00b9\u0002\u001a\u00030\u00a3\u00022\b\u0010\u00ba\u0002\u001a\u00030\u00bb\u0002H\u0002J2\u0010\u00bc\u0002\u001a\u00030\u00a3\u00022\n\u0010\u00bd\u0002\u001a\u0005\u0018\u00010\u00be\u00022\u0007\u0010\u00bf\u0002\u001a\u00020\u000f2\u0011\b\u0002\u0010\u00c0\u0002\u001a\n\u0012\u0005\u0012\u00030\u00a3\u00020\u00c1\u0002H\u0002J\n\u0010\u00c2\u0002\u001a\u00030\u00a3\u0002H\u0016J.\u0010\u00c9\u0002\u001a\u00020\u000f2\b\u0010\u00ca\u0002\u001a\u00030\u00cb\u00022\u0007\u0010\u00cc\u0002\u001a\u00020\u000f2\u0007\u0010\u00b8\u0002\u001a\u00020\u000f2\t\b\u0002\u0010\u00cd\u0002\u001a\u00020\u000fJ1\u0010\u00ce\u0002\u001a\u00030\u00cf\u00022\b\u0010\u00d0\u0002\u001a\u00030\u00cf\u00022\b\u0010\u00d1\u0002\u001a\u00030\u00d2\u00022\b\u0010\u00d3\u0002\u001a\u00030\u00cf\u00022\u0007\u0010\u00d4\u0002\u001a\u00020\u000fH\u0002JP\u0010\u00d5\u0002\u001a\u0005\u0018\u00010\u00f0\u00012\b\u0010\u00d3\u0002\u001a\u00030\u00cb\u00022\b\u0010\u00d6\u0002\u001a\u00030\u00cb\u00022\b\u0010\u00d7\u0002\u001a\u00030\u00cf\u00022\b\u0010\u00d8\u0002\u001a\u00030\u00d2\u00022\b\u0010\u00d9\u0002\u001a\u00030\u00cf\u00022\u0007\u0010\u00da\u0002\u001a\u00020\u001b2\u0007\u0010\u00cc\u0002\u001a\u00020\u000fH\u0002J\u0014\u0010\u00db\u0002\u001a\u00030\u008a\u00022\b\u0010\u00dc\u0002\u001a\u00030\u008a\u0002H\u0002J\u001f\u0010\u00dd\u0002\u001a\u0005\u0018\u00010\u00be\u00022\b\u0010\u00b4\u0002\u001a\u00030\u008a\u00022\u0007\u0010\u00da\u0002\u001a\u00020\u001bH\u0002J,\u0010\u00de\u0002\u001a\u00030\u00f0\u00012\b\u0010\u00df\u0002\u001a\u00030\u00f0\u00012\n\u0010\u00e0\u0002\u001a\u0005\u0018\u00010\u00f0\u00012\n\b\u0002\u0010\u00b4\u0002\u001a\u00030\u008a\u0002H\u0002J\u0014\u0010\u00e1\u0002\u001a\u00030\u00a3\u00022\b\u0010\u00e2\u0002\u001a\u00030\u00e3\u0002H\u0002J\n\u0010\u00e4\u0002\u001a\u00030\u00a3\u0002H\u0002JO\u0010\u00e5\u0002\u001a\u00020\u000f2\b\u0010\u00e2\u0002\u001a\u00030\u00e3\u00022\b\u0010\u00e6\u0002\u001a\u00030\u00cb\u00022\b\u0010\u00d8\u0002\u001a\u00030\u00d2\u00022\b\u0010\u00e7\u0002\u001a\u00030\u00cf\u00022\t\b\u0002\u0010\u00e8\u0002\u001a\u00020\u000f2\u0011\b\u0002\u0010\u00c0\u0002\u001a\n\u0012\u0005\u0012\u00030\u00a3\u00020\u00c1\u0002H\u0002J\u0012\u0010\u00e9\u0002\u001a\u00030\u00a3\u00022\b\u0010\u00ea\u0002\u001a\u00030\u00eb\u0002J\u0013\u0010\u00ed\u0002\u001a\u00030\u00a3\u00022\u0007\u0010\u00b5\u0002\u001a\u00020\u0015H\u0002J\u0014\u0010\u00f0\u0002\u001a\u00030\u00a3\u00022\b\u0010\u00ea\u0002\u001a\u00030\u00eb\u0002H\u0002J\u0014\u0010\u00f1\u0002\u001a\u00030\u008a\u00022\b\u0010\u00f2\u0002\u001a\u00030\u008a\u0002H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\u001a\u0004\b\b\u0010\t*\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\tR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001dR\u000e\u0010#\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\u001b\u0010+\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\u0013\u001a\u0004\b,\u0010\u0011R\u001b\u0010.\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b/\u0010\u0011R\u001b\u00101\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b2\u0010(R\u001b\u00104\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\r\u001a\u0004\b5\u0010\tR\u001b\u00107\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\r\u001a\u0004\b8\u0010\tR\u001b\u0010:\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u0013\u001a\u0004\b;\u0010\u0011R\u001b\u0010=\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\u0013\u001a\u0004\b>\u0010\u0011R\u001b\u0010@\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\u0019\u001a\u0004\bA\u0010\u0017R\u001b\u0010C\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bD\u0010\u0011R\u001b\u0010G\u001a\u00020\u000f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u0010\u0013\u001a\u0004\bH\u0010\u0011R\u001b\u0010J\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bK\u0010\u0011R\u001b\u0010M\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\u0013\u001a\u0004\bN\u0010\u0011R\u001b\u0010P\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010*\u001a\u0004\bQ\u0010(R\u001b\u0010S\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bU\u0010\u0013\u001a\u0004\bT\u0010\u0011R\u001b\u0010V\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bX\u0010\u0013\u001a\u0004\bW\u0010\u0011R\u001b\u0010Y\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b[\u0010\u001f\u001a\u0004\bZ\u0010\u001dR\u001b\u0010\\\u001a\u00020\u000f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b^\u0010\u0013\u001a\u0004\b]\u0010\u0011R\u001b\u0010_\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\ba\u0010*\u001a\u0004\b`\u0010(R\u001b\u0010b\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bd\u0010\u0013\u001a\u0004\bc\u0010\u0011R\u001b\u0010e\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bg\u0010*\u001a\u0004\bf\u0010(R\u001b\u0010h\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bj\u0010*\u001a\u0004\bi\u0010(R\u001b\u0010k\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bm\u0010*\u001a\u0004\bl\u0010(R\u001b\u0010n\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bp\u0010\u0013\u001a\u0004\bo\u0010\u0011R\u001b\u0010q\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bs\u0010\u0019\u001a\u0004\br\u0010\u0017R\u001b\u0010t\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bv\u0010\u0019\u001a\u0004\bu\u0010\u0017R\u001b\u0010w\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\by\u0010\u0013\u001a\u0004\bx\u0010\u0011R\u000e\u0010z\u001a\u00020{X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010|\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\u001a\u0004\b~\u0010\t*\u0004\b}\u0010\u0007R\u001d\u0010\u007f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0081\u0001\u0010\r\u001a\u0005\b\u0080\u0001\u0010\tR\u001e\u0010\u0082\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0013\u001a\u0005\b\u0083\u0001\u0010\u0011R\u001e\u0010\u0085\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u001f\u001a\u0005\b\u0086\u0001\u0010\u001dR\u001e\u0010\u0088\u0001\u001a\u00020\u000f8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0013\u001a\u0005\b\u0089\u0001\u0010\u0011R\u001e\u0010\u008b\u0001\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008d\u0001\u0010*\u001a\u0005\b\u008c\u0001\u0010(R\u001e\u0010\u008e\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u001f\u001a\u0005\b\u008f\u0001\u0010\u001dR\u001e\u0010\u0091\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u0013\u001a\u0005\b\u0092\u0001\u0010\u0011R\u001e\u0010\u0094\u0001\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0096\u0001\u0010*\u001a\u0005\b\u0095\u0001\u0010(R\u001e\u0010\u0097\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u0013\u001a\u0005\b\u0098\u0001\u0010\u0011R\u000f\u0010\u009a\u0001\u001a\u00020{X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u009b\u0001\u001a\u00030\u009c\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u009d\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u001f\u001a\u0005\b\u009e\u0001\u0010\u001dR\u001e\u0010\u00a0\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a2\u0001\u0010\u0013\u001a\u0005\b\u00a1\u0001\u0010\u0011R\u001e\u0010\u00a3\u0001\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a5\u0001\u0010\r\u001a\u0005\b\u00a4\u0001\u0010\tR\u001e\u0010\u00a6\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a8\u0001\u0010\u001f\u001a\u0005\b\u00a7\u0001\u0010\u001dR\u001e\u0010\u00a9\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ab\u0001\u0010\r\u001a\u0005\b\u00aa\u0001\u0010\tR\u001e\u0010\u00ac\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ae\u0001\u0010\u001f\u001a\u0005\b\u00ad\u0001\u0010\u001dR\u001e\u0010\u00af\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b1\u0001\u0010\u001f\u001a\u0005\b\u00b0\u0001\u0010\u001dR\u001e\u0010\u00b2\u0001\u001a\u00020&8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b4\u0001\u0010*\u001a\u0005\b\u00b3\u0001\u0010(R\u001e\u0010\u00b5\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b7\u0001\u0010\u0013\u001a\u0005\b\u00b6\u0001\u0010\u0011R\u001e\u0010\u00b8\u0001\u001a\u00020\u001b8FX\u0086\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ba\u0001\u0010\u001f\u001a\u0005\b\u00b9\u0001\u0010\u001dR\u001e\u0010\u00bb\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00bd\u0001\u0010\u001f\u001a\u0005\b\u00bc\u0001\u0010\u001dR\u001e\u0010\u00be\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00c0\u0001\u0010\u0013\u001a\u0005\b\u00bf\u0001\u0010\u0011R\u001e\u0010\u00c1\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00c3\u0001\u0010\u001f\u001a\u0005\b\u00c2\u0001\u0010\u001dR\u001e\u0010\u00c4\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00c6\u0001\u0010\u0013\u001a\u0005\b\u00c5\u0001\u0010\u0011R\u001e\u0010\u00c7\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00c9\u0001\u0010\u0013\u001a\u0005\b\u00c8\u0001\u0010\u0011R\u001e\u0010\u00ca\u0001\u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00cc\u0001\u0010\u001f\u001a\u0005\b\u00cb\u0001\u0010\u001dR\u001e\u0010\u00cd\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00cf\u0001\u0010\u0013\u001a\u0005\b\u00ce\u0001\u0010\u0011R\u001e\u0010\u00d0\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00d2\u0001\u0010\u0013\u001a\u0005\b\u00d1\u0001\u0010\u0011R\u001e\u0010\u00d3\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00d5\u0001\u0010\u0013\u001a\u0005\b\u00d4\u0001\u0010\u0011R'\u0010\u00d6\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u00d7\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00da\u0001\u0010\u00db\u0001\u001a\u0006\b\u00d8\u0001\u0010\u00d9\u0001R'\u0010\u00dc\u0001\u001a\t\u0012\u0004\u0012\u00020\u001b0\u00d7\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00de\u0001\u0010\u00db\u0001\u001a\u0006\b\u00dd\u0001\u0010\u00d9\u0001R\u001e\u0010\u00df\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e1\u0001\u0010\u0013\u001a\u0005\b\u00e0\u0001\u0010\u0011R\u001e\u0010\u00e2\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e4\u0001\u0010\u0013\u001a\u0005\b\u00e3\u0001\u0010\u0011R\u000f\u0010\u00e5\u0001\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u00e6\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e8\u0001\u0010\u0013\u001a\u0005\b\u00e7\u0001\u0010\u0011R\u001e\u0010\u00e9\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00eb\u0001\u0010F\u001a\u0005\b\u00ea\u0001\u0010\u0011R\u001e\u0010\u00ec\u0001\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ee\u0001\u0010F\u001a\u0005\b\u00ed\u0001\u0010\u0011R\"\u0010\u00ef\u0001\u001a\u0005\u0018\u00010\u00f0\u0001X\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u00f1\u0001\u0010\u00f2\u0001\"\u0006\b\u00f3\u0001\u0010\u00f4\u0001R\u000f\u0010\u00f5\u0001\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u00f6\u0001\u001a\u00020\u000f8F\u00a2\u0006\u0007\u001a\u0005\b\u00f7\u0001\u0010\u0011R\u0016\u0010\u00f8\u0001\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00f9\u0001\u0010\u0011R\u000f\u0010\u00fa\u0001\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u00fb\u0001\u001a\u00030\u00fc\u0001X\u0082\u0004\u00a2\u0006\u0005\n\u0003\u0010\u00fd\u0001R\u0010\u0010\u00fe\u0001\u001a\u00030\u00ff\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0081\u0002\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u0082\u0002\u0010\u0011\"\u0006\b\u0083\u0002\u0010\u0084\u0002R\u000f\u0010\u0085\u0002\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0086\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010\u0011R\u0013\u0010\u0087\u0002\u001a\u00020\u000f8F\u00a2\u0006\u0007\u001a\u0005\b\u0088\u0002\u0010\u0011R\u0018\u0010\u0089\u0002\u001a\u00030\u008a\u00028BX\u0082\u0004\u00a2\u0006\b\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0010\u0010\u008d\u0002\u001a\u00030\u008e\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0090\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0090\u0002\u0010\u0011R\u000f\u0010\u0091\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0092\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010\u0011R\u0016\u0010\u0093\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0093\u0002\u0010\u0011R\u0012\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u008a\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0002\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0096\u0002\u001a\u00030\u0097\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0098\u0002\u001a\u00030\u0099\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u009a\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u009a\u0002\u0010\u0011R\u000f\u0010\u009b\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0002\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u00a0\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a1\u0002\u0010\u0011R\u0018\u0010\u00a4\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00a5\u0002\u0010\u00a6\u0002R\u0018\u0010\u00a8\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00a9\u0002\u0010\u00a6\u0002R\u0018\u0010\u00aa\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00ab\u0002\u0010\u00a6\u0002R\u0018\u0010\u00ac\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00ad\u0002\u0010\u00a6\u0002R\u0018\u0010\u00ae\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00af\u0002\u0010\u00a6\u0002R\u0018\u0010\u00b0\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00b1\u0002\u0010\u00a6\u0002R\u0018\u0010\u00c3\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00c4\u0002\u0010\u00a6\u0002R\u0018\u0010\u00c5\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00c6\u0002\u0010\u00a6\u0002R\u0018\u0010\u00c7\u0002\u001a\u00030\u00a3\u0002\u00a2\u0006\r\n\u0003\u0010\u00a7\u0002\u001a\u0006\b\u00c8\u0002\u0010\u00a6\u0002R\u000f\u0010\u00ec\u0002\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u00ee\u0002\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00ef\u0002\u0010\t\u00a8\u0006\u00f4\u0002"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "towerMode", "", "getTowerMode$delegate", "(Lnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold;)Ljava/lang/Object;", "getTowerMode", "()Ljava/lang/String;", "scaffoldMode", "getScaffoldMode", "scaffoldMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "omniDirectionalExpand", "", "getOmniDirectionalExpand", "()Z", "omniDirectionalExpand$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "expandLength", "", "getExpandLength", "()I", "expandLength$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "breezilyEdgeDistanceMin", "", "getBreezilyEdgeDistanceMin", "()F", "breezilyEdgeDistanceMin$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "breezilyEdgeDistanceMax", "getBreezilyEdgeDistanceMax", "breezilyEdgeDistanceMax$delegate", "placeDelayValue", "Lnet/ccbluex/avocado/config/BoolValue;", "delay", "Lkotlin/ranges/IntRange;", "getDelay", "()Lkotlin/ranges/IntRange;", "delay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "extraClicks", "getExtraClicks", "extraClicks$delegate", "simulateDoubleClicking", "getSimulateDoubleClicking", "simulateDoubleClicking$delegate", "extraClickCPS", "getExtraClickCPS", "extraClickCPS$delegate", "placementAttempt", "getPlacementAttempt", "placementAttempt$delegate", "autoBlock", "getAutoBlock", "autoBlock$delegate", "sortByHighestAmount", "getSortByHighestAmount", "sortByHighestAmount$delegate", "earlySwitch", "getEarlySwitch", "earlySwitch$delegate", "amountBeforeSwitch", "getAmountBeforeSwitch", "amountBeforeSwitch$delegate", "autoF5", "getAutoF5", "autoF5$delegate", "Lnet/ccbluex/avocado/config/Value;", "sprint", "getSprint", "sprint$delegate", "swing", "getSwing", "swing$delegate", "down", "getDown", "down$delegate", "ticksUntilRotation", "getTicksUntilRotation", "ticksUntilRotation$delegate", "waitForRots", "getWaitForRots", "waitForRots$delegate", "useOptimizedPitch", "getUseOptimizedPitch", "useOptimizedPitch$delegate", "customGodPitch", "getCustomGodPitch", "customGodPitch$delegate", "jumpAutomatically", "getJumpAutomatically", "jumpAutomatically$delegate", "blocksToJumpRange", "getBlocksToJumpRange", "blocksToJumpRange$delegate", "startHorizontally", "getStartHorizontally", "startHorizontally$delegate", "horizontalPlacementsRange", "getHorizontalPlacementsRange", "horizontalPlacementsRange$delegate", "verticalPlacementsRange", "getVerticalPlacementsRange", "verticalPlacementsRange$delegate", "jumpTicksRange", "getJumpTicksRange", "jumpTicksRange$delegate", "allowClutching", "getAllowClutching", "allowClutching$delegate", "horizontalClutchBlocks", "getHorizontalClutchBlocks", "horizontalClutchBlocks$delegate", "verticalClutchBlocks", "getVerticalClutchBlocks", "verticalClutchBlocks$delegate", "blockSafe", "getBlockSafe", "blockSafe$delegate", "eagleValue", "Lnet/ccbluex/avocado/config/ListValue;", "eagle", "getEagle$delegate", "getEagle", "eagleMode", "getEagleMode", "eagleMode$delegate", "adjustedSneakSpeed", "getAdjustedSneakSpeed", "adjustedSneakSpeed$delegate", "eagleSpeed", "getEagleSpeed", "eagleSpeed$delegate", "eagleSprint", "getEagleSprint", "eagleSprint$delegate", "blocksToEagle", "getBlocksToEagle", "blocksToEagle$delegate", "edgeDistance", "getEdgeDistance", "edgeDistance$delegate", "useMaxSneakTime", "getUseMaxSneakTime", "useMaxSneakTime$delegate", "maxSneakTicks", "getMaxSneakTicks", "maxSneakTicks$delegate", "blockSneakingAgainUntilOnGround", "getBlockSneakingAgainUntilOnGround", "blockSneakingAgainUntilOnGround$delegate", "modeList", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettingsWithRotationModes;", "aacYawOffset", "getAacYawOffset", "aacYawOffset$delegate", "moveFixValue", "getMoveFixValue", "moveFixValue$delegate", "searchMode", "getSearchMode", "searchMode$delegate", "minDist", "getMinDist", "minDist$delegate", "zitterMode", "getZitterMode", "zitterMode$delegate", "zitterSpeed", "getZitterSpeed", "zitterSpeed$delegate", "zitterStrength", "getZitterStrength", "zitterStrength$delegate", "zitterTicks", "getZitterTicks", "zitterTicks$delegate", "useSneakMidAir", "getUseSneakMidAir", "useSneakMidAir$delegate", "timer", "getTimer", "timer$delegate", "speedModifier", "getSpeedModifier", "speedModifier$delegate", "speedLimiter", "getSpeedLimiter", "speedLimiter$delegate", "speedLimit", "getSpeedLimit", "speedLimit$delegate", "slow", "getSlow", "slow$delegate", "slowGround", "getSlowGround", "slowGround$delegate", "slowSpeed", "getSlowSpeed", "slowSpeed$delegate", "autoJump", "getAutoJump", "autoJump$delegate", "matrixAutoJump", "getMatrixAutoJump", "matrixAutoJump$delegate", "jumpStrafe", "getJumpStrafe", "jumpStrafe$delegate", "jumpStraightStrafe", "Lkotlin/ranges/ClosedFloatingPointRange;", "getJumpStraightStrafe", "()Lkotlin/ranges/ClosedFloatingPointRange;", "jumpStraightStrafe$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "jumpDiagonalStrafe", "getJumpDiagonalStrafe", "jumpDiagonalStrafe$delegate", "sameY", "getSameY", "sameY$delegate", "jumpOnUserInput", "getJumpOnUserInput", "jumpOnUserInput$delegate", "safeWalkValue", "airSafe", "getAirSafe", "airSafe$delegate", "mark", "getMark", "mark$delegate", "trackCPS", "getTrackCPS", "trackCPS$delegate", "placeRotation", "Lnet/ccbluex/avocado/utils/rotation/PlaceRotation;", "getPlaceRotation", "()Lnet/ccbluex/avocado/utils/rotation/PlaceRotation;", "setPlaceRotation", "(Lnet/ccbluex/avocado/utils/rotation/PlaceRotation;)V", "launchY", "shouldJumpOnInput", "getShouldJumpOnInput", "shouldKeepLaunchPosition", "getShouldKeepLaunchPosition", "zitterDirection", "delayTimer", "net/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold$delayTimer$1", "Lnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold$delayTimer$1;", "zitterTickTimer", "Lnet/ccbluex/avocado/utils/timing/TickDelayTimer;", "placedBlocksWithoutEagle", "eagleSneaking", "getEagleSneaking", "setEagleSneaking", "(Z)V", "requestedStopSneak", "isEagleEnabled", "shouldGoDown", "getShouldGoDown", "currRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "getCurrRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "extraClick", "Lnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold$ExtraClickInfo;", "blocksPlacedUntilJump", "isManualJumpOptionActive", "blocksToJump", "isGodBridgeEnabled", "isBreezilyEnabled", "godBridgeTargetRotation", "breezilyLastSideways", "breezilyLastAirTime", "", "breezilyEdgeDist", "", "isLookingDiagonally", "ticksUntilJump", "blocksUntilAxisChange", "jumpTicks", "horizontalPlacements", "verticalPlacements", "shouldPlaceHorizontally", "getShouldPlaceHorizontally", "onEnable", "", "onUpdate", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onStrafe", "getOnStrafe", "onRotationUpdate", "getOnRotationUpdate", "onTick", "getOnTick", "onSneakSlowDown", "getOnSneakSlowDown", "onMovementInput", "getOnMovementInput", "update", "setRotation", "rotation", "ticks", "findBlock", "expand", "area", "place", "placeInfo", "Lnet/ccbluex/avocado/utils/block/PlaceInfo;", "doPlaceAttempt", "raytrace", "Lnet/minecraft/util/MovingObjectPosition;", "lastClick", "onSuccess", "Lkotlin/Function0;", "onDisable", "onMove", "getOnMove", "jumpHandler", "getJumpHandler", "onRender3D", "getOnRender3D", "search", "blockPosition", "Lnet/minecraft/util/BlockPos;", "raycast", "horizontalOnly", "modifyVec", "Lnet/minecraft/util/Vec3;", "original", "direction", "Lnet/minecraft/util/EnumFacing;", "pos", "shouldModify", "findTargetPlace", "offsetPos", "vec3", "side", "eyes", "maxReach", "getScaffoldRotation", "baseRotation", "performBlockRaytrace", "compareDifferences", "new", "old", "findBlockToSwitchNextTick", "stack", "Lnet/minecraft/item/ItemStack;", "updatePlacedBlocksForTelly", "tryToPlaceBlock", "clickPos", "hitVec", "attempt", "handleMovementOptions", "input", "Lnet/minecraft/util/MovementInput;", "isOnRightSide", "generateGodBridgeRotations", "tag", "getTag", "applyBreezilyInput", "getBreezilyRotation", "placeRot", "ExtraClickInfo", "Avocado"})
@SourceDebugExtension(value={"SMAP\nScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scaffold.kt\nnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,1453:1\n1053#2:1454\n1863#2,2:1455\n22#3,7:1457\n22#3,7:1464\n22#3,7:1471\n22#3,7:1478\n22#3,7:1485\n22#3,7:1492\n22#3,7:1499\n22#3,7:1506\n*S KotlinDebug\n*F\n+ 1 Scaffold.kt\nnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold\n*L\n712#1:1454\n714#1:1455,2\n462#1:1457,7\n511#1:1464,7\n551#1:1471,7\n605#1:1478,7\n614#1:1485,7\n851#1:1492,7\n863#1:1499,7\n874#1:1506,7\n*E\n"})
public final class Scaffold
extends Module {
    @NotNull
    public static final Scaffold INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue scaffoldMode$delegate;
    @NotNull
    private static final BoolValue omniDirectionalExpand$delegate;
    @NotNull
    private static final IntValue expandLength$delegate;
    @NotNull
    private static final FloatValue breezilyEdgeDistanceMin$delegate;
    @NotNull
    private static final FloatValue breezilyEdgeDistanceMax$delegate;
    @NotNull
    private static final BoolValue placeDelayValue;
    @NotNull
    private static final IntRangeValue delay$delegate;
    @NotNull
    private static final BoolValue extraClicks$delegate;
    @NotNull
    private static final BoolValue simulateDoubleClicking$delegate;
    @NotNull
    private static final IntRangeValue extraClickCPS$delegate;
    @NotNull
    private static final ListValue placementAttempt$delegate;
    @NotNull
    private static final ListValue autoBlock$delegate;
    @NotNull
    private static final BoolValue sortByHighestAmount$delegate;
    @NotNull
    private static final BoolValue earlySwitch$delegate;
    @NotNull
    private static final IntValue amountBeforeSwitch$delegate;
    @NotNull
    private static final Value autoF5$delegate;
    @NotNull
    private static final BoolValue sprint$delegate;
    @NotNull
    private static final Value swing$delegate;
    @NotNull
    private static final BoolValue down$delegate;
    @NotNull
    private static final IntRangeValue ticksUntilRotation$delegate;
    @NotNull
    private static final BoolValue waitForRots$delegate;
    @NotNull
    private static final BoolValue useOptimizedPitch$delegate;
    @NotNull
    private static final FloatValue customGodPitch$delegate;
    @NotNull
    private static final BoolValue jumpAutomatically$delegate;
    @NotNull
    private static final IntRangeValue blocksToJumpRange$delegate;
    @NotNull
    private static final BoolValue startHorizontally$delegate;
    @NotNull
    private static final IntRangeValue horizontalPlacementsRange$delegate;
    @NotNull
    private static final IntRangeValue verticalPlacementsRange$delegate;
    @NotNull
    private static final IntRangeValue jumpTicksRange$delegate;
    @NotNull
    private static final BoolValue allowClutching$delegate;
    @NotNull
    private static final IntValue horizontalClutchBlocks$delegate;
    @NotNull
    private static final IntValue verticalClutchBlocks$delegate;
    @NotNull
    private static final BoolValue blockSafe$delegate;
    @NotNull
    private static final ListValue eagleValue;
    @NotNull
    private static final ListValue eagleMode$delegate;
    @NotNull
    private static final BoolValue adjustedSneakSpeed$delegate;
    @NotNull
    private static final FloatValue eagleSpeed$delegate;
    @NotNull
    private static final BoolValue eagleSprint$delegate;
    @NotNull
    private static final IntRangeValue blocksToEagle$delegate;
    @NotNull
    private static final FloatValue edgeDistance$delegate;
    @NotNull
    private static final BoolValue useMaxSneakTime$delegate;
    @NotNull
    private static final IntRangeValue maxSneakTicks$delegate;
    @NotNull
    private static final BoolValue blockSneakingAgainUntilOnGround$delegate;
    @NotNull
    private static final ListValue modeList;
    @NotNull
    private static final RotationSettingsWithRotationModes options;
    @NotNull
    private static final FloatValue aacYawOffset$delegate;
    @NotNull
    private static final BoolValue moveFixValue$delegate;
    @NotNull
    private static final ListValue searchMode$delegate;
    @NotNull
    private static final FloatValue minDist$delegate;
    @NotNull
    private static final ListValue zitterMode$delegate;
    @NotNull
    private static final FloatValue zitterSpeed$delegate;
    @NotNull
    private static final FloatValue zitterStrength$delegate;
    @NotNull
    private static final IntRangeValue zitterTicks$delegate;
    @NotNull
    private static final BoolValue useSneakMidAir$delegate;
    @NotNull
    private static final FloatValue timer$delegate;
    @NotNull
    private static final FloatValue speedModifier$delegate;
    @NotNull
    private static final BoolValue speedLimiter$delegate;
    @NotNull
    private static final FloatValue speedLimit$delegate;
    @NotNull
    private static final BoolValue slow$delegate;
    @NotNull
    private static final BoolValue slowGround$delegate;
    @NotNull
    private static final FloatValue slowSpeed$delegate;
    @NotNull
    private static final BoolValue autoJump$delegate;
    @NotNull
    private static final BoolValue matrixAutoJump$delegate;
    @NotNull
    private static final BoolValue jumpStrafe$delegate;
    @NotNull
    private static final FloatRangeValue jumpStraightStrafe$delegate;
    @NotNull
    private static final FloatRangeValue jumpDiagonalStrafe$delegate;
    @NotNull
    private static final BoolValue sameY$delegate;
    @NotNull
    private static final BoolValue jumpOnUserInput$delegate;
    @NotNull
    private static final BoolValue safeWalkValue;
    @NotNull
    private static final BoolValue airSafe$delegate;
    @NotNull
    private static final Value mark$delegate;
    @NotNull
    private static final Value trackCPS$delegate;
    @Nullable
    private static PlaceRotation placeRotation;
    private static int launchY;
    private static boolean zitterDirection;
    @NotNull
    private static final delayTimer.1 delayTimer;
    @NotNull
    private static final TickDelayTimer zitterTickTimer;
    private static int placedBlocksWithoutEagle;
    private static boolean eagleSneaking;
    private static boolean requestedStopSneak;
    @NotNull
    private static ExtraClickInfo extraClick;
    private static int blocksPlacedUntilJump;
    private static int blocksToJump;
    @Nullable
    private static Rotation godBridgeTargetRotation;
    private static float breezilyLastSideways;
    private static long breezilyLastAirTime;
    private static double breezilyEdgeDist;
    private static int ticksUntilJump;
    private static int blocksUntilAxisChange;
    private static int jumpTicks;
    private static int horizontalPlacements;
    private static int verticalPlacements;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onStrafe;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onSneakSlowDown;
    @NotNull
    private static final Unit onMovementInput;
    @NotNull
    private static final Unit onMove;
    @NotNull
    private static final Unit jumpHandler;
    @NotNull
    private static final Unit onRender3D;
    private static boolean isOnRightSide;

    private Scaffold() {
        super("Scaffold", Category.WORLD, 33, false, null, null, false, false, false, false, 1016, null);
    }

    private final String getTowerMode() {
        return (String)Tower.INSTANCE.getTowerModeValues().getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private static Object getTowerMode$delegate(Scaffold scaffold) {
        return Tower.INSTANCE.getTowerModeValues();
    }

    @NotNull
    public final String getScaffoldMode() {
        return (String)scaffoldMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final boolean getOmniDirectionalExpand() {
        return (Boolean)omniDirectionalExpand$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final int getExpandLength() {
        return ((Number)expandLength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final float getBreezilyEdgeDistanceMin() {
        return ((Number)breezilyEdgeDistanceMin$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final float getBreezilyEdgeDistanceMax() {
        return ((Number)breezilyEdgeDistanceMax$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final IntRange getDelay() {
        return (IntRange)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    private final boolean getExtraClicks() {
        return (Boolean)extraClicks$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getSimulateDoubleClicking() {
        return (Boolean)simulateDoubleClicking$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final IntRange getExtraClickCPS() {
        return (IntRange)extraClickCPS$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9]);
    }

    private final String getPlacementAttempt() {
        return (String)placementAttempt$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    private final String getAutoBlock() {
        return (String)autoBlock$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final boolean getSortByHighestAmount() {
        return (Boolean)sortByHighestAmount$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getEarlySwitch() {
        return (Boolean)earlySwitch$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final int getAmountBeforeSwitch() {
        return ((Number)amountBeforeSwitch$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).intValue();
    }

    private final boolean getAutoF5() {
        return (Boolean)autoF5$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15]);
    }

    public final boolean getSprint() {
        return (Boolean)sprint$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final boolean getSwing() {
        return (Boolean)swing$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[17]);
    }

    private final boolean getDown() {
        return (Boolean)down$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final IntRange getTicksUntilRotation() {
        return (IntRange)ticksUntilRotation$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[19]);
    }

    private final boolean getWaitForRots() {
        return (Boolean)waitForRots$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getUseOptimizedPitch() {
        return (Boolean)useOptimizedPitch$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    private final float getCustomGodPitch() {
        return ((Number)customGodPitch$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[22])).floatValue();
    }

    public final boolean getJumpAutomatically() {
        return (Boolean)jumpAutomatically$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    private final IntRange getBlocksToJumpRange() {
        return (IntRange)blocksToJumpRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[24]);
    }

    private final boolean getStartHorizontally() {
        return (Boolean)startHorizontally$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[25]);
    }

    private final IntRange getHorizontalPlacementsRange() {
        return (IntRange)horizontalPlacementsRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[26]);
    }

    private final IntRange getVerticalPlacementsRange() {
        return (IntRange)verticalPlacementsRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[27]);
    }

    private final IntRange getJumpTicksRange() {
        return (IntRange)jumpTicksRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28]);
    }

    private final boolean getAllowClutching() {
        return (Boolean)allowClutching$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[29]);
    }

    private final int getHorizontalClutchBlocks() {
        return ((Number)horizontalClutchBlocks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[30])).intValue();
    }

    private final int getVerticalClutchBlocks() {
        return ((Number)verticalClutchBlocks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[31])).intValue();
    }

    private final boolean getBlockSafe() {
        return (Boolean)blockSafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[32]);
    }

    @NotNull
    public final String getEagle() {
        return (String)eagleValue.getValue(this, (KProperty<?>)$$delegatedProperties[33]);
    }

    private static Object getEagle$delegate(Scaffold scaffold) {
        return eagleValue;
    }

    private final String getEagleMode() {
        return (String)eagleMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[34]);
    }

    private final boolean getAdjustedSneakSpeed() {
        return (Boolean)adjustedSneakSpeed$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[35]);
    }

    private final float getEagleSpeed() {
        return ((Number)eagleSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[36])).floatValue();
    }

    public final boolean getEagleSprint() {
        return (Boolean)eagleSprint$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[37]);
    }

    private final IntRange getBlocksToEagle() {
        return (IntRange)blocksToEagle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[38]);
    }

    private final float getEdgeDistance() {
        return ((Number)edgeDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[39])).floatValue();
    }

    private final boolean getUseMaxSneakTime() {
        return (Boolean)useMaxSneakTime$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[40]);
    }

    private final IntRange getMaxSneakTicks() {
        return (IntRange)maxSneakTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[41]);
    }

    private final boolean getBlockSneakingAgainUntilOnGround() {
        return (Boolean)blockSneakingAgainUntilOnGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[42]);
    }

    private final float getAacYawOffset() {
        return ((Number)aacYawOffset$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[43])).floatValue();
    }

    private final boolean getMoveFixValue() {
        return (Boolean)moveFixValue$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[44]);
    }

    @NotNull
    public final String getSearchMode() {
        return (String)searchMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[45]);
    }

    private final float getMinDist() {
        return ((Number)minDist$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[46])).floatValue();
    }

    private final String getZitterMode() {
        return (String)zitterMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[47]);
    }

    private final float getZitterSpeed() {
        return ((Number)zitterSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[48])).floatValue();
    }

    private final float getZitterStrength() {
        return ((Number)zitterStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[49])).floatValue();
    }

    private final IntRange getZitterTicks() {
        return (IntRange)zitterTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[50]);
    }

    private final boolean getUseSneakMidAir() {
        return (Boolean)useSneakMidAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[51]);
    }

    public final float getTimer() {
        return ((Number)timer$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[52])).floatValue();
    }

    private final float getSpeedModifier() {
        return ((Number)speedModifier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[53])).floatValue();
    }

    private final boolean getSpeedLimiter() {
        return (Boolean)speedLimiter$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[54]);
    }

    private final float getSpeedLimit() {
        return ((Number)speedLimit$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[55])).floatValue();
    }

    private final boolean getSlow() {
        return (Boolean)slow$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[56]);
    }

    private final boolean getSlowGround() {
        return (Boolean)slowGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[57]);
    }

    private final float getSlowSpeed() {
        return ((Number)slowSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[58])).floatValue();
    }

    private final boolean getAutoJump() {
        return (Boolean)autoJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[59]);
    }

    private final boolean getMatrixAutoJump() {
        return (Boolean)matrixAutoJump$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[60]);
    }

    private final boolean getJumpStrafe() {
        return (Boolean)jumpStrafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[61]);
    }

    private final ClosedFloatingPointRange<Float> getJumpStraightStrafe() {
        return (ClosedFloatingPointRange)jumpStraightStrafe$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[62]);
    }

    private final ClosedFloatingPointRange<Float> getJumpDiagonalStrafe() {
        return (ClosedFloatingPointRange)jumpDiagonalStrafe$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[63]);
    }

    private final boolean getSameY() {
        return (Boolean)sameY$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[64]);
    }

    private final boolean getJumpOnUserInput() {
        return (Boolean)jumpOnUserInput$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[65]);
    }

    private final boolean getAirSafe() {
        return (Boolean)airSafe$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[66]);
    }

    private final boolean getMark() {
        return (Boolean)mark$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[67]);
    }

    private final boolean getTrackCPS() {
        return (Boolean)trackCPS$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[68]);
    }

    @Nullable
    public final PlaceRotation getPlaceRotation() {
        return placeRotation;
    }

    public final void setPlaceRotation(@Nullable PlaceRotation placeRotation) {
        Scaffold.placeRotation = placeRotation;
    }

    public final boolean getShouldJumpOnInput() {
        return !this.getJumpOnUserInput() || !this.getMc().gameSettings.keyBindJump.isKeyDown() && this.getMc().thePlayer.posY >= (double)launchY && !this.getMc().thePlayer.onGround;
    }

    private final boolean getShouldKeepLaunchPosition() {
        return this.getSameY() && this.getShouldJumpOnInput() && !Intrinsics.areEqual(this.getScaffoldMode(), "GodBridge");
    }

    public final boolean getEagleSneaking() {
        return eagleSneaking;
    }

    public final void setEagleSneaking(boolean bl) {
        eagleSneaking = bl;
    }

    private final boolean isEagleEnabled() {
        return !Intrinsics.areEqual(this.getEagle(), "Off") && !this.getShouldGoDown() && !Intrinsics.areEqual(this.getScaffoldMode(), "GodBridge");
    }

    public final boolean getShouldGoDown() {
        String[] stringArray;
        return this.getDown() && !this.getSameY() && GameSettings.isKeyDown(this.getMc().gameSettings.keyBindSneak) && !ArraysKt.contains(stringArray = new String[]{"GodBridge", "Telly"}, this.getScaffoldMode()) && InventoryUtils.INSTANCE.blocksAmount() > 1;
    }

    private final Rotation getCurrRotation() {
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation == null) {
            rotation = PlayerExtensionKt.getRotation(this.getMc().thePlayer);
        }
        return rotation;
    }

    private final boolean isManualJumpOptionActive() {
        return Intrinsics.areEqual(this.getScaffoldMode(), "GodBridge") && !this.getJumpAutomatically();
    }

    private final boolean isGodBridgeEnabled() {
        return Intrinsics.areEqual(this.getScaffoldMode(), "GodBridge") || Intrinsics.areEqual(this.getScaffoldMode(), "Normal") && Intrinsics.areEqual(options.getRotationMode(), "GodBridge");
    }

    private final boolean isBreezilyEnabled() {
        return Intrinsics.areEqual(this.getScaffoldMode(), "Breezily");
    }

    private final boolean isLookingDiagonally() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        float directionDegree = MathExtensionsKt.toDegreesF(MovementUtils.INSTANCE.getDirection());
        float yaw = (float)Math.rint(Math.abs(MathHelper.wrapAngleTo180_float(directionDegree)) / 45.0f) * 45.0f;
        boolean isYawDiagonal = !(yaw % (float)90 == 0.0f);
        boolean isMovingDiagonal = !(player.movementInput.moveForward == 0.0f) && player.movementInput.moveStrafe == 0.0f;
        boolean isStrafing = this.getMc().gameSettings.keyBindRight.isKeyDown() || this.getMc().gameSettings.keyBindLeft.isKeyDown();
        return isYawDiagonal && (isMovingDiagonal || isStrafing);
    }

    private final boolean getShouldPlaceHorizontally() {
        return Intrinsics.areEqual(this.getScaffoldMode(), "Telly") && PlayerExtensionKt.isMoving(this.getMc().thePlayer) && (this.getStartHorizontally() && blocksUntilAxisChange <= horizontalPlacements || !this.getStartHorizontally() && blocksUntilAxisChange > verticalPlacements);
    }

    @Override
    public void onEnable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        launchY = MathKt.roundToInt(player.posY);
        blocksUntilAxisChange = 0;
        blocksPlacedUntilJump = 0;
        blocksToJump = RangesKt.random(this.getBlocksToJumpRange(), (Random)Random.Default);
        godBridgeTargetRotation = null;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnStrafe() {
        return onStrafe;
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnSneakSlowDown() {
        return onSneakSlowDown;
    }

    @NotNull
    public final Unit getOnMovementInput() {
        return onMovementInput;
    }

    public final void update() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        ItemStack itemStack = player.getHeldItem();
        boolean holdingItem = (itemStack != null ? itemStack.getItem() : null) instanceof ItemBlock;
        if (!holdingItem && (Intrinsics.areEqual(this.getAutoBlock(), "Off") || InventoryUtils.INSTANCE.findBlockInHotbar() == null)) {
            return;
        }
        this.findBlock(Intrinsics.areEqual(this.getScaffoldMode(), "Expand") && this.getExpandLength() > 1, Intrinsics.areEqual(this.getSearchMode(), "Area"));
    }

    private final void setRotation(Rotation rotation, int ticks) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (Intrinsics.areEqual(this.getScaffoldMode(), "Telly") && PlayerExtensionKt.isMoving(player) && PlayerExtensionKt.getAirTicks(player) < RangesKt.random(this.getTicksUntilRotation(), (Random)Random.Default) && ticksUntilJump >= jumpTicks) {
            return;
        }
        RotationUtils.INSTANCE.setTargetRotation(rotation, options, ticks);
    }

    /*
     * WARNING - void declaration
     */
    private final void findBlock(boolean expand, boolean area) {
        void $this$forEach$iv;
        Iterable $this$sortedBy$iv;
        BlockPos blockPosition;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!this.getShouldKeepLaunchPosition()) {
            launchY = MathKt.roundToInt(player.posY);
        }
        BlockPos blockPos = this.getShouldGoDown() ? (player.posY == (double)MathKt.roundToInt(player.posY) + 0.5 ? new BlockPos(player.posX, player.posY - 1.0, player.posZ) : new BlockPos(player.posX, player.posY - 1.0, player.posZ).down()) : (this.getShouldKeepLaunchPosition() && (double)launchY <= player.posY ? new BlockPos(player.posX, (double)launchY - 1.0, player.posZ) : (blockPosition = player.posY == (double)MathKt.roundToInt(player.posY) + 0.5 ? new BlockPos(player) : new BlockPos(player).down()));
        if (!expand) {
            Intrinsics.checkNotNull(blockPosition);
            if (!BlockExtensionKt.isReplaceable(blockPosition) || this.search(blockPosition, !this.getShouldGoDown(), area, this.getShouldPlaceHorizontally())) {
                return;
            }
        }
        if (expand) {
            double yaw = MathExtensionsKt.toRadiansD(player.rotationYaw);
            int x = this.getOmniDirectionalExpand() ? -MathKt.roundToInt(Math.sin(yaw)) : player.getHorizontalFacing().getDirectionVec().getX();
            int z = this.getOmniDirectionalExpand() ? MathKt.roundToInt(Math.cos(yaw)) : player.getHorizontalFacing().getDirectionVec().getZ();
            int n = this.getExpandLength();
            int n2 = 0;
            while (n2 < n) {
                int it = n2++;
                boolean bl = false;
                BlockPos blockPos2 = blockPosition.add(x * it, 0, z * it);
                Intrinsics.checkNotNullExpressionValue(blockPos2, "add(...)");
                if (!Scaffold.search$default(INSTANCE, blockPos2, false, area, false, 8, null)) continue;
                return;
            }
            return;
        }
        Pair<Integer, Integer> pair = Intrinsics.areEqual(this.getScaffoldMode(), "Telly") ? TuplesKt.to(5, 3) : (this.getAllowClutching() ? TuplesKt.to(this.getHorizontalClutchBlocks(), this.getVerticalClutchBlocks()) : TuplesKt.to(1, 1));
        int horizontal = ((Number)pair.component1()).intValue();
        int vertical = ((Number)pair.component2()).intValue();
        Iterable<BlockPos> iterable = BlockPos.getAllInBox(blockPosition.add(-horizontal, 0, -horizontal), blockPosition.add(horizontal, -vertical, horizontal));
        Intrinsics.checkNotNullExpressionValue(iterable, "getAllInBox(...)");
        Iterable<BlockPos> z = iterable;
        boolean $i$f$sortedBy = false;
        $this$sortedBy$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

            public final int compare(T a2, T b2) {
                BlockPos it = (BlockPos)a2;
                boolean bl = false;
                Intrinsics.checkNotNull(it);
                Comparable comparable = Double.valueOf(BlockUtils.INSTANCE.getCenterDistance(it));
                it = (BlockPos)b2;
                Comparable comparable2 = comparable;
                bl = false;
                Intrinsics.checkNotNull(it);
                return ComparisonsKt.compareValues(comparable2, BlockUtils.INSTANCE.getCenterDistance(it));
            }
        });
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            BlockPos it = (BlockPos)element$iv;
            boolean bl = false;
            Intrinsics.checkNotNull(it);
            if (!BlockExtensionKt.canBeClicked(it) && !INSTANCE.search(it, !INSTANCE.getShouldGoDown(), area, INSTANCE.getShouldPlaceHorizontally())) continue;
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void place(PlaceInfo placeInfo) {
        ItemStack stack;
        block19: {
            boolean bl;
            int n;
            WorldClient world;
            EntityPlayerSP player;
            block18: {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return;
                }
                player = entityPlayerSP;
                WorldClient worldClient = this.getMc().theWorld;
                if (worldClient == null) {
                    return;
                }
                world = worldClient;
                if (!delayTimer.hasTimePassed()) return;
                if (this.getShouldKeepLaunchPosition() && launchY - 1 != (int)placeInfo.getVec3().yCoord && !Intrinsics.areEqual(this.getScaffoldMode(), "Expand")) {
                    return;
                }
                int currentSlot = SilentHotbar.INSTANCE.getCurrentSlot();
                stack = ItemUtilsKt.hotBarSlot(player, currentSlot).getStack();
                if (stack == null || !(stack.getItem() instanceof ItemBlock)) break block18;
                Item item = stack.getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                if (!(((ItemBlock)item).getBlock() instanceof BlockBush) && stack.stackSize > 0 && !this.getSortByHighestAmount() && !this.getEarlySwitch()) break block19;
            }
            if (this.getSortByHighestAmount()) {
                Integer n2 = InventoryUtils.INSTANCE.findLargestBlockStackInHotbar();
                if (n2 == null) return;
                n = n2;
            } else if (this.getEarlySwitch()) {
                Integer n3 = InventoryUtils.INSTANCE.findBlockStackInHotbarGreaterThan(this.getAmountBeforeSwitch());
                if (n3 != null) {
                    n = n3;
                } else {
                    Integer n4 = InventoryUtils.INSTANCE.findBlockInHotbar();
                    if (n4 == null) return;
                    n = n4;
                }
            } else {
                Integer n5 = InventoryUtils.INSTANCE.findBlockInHotbar();
                if (n5 == null) return;
                n = n5;
            }
            int blockSlot = n;
            stack = ItemUtilsKt.hotBarSlot(player, blockSlot).getStack();
            Item item = stack.getItem();
            ItemBlock itemBlock = item instanceof ItemBlock ? (ItemBlock)item : null;
            if (itemBlock != null) {
                if (!itemBlock.canPlaceBlockOnSide(world, placeInfo.getBlockPos(), placeInfo.getEnumFacing(), player, stack)) {
                    return;
                }
                bl = false;
            } else {
                bl = false;
            }
            if (bl) {
                return;
            }
            if (!Intrinsics.areEqual(this.getAutoBlock(), "Off")) {
                SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, blockSlot, null, false, Intrinsics.areEqual(this.getAutoBlock(), "Pick"), true, 12, null);
            }
        }
        ItemStack itemStack = stack;
        Intrinsics.checkNotNull(itemStack);
        Scaffold.tryToPlaceBlock$default(this, itemStack, placeInfo.getBlockPos(), placeInfo.getEnumFacing(), placeInfo.getVec3(), false, null, 48, null);
        if (Intrinsics.areEqual(this.getAutoBlock(), "Switch")) {
            SilentHotbar.INSTANCE.resetSlot(this, true);
        }
        itemStack = stack;
        Intrinsics.checkNotNull(itemStack);
        this.findBlockToSwitchNextTick(itemStack);
        if (!this.getTrackCPS()) return;
        CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.RIGHT);
    }

    private final void doPlaceAttempt(MovingObjectPosition raytrace, boolean lastClick, Function0<Unit> onSuccess) {
        ItemStack stack;
        WorldClient world;
        EntityPlayerSP player;
        block11: {
            block10: {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return;
                }
                player = entityPlayerSP;
                WorldClient worldClient = this.getMc().theWorld;
                if (worldClient == null) {
                    return;
                }
                world = worldClient;
                ItemStack itemStack = ItemUtilsKt.hotBarSlot(player, SilentHotbar.INSTANCE.getCurrentSlot()).getStack();
                if (itemStack == null) {
                    return;
                }
                stack = itemStack;
                if (!(stack.getItem() instanceof ItemBlock)) break block10;
                Set<Block> set = InventoryUtils.INSTANCE.getBLOCK_BLACKLIST();
                Item item = stack.getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
                if (!set.contains(((ItemBlock)item).getBlock())) break block11;
            }
            return;
        }
        if (raytrace == null) {
            return;
        }
        Item item = stack.getItem();
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemBlock");
        ItemBlock block = (ItemBlock)item;
        boolean canPlaceOnUpperFace = block.canPlaceBlockOnSide(world, raytrace.getBlockPos(), EnumFacing.UP, player, stack);
        boolean shouldPlace = Intrinsics.areEqual(this.getPlacementAttempt(), "Fail") ? !block.canPlaceBlockOnSide(world, raytrace.getBlockPos(), raytrace.sideHit, player, stack) : (this.getShouldKeepLaunchPosition() ? raytrace.getBlockPos().getY() == launchY - 1 && !canPlaceOnUpperFace : (this.getShouldPlaceHorizontally() ? !canPlaceOnUpperFace : raytrace.getBlockPos().getY() <= (int)player.posY - 1 && (raytrace.getBlockPos().getY() != (int)player.posY - 1 || !canPlaceOnUpperFace || raytrace.sideHit != EnumFacing.UP)));
        MovingObjectPosition.MovingObjectType movingObjectType = raytrace.typeOfHit;
        Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
        if (!MovingObjectExtensionKt.isBlock(movingObjectType) || !shouldPlace) {
            return;
        }
        BlockPos blockPos = raytrace.getBlockPos();
        Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
        EnumFacing enumFacing = raytrace.sideHit;
        Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
        Vec3 vec3 = raytrace.hitVec;
        Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
        this.tryToPlaceBlock(stack, blockPos, enumFacing, vec3, true, () -> Scaffold.doPlaceAttempt$lambda$69(onSuccess));
        if (lastClick) {
            this.findBlockToSwitchNextTick(stack);
        }
        if (this.getTrackCPS()) {
            CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.RIGHT);
        }
    }

    static /* synthetic */ void doPlaceAttempt$default(Scaffold scaffold, MovingObjectPosition movingObjectPosition, boolean bl, Function0 function0, int n, Object object) {
        if ((n & 4) != 0) {
            function0 = Scaffold::doPlaceAttempt$lambda$68;
        }
        scaffold.doPlaceAttempt(movingObjectPosition, bl, function0);
    }

    @Override
    public void onDisable() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!GameSettings.isKeyDown(this.getMc().gameSettings.keyBindSneak)) {
            this.getMc().gameSettings.keyBindSneak.pressed = false;
            if (eagleSneaking && player.isSneaking()) {
                player.setSneaking(false);
            }
        }
        if (!GameSettings.isKeyDown(this.getMc().gameSettings.keyBindRight)) {
            this.getMc().gameSettings.keyBindRight.pressed = false;
        }
        if (!GameSettings.isKeyDown(this.getMc().gameSettings.keyBindLeft)) {
            this.getMc().gameSettings.keyBindLeft.pressed = false;
        }
        if (this.getAutoF5()) {
            this.getMc().gameSettings.thirdPersonView = 0;
        }
        placeRotation = null;
        this.getMc().timer.timerSpeed = 1.0f;
        SilentHotbar.resetSlot$default(SilentHotbar.INSTANCE, this, false, 2, null);
        options.setInstant(false);
    }

    @NotNull
    public final Unit getOnMove() {
        return onMove;
    }

    @NotNull
    public final Unit getJumpHandler() {
        return jumpHandler;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    public final boolean search(@NotNull BlockPos blockPosition, boolean raycast, boolean area, boolean horizontalOnly) {
        Intrinsics.checkNotNullParameter(blockPosition, "blockPosition");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        options.setInstant(false);
        if (!BlockExtensionKt.isReplaceable(blockPosition)) {
            if (this.getAutoF5()) {
                this.getMc().gameSettings.thirdPersonView = 0;
            }
            return false;
        }
        if (this.getAutoF5() && this.getMc().gameSettings.thirdPersonView != 1) {
            this.getMc().gameSettings.thirdPersonView = 1;
        }
        float maxReach = this.getMc().playerController.getBlockReachDistance();
        Vec3 eyes = PlayerExtensionKt.getEyes(player);
        PlaceRotation placeRotation = null;
        PlaceRotation currPlaceRotation = null;
        for (EnumFacing side : EntriesMappings.entries$0) {
            if (horizontalOnly && side.getAxis() == EnumFacing.Axis.Y) continue;
            BlockPos neighbor = blockPosition.offset(side);
            Intrinsics.checkNotNull(neighbor);
            if (!BlockExtensionKt.canBeClicked(neighbor)) continue;
            if (!area || this.isGodBridgeEnabled()) {
                if (this.findTargetPlace(blockPosition, neighbor, new Vec3(0.5, 0.5, 0.5), side, eyes, maxReach, raycast) == null) continue;
                placeRotation = Scaffold.compareDifferences$default(this, currPlaceRotation, placeRotation, null, 4, null);
                continue;
            }
            RangeIterator rangeIterator = MathExtensionsKt.iterator(RangesKt.rangeTo(0.1, 0.9));
            while (rangeIterator.hasNext()) {
                double x = rangeIterator.next();
                RangeIterator rangeIterator2 = MathExtensionsKt.iterator(RangesKt.rangeTo(0.1, 0.9));
                while (rangeIterator2.hasNext()) {
                    double y = rangeIterator2.next();
                    RangeIterator rangeIterator3 = MathExtensionsKt.iterator(RangesKt.rangeTo(0.1, 0.9));
                    while (rangeIterator3.hasNext()) {
                        double z = rangeIterator3.next();
                        if (this.findTargetPlace(blockPosition, neighbor, new Vec3(x, y, z), side, eyes, maxReach, raycast) == null) continue;
                        placeRotation = Scaffold.compareDifferences$default(this, currPlaceRotation, placeRotation, null, 4, null);
                    }
                }
            }
        }
        if (placeRotation == null) {
            return false;
        }
        if (options.getRotationsActive() && !this.isGodBridgeEnabled()) {
            Rotation visualRotation = this.getScaffoldRotation(placeRotation.getRotation());
            float rotationDifference = RotationUtils.INSTANCE.rotationDifference(visualRotation, this.getCurrRotation());
            float rotationDifference2 = RotationUtils.INSTANCE.rotationDifference(visualRotation.div(90.0f), this.getCurrRotation().div(90.0f));
            MovementInput movementInput = player.movementInput;
            Intrinsics.checkNotNullExpressionValue(movementInput, "movementInput");
            SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(movementInput);
            simPlayer.tick();
            options.setInstant(this.getBlockSafe() && (double)simPlayer.getFallDistance() > (double)player.fallDistance + 0.05 && rotationDifference > rotationDifference2 / (float)2);
            this.setRotation(visualRotation, Intrinsics.areEqual(this.getScaffoldMode(), "Telly") ? 1 : options.getResetTicks());
        }
        Scaffold.placeRotation = placeRotation;
        return true;
    }

    public static /* synthetic */ boolean search$default(Scaffold scaffold, BlockPos blockPos, boolean bl, boolean bl2, boolean bl3, int n, Object object) {
        if ((n & 8) != 0) {
            bl3 = false;
        }
        return scaffold.search(blockPos, bl, bl2, bl3);
    }

    private final Vec3 modifyVec(Vec3 original, EnumFacing direction, Vec3 pos, boolean shouldModify) {
        if (!shouldModify) {
            return original;
        }
        double x = original.xCoord;
        double y = original.yCoord;
        double z = original.zCoord;
        EnumFacing side = direction.getOpposite();
        EnumFacing.Axis axis = side.getAxis();
        if (axis == null) {
            return original;
        }
        return switch (WhenMappings.$EnumSwitchMapping$0[axis.ordinal()]) {
            case 1 -> new Vec3(x, pos.yCoord + (double)RangesKt.coerceAtLeast(side.getDirectionVec().getY(), 0), z);
            case 2 -> new Vec3(pos.xCoord + (double)RangesKt.coerceAtLeast(side.getDirectionVec().getX(), 0), y, z);
            case 3 -> new Vec3(x, y, pos.zCoord + (double)RangesKt.coerceAtLeast(side.getDirectionVec().getZ(), 0));
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    private final PlaceRotation findTargetPlace(BlockPos pos, BlockPos offsetPos, Vec3 vec3, EnumFacing side, Vec3 eyes, float maxReach, boolean raycast) {
        int multiplier;
        double dist;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        Vec3 vec = MathExtensionsKt.plus(new Vec3(pos), vec3).addVector((double)side.getDirectionVec().getX() * vec3.xCoord, (double)side.getDirectionVec().getY() * vec3.yCoord, (double)side.getDirectionVec().getZ() * vec3.zCoord);
        double distance = eyes.distanceTo(vec);
        if (raycast && (distance > (double)maxReach || world.rayTraceBlocks(eyes, vec, false, true, false) != null)) {
            return null;
        }
        Intrinsics.checkNotNull(vec);
        Vec3 diff = MathExtensionsKt.minus(vec, eyes);
        if (side.getAxis() != EnumFacing.Axis.Y && (dist = Math.abs(side.getAxis() == EnumFacing.Axis.Z ? diff.zCoord : diff.xCoord)) < (double)this.getMinDist() && !Intrinsics.areEqual(this.getScaffoldMode(), "Telly")) {
            return null;
        }
        Rotation rotation = RotationUtils.toRotation$default(RotationUtils.INSTANCE, vec, false, null, 4, null);
        float roundYaw90 = (float)Math.rint(rotation.getYaw() / 90.0f) * 90.0f;
        float roundYaw45 = (float)Math.rint(rotation.getYaw() / 45.0f) * 45.0f;
        float movingYaw = MathExtensionsKt.toDegreesF(MovementUtils.INSTANCE.getDirection()) + 180.0f;
        String string = options.getRotationMode();
        rotation = Rotation.fixedSensitivity$default(Intrinsics.areEqual(string, "Stabilized") ? new Rotation(roundYaw45, rotation.getPitch()) : (Intrinsics.areEqual(string, "ReverseYaw") ? new Rotation(!this.isLookingDiagonally() ? roundYaw90 : roundYaw45, rotation.getPitch()) : rotation), 0.0f, 1, null);
        MovingObjectPosition movingObjectPosition = this.performBlockRaytrace(this.getCurrRotation(), maxReach);
        if (movingObjectPosition != null) {
            MovingObjectPosition raytrace = movingObjectPosition;
            boolean bl = false;
            if (Intrinsics.areEqual(raytrace.getBlockPos(), offsetPos) && (!raycast || raytrace.sideHit == side.getOpposite())) {
                BlockPos blockPos = raytrace.getBlockPos();
                Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
                EnumFacing enumFacing = side.getOpposite();
                Intrinsics.checkNotNullExpressionValue(enumFacing, "getOpposite(...)");
                Vec3 vec32 = raytrace.hitVec;
                Intrinsics.checkNotNullExpressionValue(vec32, "hitVec");
                return new PlaceRotation(new PlaceInfo(blockPos, enumFacing, INSTANCE.modifyVec(vec32, side, new Vec3(offsetPos), !raycast)), INSTANCE.getCurrRotation());
            }
        }
        MovingObjectPosition movingObjectPosition2 = this.performBlockRaytrace(rotation, maxReach);
        if (movingObjectPosition2 == null) {
            return null;
        }
        MovingObjectPosition raytrace = movingObjectPosition2;
        int n = multiplier = options.getLegitimize() ? 3 : 1;
        if (Intrinsics.areEqual(raytrace.getBlockPos(), offsetPos) && (!raycast || raytrace.sideHit == side.getOpposite()) && RotationUtils.INSTANCE.canUpdateRotation(this.getCurrRotation(), rotation, multiplier)) {
            BlockPos blockPos = raytrace.getBlockPos();
            Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
            EnumFacing enumFacing = side.getOpposite();
            Intrinsics.checkNotNullExpressionValue(enumFacing, "getOpposite(...)");
            Vec3 vec33 = raytrace.hitVec;
            Intrinsics.checkNotNullExpressionValue(vec33, "hitVec");
            return new PlaceRotation(new PlaceInfo(blockPos, enumFacing, this.modifyVec(vec33, side, new Vec3(offsetPos), !raycast)), rotation);
        }
        return null;
    }

    private final Rotation getScaffoldRotation(Rotation baseRotation) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return baseRotation;
        }
        EntityPlayerSP player = entityPlayerSP;
        float movingYaw = MathExtensionsKt.toDegreesF(MovementUtils.INSTANCE.getDirection()) + 180.0f;
        return Rotation.fixedSensitivity$default(switch (options.getRotationMode()) {
            case "Backwards" -> {
                float calcYaw = (float)Math.rint((movingYaw - 180.0f) / 45.0f) * 45.0f;
                float calcPitch = (int)calcYaw % 90 == 0 ? 82.0f : 78.0f;
                yield new Rotation(calcYaw, calcPitch);
            }
            case "AAC" -> new Rotation(player.rotationYaw + (player.movementInput.moveForward < 0.0f ? 0.0f : 180.0f) + this.getAacYawOffset(), baseRotation.getPitch());
            case "Stabilized" -> {
                float roundYaw45 = (float)Math.rint(baseRotation.getYaw() / 45.0f) * 45.0f;
                yield new Rotation(roundYaw45, baseRotation.getPitch());
            }
            case "ReverseYaw" -> {
                float roundYaw90 = (float)Math.rint(baseRotation.getYaw() / 90.0f) * 90.0f;
                float roundYaw45 = (float)Math.rint(baseRotation.getYaw() / 45.0f) * 45.0f;
                yield new Rotation(!this.isLookingDiagonally() ? roundYaw90 : roundYaw45, baseRotation.getPitch());
            }
            default -> baseRotation;
        }, 0.0f, 1, null);
    }

    private final MovingObjectPosition performBlockRaytrace(Rotation rotation, float maxReach) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return null;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return null;
        }
        WorldClient world = worldClient;
        Vec3 eyes = PlayerExtensionKt.getEyes(player);
        Vec3 rotationVec = RotationUtils.INSTANCE.getVectorForRotation(rotation);
        Vec3 reach = MathExtensionsKt.plus(eyes, MathExtensionsKt.times(rotationVec, maxReach));
        return world.rayTraceBlocks(eyes, reach, false, false, true);
    }

    private final PlaceRotation compareDifferences(PlaceRotation placeRotation, PlaceRotation old, Rotation rotation) {
        if (old == null || RotationUtils.INSTANCE.rotationDifference(placeRotation.getRotation(), rotation) < RotationUtils.INSTANCE.rotationDifference(old.getRotation(), rotation)) {
            return placeRotation;
        }
        return old;
    }

    static /* synthetic */ PlaceRotation compareDifferences$default(Scaffold scaffold, PlaceRotation placeRotation, PlaceRotation placeRotation2, Rotation rotation, int n, Object object) {
        if ((n & 4) != 0) {
            rotation = scaffold.getCurrRotation();
        }
        return scaffold.compareDifferences(placeRotation, placeRotation2, rotation);
    }

    private final void findBlockToSwitchNextTick(ItemStack stack) {
        Integer n;
        int switchAmount;
        String[] stringArray = new String[]{"Off", "Switch"};
        if (ArraysKt.contains(stringArray, this.getAutoBlock())) {
            return;
        }
        int n2 = switchAmount = this.getEarlySwitch() ? this.getAmountBeforeSwitch() : 0;
        if (stack.stackSize > switchAmount) {
            return;
        }
        if (this.getEarlySwitch()) {
            int n3;
            Integer n4 = InventoryUtils.INSTANCE.findBlockStackInHotbarGreaterThan(this.getAmountBeforeSwitch());
            if (n4 != null) {
                n3 = n4;
            } else {
                Integer n5 = InventoryUtils.INSTANCE.findBlockInHotbar();
                if (n5 != null) {
                    n3 = n5;
                } else {
                    return;
                }
            }
            n = n3;
        } else {
            n = InventoryUtils.INSTANCE.findBlockInHotbar();
        }
        if (n == null) {
            return;
        }
        int switchSlot = n;
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, switchSlot, null, false, Intrinsics.areEqual(this.getAutoBlock(), "Pick"), true, 12, null);
    }

    private final void updatePlacedBlocksForTelly() {
        if (blocksUntilAxisChange > horizontalPlacements + verticalPlacements) {
            blocksUntilAxisChange = 0;
            horizontalPlacements = RangesKt.random(this.getHorizontalPlacementsRange(), (Random)Random.Default);
            verticalPlacements = RangesKt.random(this.getVerticalPlacementsRange(), (Random)Random.Default);
            return;
        }
        int n = blocksUntilAxisChange;
        blocksUntilAxisChange = n + 1;
    }

    private final boolean tryToPlaceBlock(ItemStack stack, BlockPos clickPos, EnumFacing side, Vec3 hitVec, boolean attempt, Function0<Unit> onSuccess) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        int prevSize = stack.stackSize;
        boolean clickedSuccessfully = PlayerExtensionKt.onPlayerRightClick(thePlayer, clickPos, side, hitVec, stack);
        if (clickedSuccessfully) {
            int n;
            if (!attempt) {
                delayTimer.reset();
                if (thePlayer.onGround) {
                    thePlayer.motionX *= (double)this.getSpeedModifier();
                    thePlayer.motionZ *= (double)this.getSpeedModifier();
                }
            }
            if (this.getSwing()) {
                thePlayer.swingItem();
            } else {
                PacketUtils.sendPacket$default(new C0APacketAnimation(), false, 2, null);
            }
            if (this.isManualJumpOptionActive()) {
                n = blocksPlacedUntilJump;
                blocksPlacedUntilJump = n + 1;
            }
            this.updatePlacedBlocksForTelly();
            if (stack.stackSize <= 0) {
                thePlayer.inventory.mainInventory[SilentHotbar.INSTANCE.getCurrentSlot()] = null;
            } else if (stack.stackSize != prevSize || this.getMc().playerController.isInCreativeMode()) {
                this.getMc().entityRenderer.itemRenderer.resetEquippedProgress();
            }
            placeRotation = null;
            n = placedBlocksWithoutEagle;
            placedBlocksWithoutEagle = n + 1;
            onSuccess.invoke();
        } else if (PlayerExtensionKt.sendUseItem(thePlayer, stack)) {
            this.getMc().entityRenderer.itemRenderer.resetEquippedProgress2();
        }
        return clickedSuccessfully;
    }

    static /* synthetic */ boolean tryToPlaceBlock$default(Scaffold scaffold, ItemStack itemStack, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3, boolean bl, Function0 function0, int n, Object object) {
        if ((n & 0x10) != 0) {
            bl = false;
        }
        if ((n & 0x20) != 0) {
            function0 = Scaffold::tryToPlaceBlock$lambda$77;
        }
        return scaffold.tryToPlaceBlock(itemStack, blockPos, enumFacing, vec3, bl, function0);
    }

    public final void handleMovementOptions(@NotNull MovementInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!this.getState()) {
            return;
        }
        if (this.isBreezilyEnabled()) {
            this.applyBreezilyInput(input);
        }
        if (!this.getSlow() && this.getSpeedLimiter() && MovementUtils.INSTANCE.getSpeed() > this.getSpeedLimit()) {
            input.moveStrafe = 0.0f;
            input.moveForward = 0.0f;
            return;
        }
        String string = this.getZitterMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "off": {
                return;
            }
            case "smooth": {
                boolean notOnGround;
                boolean bl = notOnGround = !player.onGround || !player.isCollidedVertically;
                if (player.onGround) {
                    boolean bl2 = input.sneak = eagleSneaking || GameSettings.isKeyDown(this.getMc().gameSettings.keyBindSneak);
                }
                if (input.jump || this.getMc().gameSettings.keyBindJump.isKeyDown() || notOnGround) {
                    float f;
                    zitterTickTimer.reset();
                    if (this.getUseSneakMidAir()) {
                        input.sneak = true;
                    }
                    input.moveStrafe = !notOnGround && !input.jump ? (zitterDirection ? 1.0f : -1.0f) : 0.0f;
                    boolean bl3 = zitterDirection = !zitterDirection;
                    if (this.getMc().gameSettings.keyBindLeft.isKeyDown()) {
                        f = input.moveStrafe;
                        input.moveStrafe = f + 1.0f;
                    }
                    if (this.getMc().gameSettings.keyBindRight.isKeyDown()) {
                        f = input.moveStrafe;
                        input.moveStrafe = f + -1.0f;
                    }
                    return;
                }
                if (zitterTickTimer.hasTimePassed()) {
                    zitterDirection = !zitterDirection;
                    zitterTickTimer.reset();
                } else {
                    zitterTickTimer.update();
                }
                if (zitterDirection) {
                    input.moveStrafe = -1.0f;
                    break;
                }
                input.moveStrafe = 1.0f;
                break;
            }
            case "teleport": {
                double yaw = MathExtensionsKt.toRadians((double)player.rotationYaw + (zitterDirection ? 90.0 : -90.0));
                MovementUtils.strafe$default(MovementUtils.INSTANCE, this.getZitterSpeed(), false, null, 0.0, 14, null);
                if (!safeWalkValue.isActive() || !player.onGround) {
                    player.motionX -= Math.sin(yaw) * (double)this.getZitterStrength();
                    player.motionZ += Math.cos(yaw) * (double)this.getZitterStrength();
                }
                zitterDirection = !zitterDirection;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void generateGodBridgeRotations(int ticks) {
        block15: {
            block12: {
                block14: {
                    block13: {
                        block11: {
                            block10: {
                                v0 = this.getMc().thePlayer;
                                if (v0 == null) {
                                    return;
                                }
                                player = v0;
                                direction = Scaffold.options.getApplyServerSide() != false ? MathExtensionsKt.toDegreesF(MovementUtils.INSTANCE.getDirection()) + 180.0f : MathHelper.wrapAngleTo180_float(player.rotationYaw);
                                movingYaw = (float)Math.rint(direction / (float)45) * (float)45;
                                var6_5 = new Float[]{Float.valueOf(-135.0f), Float.valueOf(-45.0f), Float.valueOf(45.0f), Float.valueOf(135.0f)};
                                steps45 = CollectionsKt.arrayListOf(var6_5);
                                if (!Scaffold.options.getApplyServerSide()) break block10;
                                v1 = movingYaw % (float)90 == 0.0f;
                                break block11;
                            }
                            if (!steps45.contains(Float.valueOf(movingYaw))) ** GOTO lbl-1000
                            v2 = player.movementInput;
                            Intrinsics.checkNotNullExpressionValue(v2, "movementInput");
                            if (InputExtensionsKt.isSideways(v2)) {
                                v1 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v1 = isMovingStraight = false;
                            }
                        }
                        if (!PlayerExtensionKt.isNearEdge(player, 2.5f)) {
                            return;
                        }
                        if (!PlayerExtensionKt.isMoving(player)) {
                            var7_8 = Scaffold.placeRotation;
                            if (var7_8 != null) {
                                $this$generateGodBridgeRotations_u24lambda_u2478 = var7_8;
                                $i$a$-run-Scaffold$generateGodBridgeRotations$1 = false;
                                axisMovement = (float)Math.floor($this$generateGodBridgeRotations_u24lambda_u2478.getRotation().getYaw() / (float)90) * (float)90;
                                yaw = axisMovement + 45.0f;
                                pitch = 75.0f;
                                Scaffold.INSTANCE.setRotation(new Rotation(yaw, pitch), ticks);
                                return;
                            }
                            if (!Scaffold.options.getKeepRotation()) {
                                return;
                            }
                        }
                        if (!isMovingStraight) break block12;
                        if (!player.onGround) break block13;
                        if (!(Math.floor(player.posX + (double)((float)Math.cos(MathExtensionsKt.toRadians(movingYaw))) * 0.5) == Math.floor(player.posX))) ** GOTO lbl-1000
                        if (!(Math.floor(player.posZ + (double)((float)Math.sin(MathExtensionsKt.toRadians(movingYaw))) * 0.5) == Math.floor(player.posZ))) lbl-1000:
                        // 2 sources

                        {
                            v3 = true;
                        } else {
                            v3 = false;
                        }
                        Scaffold.isOnRightSide = v3;
                        v4 = player.getPositionVector();
                        Intrinsics.checkNotNullExpressionValue(v4, "getPositionVector(...)");
                        v5 = EnumFacing.fromAngle(movingYaw);
                        Intrinsics.checkNotNullExpressionValue(v5, "fromAngle(...)");
                        posInDirection = new BlockPos(MathExtensionsKt.offset(v4, v5, 0.6));
                        v6 = player.getPosition().down();
                        Intrinsics.checkNotNullExpressionValue(v6, "down(...)");
                        isLeaningOffBlock = Intrinsics.areEqual(BlockExtensionKt.getBlock(v6), Blocks.air);
                        v7 = posInDirection.down();
                        Intrinsics.checkNotNullExpressionValue(v7, "down(...)");
                        nextBlockIsAir = Intrinsics.areEqual(BlockExtensionKt.getBlock(v7), Blocks.air);
                        if (isLeaningOffBlock && nextBlockIsAir) {
                            Scaffold.isOnRightSide = Scaffold.isOnRightSide == false;
                        }
                        break block14;
                    }
                    Scaffold.isOnRightSide = false;
                }
                side = Scaffold.options.getApplyServerSide() ? (Scaffold.isOnRightSide ? 45.0f : -45.0f) : 0.0f;
                v8 = new Rotation(movingYaw + side, this.getUseOptimizedPitch() != false ? 73.5f : this.getCustomGodPitch());
                break block15;
            }
            Scaffold.isOnRightSide = false;
            v8 = new Rotation(movingYaw, 75.6f);
        }
        Scaffold.godBridgeTargetRotation = rotation = Rotation.fixedSensitivity$default(v8, 0.0f, 1, null);
        this.setRotation(rotation, ticks);
    }

    @Override
    @NotNull
    public String getTag() {
        return !Intrinsics.areEqual(this.getTowerMode(), "None") ? this.getScaffoldMode() + " | " + this.getTowerMode() : this.getScaffoldMode();
    }

    private final void applyBreezilyInput(MovementInput input) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return;
        }
        WorldClient world = worldClient;
        if (input.moveForward <= 0.0f || player.isSneaking()) {
            return;
        }
        BlockPos belowPos = new BlockPos(player).down();
        if (world.isAirBlock(belowPos)) {
            breezilyLastAirTime = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - breezilyLastAirTime > 500L) {
            return;
        }
        double modX = player.posX - Math.floor(player.posX);
        double modZ = player.posZ - Math.floor(player.posZ);
        double hi = 1.0 - breezilyEdgeDist;
        double lo = breezilyEdgeDist;
        float wantSideways = 0.0f;
        EnumFacing enumFacing = EnumFacing.fromAngle(player.rotationYaw);
        switch (enumFacing == null ? -1 : WhenMappings.$EnumSwitchMapping$1[enumFacing.ordinal()]) {
            case 1: {
                if (modX > hi) {
                    wantSideways = 1.0f;
                }
                if (!(modX < lo)) break;
                wantSideways = -1.0f;
                break;
            }
            case 2: {
                if (modX > hi) {
                    wantSideways = -1.0f;
                }
                if (!(modX < lo)) break;
                wantSideways = 1.0f;
                break;
            }
            case 3: {
                if (modZ > hi) {
                    wantSideways = -1.0f;
                }
                if (!(modZ < lo)) break;
                wantSideways = 1.0f;
                break;
            }
            case 4: {
                if (modZ > hi) {
                    wantSideways = 1.0f;
                }
                if (!(modZ < lo)) break;
                wantSideways = -1.0f;
            }
        }
        if (!(wantSideways == 0.0f) && !(wantSideways == breezilyLastSideways)) {
            breezilyLastSideways = wantSideways;
            breezilyEdgeDist = (double)this.getBreezilyEdgeDistanceMin() + Math.random() * (double)(this.getBreezilyEdgeDistanceMax() - this.getBreezilyEdgeDistanceMin());
        }
        input.moveStrafe = -breezilyLastSideways;
    }

    private final Rotation getBreezilyRotation(Rotation placeRot) {
        float direction;
        float movingYaw;
        float forwardMul;
        boolean noInput;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return placeRot;
        }
        EntityPlayerSP player = entityPlayerSP;
        boolean rawForward = this.getMc().gameSettings.keyBindForward.isKeyDown();
        boolean rawBackward = this.getMc().gameSettings.keyBindBack.isKeyDown();
        boolean rawLeft = this.getMc().gameSettings.keyBindLeft.isKeyDown();
        boolean rawRight = this.getMc().gameSettings.keyBindRight.isKeyDown();
        boolean bl = noInput = !rawForward && !rawBackward && !rawLeft && !rawRight;
        if (noInput) {
            float axisYaw = (float)Math.floor(placeRot.getYaw() / 90.0f) * 90.0f;
            return new Rotation(axisYaw + 45.0f, 75.0f);
        }
        float facingYaw = player.rotationYaw;
        if (rawBackward && !rawForward) {
            facingYaw += 180.0f;
            v2 = -0.5f;
        } else {
            v2 = forwardMul = rawForward && !rawBackward ? 0.5f : 1.0f;
        }
        if (rawLeft && !rawRight) {
            facingYaw -= 90.0f * forwardMul;
        }
        if (rawRight && !rawLeft) {
            facingYaw += 90.0f * forwardMul;
        }
        boolean isStraight = (movingYaw = (float)Math.rint((direction = facingYaw + 180.0f) / 45.0f) * 45.0f) % 90.0f == 0.0f;
        return isStraight ? new Rotation(movingYaw, 80.0f) : new Rotation(movingYaw, 75.6f);
    }

    private static final boolean omniDirectionalExpand_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Expand");
    }

    private static final boolean expandLength_delegate$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Expand");
    }

    private static final boolean breezilyEdgeDistanceMin_delegate$lambda$2() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Breezily");
    }

    private static final boolean breezilyEdgeDistanceMax_delegate$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Breezily");
    }

    private static final boolean placeDelayValue$lambda$4() {
        return !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean delay_delegate$lambda$5() {
        return placeDelayValue.isActive();
    }

    private static final boolean simulateDoubleClicking_delegate$lambda$6() {
        return INSTANCE.getExtraClicks();
    }

    private static final boolean extraClickCPS_delegate$lambda$7() {
        return INSTANCE.getExtraClicks();
    }

    private static final boolean placementAttempt_delegate$lambda$8() {
        return INSTANCE.getExtraClicks();
    }

    private static final boolean sortByHighestAmount_delegate$lambda$9() {
        return !Intrinsics.areEqual(INSTANCE.getAutoBlock(), "Off");
    }

    private static final boolean earlySwitch_delegate$lambda$10() {
        return !Intrinsics.areEqual(INSTANCE.getAutoBlock(), "Off") && !INSTANCE.getSortByHighestAmount();
    }

    private static final boolean amountBeforeSwitch_delegate$lambda$11() {
        return INSTANCE.getEarlySwitch() && !INSTANCE.getSortByHighestAmount();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean down_delegate$lambda$12() {
        if (INSTANCE.getSameY()) return false;
        String[] stringArray = new String[]{"GodBridge", "Telly"};
        if (ArraysKt.contains(stringArray, INSTANCE.getScaffoldMode())) return false;
        return true;
    }

    private static final boolean ticksUntilRotation_delegate$lambda$13() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly");
    }

    private static final boolean waitForRots_delegate$lambda$14() {
        return INSTANCE.isGodBridgeEnabled();
    }

    private static final boolean useOptimizedPitch_delegate$lambda$15() {
        return INSTANCE.isGodBridgeEnabled();
    }

    private static final boolean customGodPitch_delegate$lambda$16() {
        return INSTANCE.isGodBridgeEnabled() && !INSTANCE.getUseOptimizedPitch();
    }

    private static final boolean jumpAutomatically_delegate$lambda$17() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean blocksToJumpRange_delegate$lambda$18() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge") && !INSTANCE.getJumpAutomatically();
    }

    private static final boolean startHorizontally_delegate$lambda$19() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly");
    }

    private static final boolean horizontalPlacementsRange_delegate$lambda$20() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly");
    }

    private static final boolean verticalPlacementsRange_delegate$lambda$21() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly");
    }

    private static final boolean jumpTicksRange_delegate$lambda$22() {
        return Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly");
    }

    private static final boolean allowClutching_delegate$lambda$23() {
        String[] stringArray = new String[]{"Telly", "Expand"};
        return !ArraysKt.contains(stringArray, INSTANCE.getScaffoldMode());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean horizontalClutchBlocks_delegate$lambda$24() {
        if (!INSTANCE.getAllowClutching()) return false;
        String[] stringArray = new String[]{"Telly", "Expand"};
        if (ArraysKt.contains(stringArray, INSTANCE.getScaffoldMode())) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean verticalClutchBlocks_delegate$lambda$25() {
        if (!INSTANCE.getAllowClutching()) return false;
        String[] stringArray = new String[]{"Telly", "Expand"};
        if (ArraysKt.contains(stringArray, INSTANCE.getScaffoldMode())) return false;
        return true;
    }

    private static final boolean blockSafe_delegate$lambda$26() {
        return !INSTANCE.isGodBridgeEnabled();
    }

    private static final boolean eagleValue$lambda$27() {
        return !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean eagleMode_delegate$lambda$28() {
        return !Intrinsics.areEqual(INSTANCE.getEagle(), "Off") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean adjustedSneakSpeed_delegate$lambda$29() {
        return Intrinsics.areEqual(INSTANCE.getEagle(), "Silent") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean eagleSpeed_delegate$lambda$30() {
        return !Intrinsics.areEqual(INSTANCE.getEagle(), "Off") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean eagleSprint_delegate$lambda$31() {
        return Intrinsics.areEqual(INSTANCE.getEagle(), "Normal") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean blocksToEagle_delegate$lambda$32() {
        return !Intrinsics.areEqual(INSTANCE.getEagle(), "Off") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean edgeDistance_delegate$lambda$33() {
        return !Intrinsics.areEqual(INSTANCE.getEagle(), "Off") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean useMaxSneakTime_delegate$lambda$34() {
        return !Intrinsics.areEqual(INSTANCE.getEagle(), "Off") && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean maxSneakTicks_delegate$lambda$35() {
        return INSTANCE.getUseMaxSneakTime();
    }

    private static final boolean blockSneakingAgainUntilOnGround_delegate$lambda$36() {
        return INSTANCE.getUseMaxSneakTime() && !Intrinsics.areEqual(INSTANCE.getEagleMode(), "OnGround");
    }

    private static final boolean options$lambda$38$lambda$37(boolean it) {
        return it && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly");
    }

    private static final boolean aacYawOffset_delegate$lambda$39() {
        return Intrinsics.areEqual(options.getRotationMode(), "AAC");
    }

    private static final boolean searchMode_delegate$lambda$40() {
        return !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean minDist_delegate$lambda$41() {
        String[] stringArray = new String[]{"GodBridge", "Telly"};
        return !ArraysKt.contains(stringArray, INSTANCE.getScaffoldMode());
    }

    private static final boolean zitterSpeed_delegate$lambda$42() {
        return Intrinsics.areEqual(INSTANCE.getZitterMode(), "Teleport");
    }

    private static final boolean zitterStrength_delegate$lambda$43() {
        return Intrinsics.areEqual(INSTANCE.getZitterMode(), "Teleport");
    }

    private static final boolean zitterTicks_delegate$lambda$44() {
        return Intrinsics.areEqual(INSTANCE.getZitterMode(), "Smooth");
    }

    private static final boolean useSneakMidAir_delegate$lambda$45() {
        return Intrinsics.areEqual(INSTANCE.getZitterMode(), "Smooth");
    }

    private static final boolean speedLimiter_delegate$lambda$46() {
        return !INSTANCE.getSlow();
    }

    private static final boolean speedLimit_delegate$lambda$47() {
        return !INSTANCE.getSlow() && INSTANCE.getSpeedLimiter();
    }

    private static final boolean slowGround_delegate$lambda$48() {
        return INSTANCE.getSlow();
    }

    private static final boolean slowSpeed_delegate$lambda$49() {
        return INSTANCE.getSlow();
    }

    private static final boolean jumpStraightStrafe_delegate$lambda$50() {
        return INSTANCE.getJumpStrafe();
    }

    private static final boolean jumpDiagonalStrafe_delegate$lambda$51() {
        return INSTANCE.getJumpStrafe();
    }

    private static final boolean sameY_delegate$lambda$52() {
        return !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean jumpOnUserInput_delegate$lambda$53() {
        return INSTANCE.getSameY() && !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean safeWalkValue$lambda$54() {
        return !Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "GodBridge");
    }

    private static final boolean airSafe_delegate$lambda$55() {
        return safeWalkValue.isActive();
    }

    private static final Unit onStrafe$lambda$56(StrafeEvent it) {
        EntityPlayerSP entityPlayerSP;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP2 = entityPlayerSP = Scaffold.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP2 == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP2;
        if (Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly") && player.onGround && PlayerExtensionKt.isMoving(player) && Intrinsics.areEqual(INSTANCE.getCurrRotation(), PlayerExtensionKt.getRotation(player)) && ticksUntilJump >= jumpTicks) {
            PlayerExtensionKt.tryJump(player);
            ticksUntilJump = 0;
            jumpTicks = RangesKt.random(INSTANCE.getJumpTicksRange(), (Random)Random.Default);
        }
        if (INSTANCE.getMatrixAutoJump() && player.onGround && PlayerExtensionKt.isMoving(player)) {
            if (player.isInWater() || player.isInLava() || player.isOnLadder() || player.isInWeb) {
                return Unit.INSTANCE;
            }
            if (Speed.INSTANCE.getMatrixLowHop()) {
                try {
                    player.jumpMovementFactor = 0.026f;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            PlayerExtensionKt.tryJump(player);
            double lowHopAdjust = Speed.INSTANCE.getMatrixLowHop() ? 0.00348 : 0.0;
            try {
                player.motionY = 0.42 - lowHopAdjust;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            try {
                float groundSpeed = !INSTANCE.handleEvents() ? MovementUtils.INSTANCE.getSpeed() + Speed.INSTANCE.getExtraGroundBoost() : MovementUtils.INSTANCE.getSpeed();
                Unit unit = MovementUtils.strafe$default(MovementUtils.INSTANCE, groundSpeed, false, null, 0.0, 14, null);
            }
            catch (Throwable throwable) {
                Unit unit = Unit.INSTANCE;
            }
            try {
                player.speedInAir = (double)player.fallDistance <= 0.4 && player.moveStrafing == 0.0f ? 0.02035f : 0.02f;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            return Unit.INSTANCE;
        }
        if (INSTANCE.getAutoJump() && player.onGround && PlayerExtensionKt.isMoving(player)) {
            PlayerExtensionKt.tryJump(player);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRotationUpdate$lambda$57(RotationUpdateEvent it) {
        int ticks;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Scaffold.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (player.ticksExisted == 1) {
            launchY = MathKt.roundToInt(player.posY);
        }
        Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
        INSTANCE.update();
        int n = options.getKeepRotation() ? (Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Telly") ? 1 : options.getResetTicks()) : (ticks = INSTANCE.isGodBridgeEnabled() ? options.getResetTicks() : RotationUtils.INSTANCE.getResetTicks());
        if (!Tower.INSTANCE.isTowering() && INSTANCE.isGodBridgeEnabled() && options.getRotationsActive()) {
            INSTANCE.generateGodBridgeRotations(ticks);
            return Unit.INSTANCE;
        }
        if (options.getRotationsActive() && rotation != null) {
            Object targetRot;
            Object object = placeRotation;
            if (object == null || (object = ((PlaceRotation)object).getRotation()) == null) {
                object = rotation;
            }
            Object base = object;
            Object object2 = targetRot = INSTANCE.isBreezilyEnabled() ? INSTANCE.getBreezilyRotation((Rotation)base) : base;
            if (RotationUtils.INSTANCE.getResetTicks() != 0 || options.getKeepRotation()) {
                INSTANCE.setRotation((Rotation)targetRot, ticks);
            }
        }
        StrafeFix.INSTANCE.applyForceStrafe(!Intrinsics.areEqual(options.getRotationMode(), "Off"), INSTANCE.getMoveFixValue());
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$61$lambda$59$lambda$58(Ref.BooleanRef $alreadyPlaced) {
        $alreadyPlaced.element = true;
        return Unit.INSTANCE;
    }

    private static final Unit onTick$lambda$61(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PlaceRotation placeRotation = Scaffold.placeRotation;
        PlaceInfo target = placeRotation != null ? placeRotation.getPlaceInfo() : null;
        boolean raycastProperly = (!Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Expand") || INSTANCE.getExpandLength() <= 1) && !INSTANCE.getShouldGoDown() && options.getRotationsActive();
        MovingObjectPosition raycast = INSTANCE.performBlockRaytrace(INSTANCE.getCurrRotation(), Scaffold.INSTANCE.getMc().playerController.getBlockReachDistance());
        Ref.BooleanRef alreadyPlaced = new Ref.BooleanRef();
        if (INSTANCE.getExtraClicks()) {
            int doubleClick = INSTANCE.getSimulateDoubleClicking() ? RandomUtils.INSTANCE.nextInt(-1, 1) : 0;
            int clicks = RangesKt.coerceAtLeast(extraClick.getClicks() + doubleClick, 0);
            if (clicks == 0) {
                extraClick = new ExtraClickInfo(TimeUtils.INSTANCE.randomClickDelay(INSTANCE.getExtraClickCPS().getFirst(), INSTANCE.getExtraClickCPS().getLast()), extraClick.getLastClick(), 0);
            } else {
                for (int j = 0; j < clicks; ++j) {
                    int it2 = j;
                    boolean bl = false;
                    ExtraClickInfo extraClickInfo = extraClick;
                    int n = extraClickInfo.getClicks();
                    extraClickInfo.setClicks(n + -1);
                    INSTANCE.doPlaceAttempt(raycast, it2 + 1 == clicks, () -> Scaffold.onTick$lambda$61$lambda$59$lambda$58(alreadyPlaced));
                }
            }
        }
        if (target == null) {
            return Unit.INSTANCE;
        }
        if (alreadyPlaced.element || SilentHotbar.INSTANCE.getModifiedThisTick()) {
            return Unit.INSTANCE;
        }
        MovingObjectPosition it3 = raycast;
        boolean bl = false;
        if (!options.getRotationsActive() || it3 != null && Intrinsics.areEqual(it3.getBlockPos(), target.getBlockPos()) && (!raycastProperly || it3.sideHit == target.getEnumFacing())) {
            PlaceInfo placeInfo;
            if (raycastProperly && it3 != null) {
                BlockPos blockPos = it3.getBlockPos();
                Intrinsics.checkNotNullExpressionValue(blockPos, "getBlockPos(...)");
                EnumFacing enumFacing = it3.sideHit;
                Intrinsics.checkNotNullExpressionValue(enumFacing, "sideHit");
                Vec3 vec3 = it3.hitVec;
                Intrinsics.checkNotNullExpressionValue(vec3, "hitVec");
                placeInfo = new PlaceInfo(blockPos, enumFacing, vec3);
            } else {
                placeInfo = target;
            }
            PlaceInfo result2 = placeInfo;
            INSTANCE.place(result2);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onSneakSlowDown$lambda$62(SneakSlowDownEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!INSTANCE.isEagleEnabled() || !Intrinsics.areEqual(INSTANCE.getEagle(), "Normal")) {
            return Unit.INSTANCE;
        }
        event2.setForward(event2.getForward() * (INSTANCE.getEagleSpeed() / 0.3f));
        event2.setStrafe(event2.getStrafe() * (INSTANCE.getEagleSpeed() / 0.3f));
        return Unit.INSTANCE;
    }

    private static final Unit onMovementInput$lambda$64(MovementInputEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Scaffold.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!INSTANCE.isGodBridgeEnabled() || !player.onGround) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getWaitForRots()) {
            Rotation rotation = godBridgeTargetRotation;
            if (rotation != null) {
                Rotation $this$onMovementInput_u24lambda_u2464_u24lambda_u2463 = rotation;
                boolean bl = false;
                event2.getOriginalInput().sneak = event2.getOriginalInput().sneak || RotationUtils.INSTANCE.rotationDifference($this$onMovementInput_u24lambda_u2464_u24lambda_u2463, INSTANCE.getCurrRotation()) > RotationUtils.getFixedAngleDelta$default(RotationUtils.INSTANCE, 0.0f, 1, null);
            }
        }
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(RotationUtils.INSTANCE.getModifiedInput());
        simPlayer.setRotationYaw(INSTANCE.getCurrRotation().getYaw());
        simPlayer.tick();
        if (!simPlayer.getOnGround() && !INSTANCE.isManualJumpOptionActive() || blocksPlacedUntilJump > blocksToJump) {
            event2.getOriginalInput().jump = true;
            blocksPlacedUntilJump = 0;
            blocksToJump = RangesKt.random(INSTANCE.getBlocksToJumpRange(), (Random)Random.Default);
        }
        return Unit.INSTANCE;
    }

    private static final Unit doPlaceAttempt$lambda$68() {
        return Unit.INSTANCE;
    }

    private static final Unit doPlaceAttempt$lambda$69(Function0 $onSuccess) {
        $onSuccess.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit onMove$lambda$70(MoveEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = Scaffold.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (!safeWalkValue.isActive() || INSTANCE.getShouldGoDown()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getAirSafe() || player.onGround) {
            event2.setSafeWalk(true);
        }
        return Unit.INSTANCE;
    }

    private static final Unit jumpHandler$lambda$71(JumpEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!INSTANCE.getJumpStrafe()) {
            return Unit.INSTANCE;
        }
        if (event2.getEventState() == EventState.POST) {
            MovementUtils.strafe$default(MovementUtils.INSTANCE, MathExtensionsKt.random(!INSTANCE.isLookingDiagonally() ? INSTANCE.getJumpStraightStrafe() : INSTANCE.getJumpDiagonalStrafe()), false, null, 0.0, 14, null);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender3D$lambda$75(Render3DEvent it) {
        boolean shouldBother;
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = Scaffold.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        boolean bl = shouldBother = !(INSTANCE.getShouldGoDown() || Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Expand") && INSTANCE.getExpandLength() > 1 || !INSTANCE.getExtraClicks() || !PlayerExtensionKt.isMoving(player) && !((double)MovementUtils.INSTANCE.getSpeed() > 0.03));
        if (shouldBother) {
            Rotation it2 = INSTANCE.getCurrRotation();
            boolean bl2 = false;
            MovingObjectPosition movingObjectPosition = INSTANCE.performBlockRaytrace(it2, Scaffold.INSTANCE.getMc().playerController.getBlockReachDistance());
            if (movingObjectPosition != null) {
                MovingObjectPosition raytrace = movingObjectPosition;
                boolean bl3 = false;
                boolean timePassed = System.currentTimeMillis() - extraClick.getLastClick() >= (long)extraClick.getDelay();
                MovingObjectPosition.MovingObjectType movingObjectType = raytrace.typeOfHit;
                Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
                if (MovingObjectExtensionKt.isBlock(movingObjectType) && timePassed) {
                    extraClick = new ExtraClickInfo(TimeUtils.INSTANCE.randomClickDelay(INSTANCE.getExtraClickCPS().getFirst(), INSTANCE.getExtraClickCPS().getLast()), System.currentTimeMillis(), extraClick.getClicks() + 1);
                }
            }
        }
        if (!INSTANCE.getMark()) {
            return Unit.INSTANCE;
        }
        int n = Intrinsics.areEqual(INSTANCE.getScaffoldMode(), "Expand") ? INSTANCE.getExpandLength() + 1 : 2;
        for (int j = 0; j < n; ++j) {
            int it3 = j;
            boolean bl4 = false;
            double yaw = MathExtensionsKt.toRadiansD(player.rotationYaw);
            int x = INSTANCE.getOmniDirectionalExpand() ? -MathKt.roundToInt(Math.sin(yaw)) : player.getHorizontalFacing().getDirectionVec().getX();
            int z = INSTANCE.getOmniDirectionalExpand() ? MathKt.roundToInt(Math.cos(yaw)) : player.getHorizontalFacing().getDirectionVec().getZ();
            BlockPos blockPos = new BlockPos(player.posX + (double)(x * it3), INSTANCE.getShouldKeepLaunchPosition() && (double)launchY <= player.posY ? (double)launchY - 1.0 : player.posY - (player.posY == player.posY + 0.5 ? 0.0 : 1.0) - (INSTANCE.getShouldGoDown() ? 1.0 : 0.0), player.posZ + (double)(z * it3));
            PlaceInfo placeInfo = PlaceInfo.Companion.get(blockPos);
            if (!BlockExtensionKt.isReplaceable(blockPos) || placeInfo == null) continue;
            RenderUtils.INSTANCE.drawBlockBox(blockPos, new Color(68, 117, 255, 100), false);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private static final Unit tryToPlaceBlock$lambda$77() {
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ BoolValue access$getPlaceDelayValue$p() {
        return placeDelayValue;
    }

    public static final /* synthetic */ int access$getTicksUntilJump$p() {
        return ticksUntilJump;
    }

    public static final /* synthetic */ void access$setTicksUntilJump$p(int n) {
        ticksUntilJump = n;
    }

    public static final /* synthetic */ boolean access$getSlow(Scaffold $this) {
        return $this.getSlow();
    }

    public static final /* synthetic */ boolean access$getSlowGround(Scaffold $this) {
        return $this.getSlowGround();
    }

    public static final /* synthetic */ float access$getSlowSpeed(Scaffold $this) {
        return $this.getSlowSpeed();
    }

    public static final /* synthetic */ boolean access$isEagleEnabled(Scaffold $this) {
        return $this.isEagleEnabled();
    }

    public static final /* synthetic */ void access$setRequestedStopSneak$p(boolean bl) {
        requestedStopSneak = bl;
    }

    public static final /* synthetic */ IntRange access$getMaxSneakTicks(Scaffold $this) {
        return $this.getMaxSneakTicks();
    }

    public static final /* synthetic */ int access$getPlacedBlocksWithoutEagle$p() {
        return placedBlocksWithoutEagle;
    }

    public static final /* synthetic */ IntRange access$getBlocksToEagle(Scaffold $this) {
        return $this.getBlocksToEagle();
    }

    public static final /* synthetic */ boolean access$getRequestedStopSneak$p() {
        return requestedStopSneak;
    }

    public static final /* synthetic */ String access$getEagleMode(Scaffold $this) {
        return $this.getEagleMode();
    }

    public static final /* synthetic */ float access$getEdgeDistance(Scaffold $this) {
        return $this.getEdgeDistance();
    }

    public static final /* synthetic */ boolean access$getAdjustedSneakSpeed(Scaffold $this) {
        return $this.getAdjustedSneakSpeed();
    }

    public static final /* synthetic */ float access$getEagleSpeed(Scaffold $this) {
        return $this.getEagleSpeed();
    }

    public static final /* synthetic */ boolean access$getUseMaxSneakTime(Scaffold $this) {
        return $this.getUseMaxSneakTime();
    }

    public static final /* synthetic */ boolean access$getBlockSneakingAgainUntilOnGround(Scaffold $this) {
        return $this.getBlockSneakingAgainUntilOnGround();
    }

    public static final /* synthetic */ void access$setPlacedBlocksWithoutEagle$p(int n) {
        placedBlocksWithoutEagle = n;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Scaffold.class, "towerMode", "getTowerMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "scaffoldMode", "getScaffoldMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "omniDirectionalExpand", "getOmniDirectionalExpand()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "expandLength", "getExpandLength()I", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "breezilyEdgeDistanceMin", "getBreezilyEdgeDistanceMin()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "breezilyEdgeDistanceMax", "getBreezilyEdgeDistanceMax()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "delay", "getDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "extraClicks", "getExtraClicks()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "simulateDoubleClicking", "getSimulateDoubleClicking()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "extraClickCPS", "getExtraClickCPS()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "placementAttempt", "getPlacementAttempt()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "autoBlock", "getAutoBlock()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "sortByHighestAmount", "getSortByHighestAmount()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "earlySwitch", "getEarlySwitch()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "amountBeforeSwitch", "getAmountBeforeSwitch()I", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "autoF5", "getAutoF5()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "sprint", "getSprint()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "down", "getDown()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "ticksUntilRotation", "getTicksUntilRotation()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "waitForRots", "getWaitForRots()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "useOptimizedPitch", "getUseOptimizedPitch()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "customGodPitch", "getCustomGodPitch()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "jumpAutomatically", "getJumpAutomatically()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "blocksToJumpRange", "getBlocksToJumpRange()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "startHorizontally", "getStartHorizontally()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "horizontalPlacementsRange", "getHorizontalPlacementsRange()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "verticalPlacementsRange", "getVerticalPlacementsRange()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "jumpTicksRange", "getJumpTicksRange()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "allowClutching", "getAllowClutching()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "horizontalClutchBlocks", "getHorizontalClutchBlocks()I", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "verticalClutchBlocks", "getVerticalClutchBlocks()I", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "blockSafe", "getBlockSafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "eagle", "getEagle()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "eagleMode", "getEagleMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "adjustedSneakSpeed", "getAdjustedSneakSpeed()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "eagleSpeed", "getEagleSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "eagleSprint", "getEagleSprint()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "blocksToEagle", "getBlocksToEagle()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "edgeDistance", "getEdgeDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "useMaxSneakTime", "getUseMaxSneakTime()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "maxSneakTicks", "getMaxSneakTicks()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "blockSneakingAgainUntilOnGround", "getBlockSneakingAgainUntilOnGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "aacYawOffset", "getAacYawOffset()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "moveFixValue", "getMoveFixValue()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "searchMode", "getSearchMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "minDist", "getMinDist()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "zitterMode", "getZitterMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "zitterSpeed", "getZitterSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "zitterStrength", "getZitterStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "zitterTicks", "getZitterTicks()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "useSneakMidAir", "getUseSneakMidAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "timer", "getTimer()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "speedModifier", "getSpeedModifier()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "speedLimiter", "getSpeedLimiter()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "speedLimit", "getSpeedLimit()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "slow", "getSlow()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "slowGround", "getSlowGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "slowSpeed", "getSlowSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "autoJump", "getAutoJump()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "matrixAutoJump", "getMatrixAutoJump()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "jumpStrafe", "getJumpStrafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "jumpStraightStrafe", "getJumpStraightStrafe()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "jumpDiagonalStrafe", "getJumpDiagonalStrafe()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "sameY", "getSameY()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "jumpOnUserInput", "getJumpOnUserInput()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "airSafe", "getAirSafe()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "mark", "getMark()Z", 0)), Reflection.property1(new PropertyReference1Impl(Scaffold.class, "trackCPS", "getTrackCPS()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Scaffold();
        Tower.INSTANCE.getTowerModeValues();
        INSTANCE.addValues((Collection)Tower.INSTANCE.getValues());
        object = new String[]{"Normal", "Rewinside", "Expand", "Telly", "GodBridge", "Breezily"};
        scaffoldMode$delegate = Configurable.choices$default(INSTANCE, "ScaffoldMode", (String[])object, "Normal", null, 8, null);
        omniDirectionalExpand$delegate = INSTANCE.boolean("OmniDirectionalExpand", false, Scaffold::omniDirectionalExpand_delegate$lambda$0);
        expandLength$delegate = Configurable.int$default(INSTANCE, "ExpandLength", 1, new IntRange(1, 6), null, Scaffold::expandLength_delegate$lambda$1, 8, null);
        breezilyEdgeDistanceMin$delegate = Configurable.float$default(INSTANCE, "BreezilyEdgeMin", 0.45f, RangesKt.rangeTo(0.25f, 0.5f), null, Scaffold::breezilyEdgeDistanceMin_delegate$lambda$2, 8, null);
        breezilyEdgeDistanceMax$delegate = Configurable.float$default(INSTANCE, "BreezilyEdgeMax", 0.5f, RangesKt.rangeTo(0.25f, 0.5f), null, Scaffold::breezilyEdgeDistanceMax_delegate$lambda$3, 8, null);
        placeDelayValue = INSTANCE.boolean("PlaceDelay", true, Scaffold::placeDelayValue$lambda$4);
        delay$delegate = Configurable.intRange$default(INSTANCE, "Delay", new IntRange(0, 0), new IntRange(0, 1000), null, Scaffold::delay_delegate$lambda$5, 8, null);
        extraClicks$delegate = Configurable.boolean$default(INSTANCE, "DoExtraClicks", false, null, 4, null);
        simulateDoubleClicking$delegate = INSTANCE.boolean("SimulateDoubleClicking", false, Scaffold::simulateDoubleClicking_delegate$lambda$6);
        extraClickCPS$delegate = Configurable.intRange$default(INSTANCE, "ExtraClickCPS", new IntRange(3, 7), new IntRange(0, 50), null, Scaffold::extraClickCPS_delegate$lambda$7, 8, null);
        object = new String[]{"Fail", "Independent"};
        placementAttempt$delegate = INSTANCE.choices("PlacementAttempt", (String[])object, "Fail", Scaffold::placementAttempt_delegate$lambda$8);
        object = new String[]{"Off", "Pick", "Spoof", "Switch"};
        autoBlock$delegate = Configurable.choices$default(INSTANCE, "AutoBlock", (String[])object, "Spoof", null, 8, null);
        sortByHighestAmount$delegate = INSTANCE.boolean("SortByHighestAmount", false, Scaffold::sortByHighestAmount_delegate$lambda$9);
        earlySwitch$delegate = INSTANCE.boolean("EarlySwitch", false, Scaffold::earlySwitch_delegate$lambda$10);
        amountBeforeSwitch$delegate = Configurable.int$default(INSTANCE, "SlotAmountBeforeSwitch", 3, new IntRange(1, 10), null, Scaffold::amountBeforeSwitch_delegate$lambda$11, 8, null);
        autoF5$delegate = Configurable.boolean$default(INSTANCE, "AutoF5", false, null, 4, null).subjective();
        sprint$delegate = Configurable.boolean$default(INSTANCE, "Sprint", false, null, 4, null);
        swing$delegate = Configurable.boolean$default(INSTANCE, "Swing", true, null, 4, null).subjective();
        down$delegate = INSTANCE.boolean("Down", true, Scaffold::down_delegate$lambda$12);
        ticksUntilRotation$delegate = Configurable.intRange$default(INSTANCE, "TicksUntilRotation", new IntRange(3, 3), new IntRange(1, 8), null, Scaffold::ticksUntilRotation_delegate$lambda$13, 8, null);
        waitForRots$delegate = INSTANCE.boolean("WaitForRotations", false, Scaffold::waitForRots_delegate$lambda$14);
        useOptimizedPitch$delegate = INSTANCE.boolean("UseOptimizedPitch", false, Scaffold::useOptimizedPitch_delegate$lambda$15);
        customGodPitch$delegate = Configurable.float$default(INSTANCE, "GodBridgePitch", 73.5f, RangesKt.rangeTo(0.0f, 90.0f), null, Scaffold::customGodPitch_delegate$lambda$16, 8, null);
        jumpAutomatically$delegate = INSTANCE.boolean("JumpAutomatically", true, Scaffold::jumpAutomatically_delegate$lambda$17);
        blocksToJumpRange$delegate = Configurable.intRange$default(INSTANCE, "BlocksToJumpRange", new IntRange(4, 4), new IntRange(1, 8), null, Scaffold::blocksToJumpRange_delegate$lambda$18, 8, null);
        startHorizontally$delegate = INSTANCE.boolean("StartHorizontally", true, Scaffold::startHorizontally_delegate$lambda$19);
        horizontalPlacementsRange$delegate = Configurable.intRange$default(INSTANCE, "HorizontalPlacementsRange", new IntRange(1, 1), new IntRange(1, 10), null, Scaffold::horizontalPlacementsRange_delegate$lambda$20, 8, null);
        verticalPlacementsRange$delegate = Configurable.intRange$default(INSTANCE, "VerticalPlacementsRange", new IntRange(1, 1), new IntRange(1, 10), null, Scaffold::verticalPlacementsRange_delegate$lambda$21, 8, null);
        jumpTicksRange$delegate = Configurable.intRange$default(INSTANCE, "JumpTicksRange", new IntRange(0, 0), new IntRange(0, 10), null, Scaffold::jumpTicksRange_delegate$lambda$22, 8, null);
        allowClutching$delegate = INSTANCE.boolean("AllowClutching", true, Scaffold::allowClutching_delegate$lambda$23);
        horizontalClutchBlocks$delegate = Configurable.int$default(INSTANCE, "HorizontalClutchBlocks", 3, new IntRange(1, 5), null, Scaffold::horizontalClutchBlocks_delegate$lambda$24, 8, null);
        verticalClutchBlocks$delegate = Configurable.int$default(INSTANCE, "VerticalClutchBlocks", 2, new IntRange(1, 3), null, Scaffold::verticalClutchBlocks_delegate$lambda$25, 8, null);
        blockSafe$delegate = INSTANCE.boolean("BlockSafe", false, Scaffold::blockSafe_delegate$lambda$26);
        object = new String[]{"Normal", "Silent", "Off"};
        eagleValue = INSTANCE.choices("Eagle", (String[])object, "Normal", Scaffold::eagleValue$lambda$27);
        object = new String[]{"Both", "OnGround", "InAir"};
        eagleMode$delegate = INSTANCE.choices("EagleMode", (String[])object, "Both", Scaffold::eagleMode_delegate$lambda$28);
        adjustedSneakSpeed$delegate = INSTANCE.boolean("AdjustedSneakSpeed", true, Scaffold::adjustedSneakSpeed_delegate$lambda$29);
        eagleSpeed$delegate = Configurable.float$default(INSTANCE, "EagleSpeed", 0.3f, RangesKt.rangeTo(0.3f, 1.0f), null, Scaffold::eagleSpeed_delegate$lambda$30, 8, null);
        eagleSprint$delegate = INSTANCE.boolean("EagleSprint", false, Scaffold::eagleSprint_delegate$lambda$31);
        blocksToEagle$delegate = Configurable.intRange$default(INSTANCE, "BlocksToEagle", new IntRange(0, 0), new IntRange(0, 10), null, Scaffold::blocksToEagle_delegate$lambda$32, 8, null);
        edgeDistance$delegate = Configurable.float$default(INSTANCE, "EagleEdgeDistance", 0.0f, RangesKt.rangeTo(0.0f, 0.5f), null, Scaffold::edgeDistance_delegate$lambda$33, 8, null);
        useMaxSneakTime$delegate = INSTANCE.boolean("UseMaxSneakTime", true, Scaffold::useMaxSneakTime_delegate$lambda$34);
        maxSneakTicks$delegate = Configurable.intRange$default(INSTANCE, "MaxSneakTicks", new IntRange(3, 3), new IntRange(0, 10), null, Scaffold::maxSneakTicks_delegate$lambda$35, 8, null);
        blockSneakingAgainUntilOnGround$delegate = INSTANCE.boolean("BlockSneakingAgainUntilOnGround", true, Scaffold::blockSneakingAgainUntilOnGround_delegate$lambda$36);
        object = new String[]{"Off", "Normal", "Stabilized", "ReverseYaw", "Backwards", "AAC", "GodBridge"};
        modeList = Configurable.choices$default(INSTANCE, "Rotations", (String[])object, "Normal", null, 8, null);
        object = new String[]{"Off", "Silent"};
        Object $this$options_u24lambda_u24392 = object = new RotationSettingsWithRotationModes(INSTANCE, modeList, (String[])object, null, 8, null);
        boolean $i$a$-apply-Scaffold$options$22 = false;
        ((RotationSettings)$this$options_u24lambda_u24392).getResetTicksValue().setSupport(Scaffold::options$lambda$38$lambda$37);
        options = object;
        aacYawOffset$delegate = Configurable.float$default(INSTANCE, "AACYawOffset", 0.0f, RangesKt.rangeTo(0.0f, 90.0f), null, Scaffold::aacYawOffset_delegate$lambda$39, 8, null);
        moveFixValue$delegate = Configurable.boolean$default(INSTANCE, "StrafeFix", false, null, 4, null);
        object = new String[]{"Area", "Center"};
        searchMode$delegate = INSTANCE.choices("SearchMode", (String[])object, "Area", Scaffold::searchMode_delegate$lambda$40);
        minDist$delegate = Configurable.float$default(INSTANCE, "MinDist", 0.0f, RangesKt.rangeTo(0.0f, 0.2f), null, Scaffold::minDist_delegate$lambda$41, 8, null);
        object = new String[]{"Off", "Teleport", "Smooth"};
        zitterMode$delegate = Configurable.choices$default(INSTANCE, "Zitter", (String[])object, "Off", null, 8, null);
        zitterSpeed$delegate = Configurable.float$default(INSTANCE, "ZitterSpeed", 0.13f, RangesKt.rangeTo(0.1f, 0.3f), null, Scaffold::zitterSpeed_delegate$lambda$42, 8, null);
        zitterStrength$delegate = Configurable.float$default(INSTANCE, "ZitterStrength", 0.05f, RangesKt.rangeTo(0.0f, 0.2f), null, Scaffold::zitterStrength_delegate$lambda$43, 8, null);
        zitterTicks$delegate = Configurable.intRange$default(INSTANCE, "ZitterTicks", new IntRange(2, 3), new IntRange(0, 6), null, Scaffold::zitterTicks_delegate$lambda$44, 8, null);
        useSneakMidAir$delegate = INSTANCE.boolean("UseSneakMidAir", false, Scaffold::useSneakMidAir_delegate$lambda$45);
        timer$delegate = Configurable.float$default(INSTANCE, "Timer", 1.0f, RangesKt.rangeTo(0.1f, 10.0f), null, null, 24, null);
        speedModifier$delegate = Configurable.float$default(INSTANCE, "SpeedModifier", 1.0f, RangesKt.rangeTo(0.0f, 2.0f), null, null, 24, null);
        speedLimiter$delegate = INSTANCE.boolean("SpeedLimiter", false, Scaffold::speedLimiter_delegate$lambda$46);
        speedLimit$delegate = Configurable.float$default(INSTANCE, "SpeedLimit", 0.11f, RangesKt.rangeTo(0.01f, 0.3f), null, Scaffold::speedLimit_delegate$lambda$47, 8, null);
        slow$delegate = Configurable.boolean$default(INSTANCE, "Slow", false, null, 4, null);
        slowGround$delegate = INSTANCE.boolean("SlowOnlyGround", false, Scaffold::slowGround_delegate$lambda$48);
        slowSpeed$delegate = Configurable.float$default(INSTANCE, "SlowSpeed", 0.6f, RangesKt.rangeTo(0.2f, 0.8f), null, Scaffold::slowSpeed_delegate$lambda$49, 8, null);
        autoJump$delegate = Configurable.boolean$default(INSTANCE, "Autojump", false, null, 4, null);
        matrixAutoJump$delegate = Configurable.boolean$default(INSTANCE, "MatrixAutoJump", false, null, 4, null);
        jumpStrafe$delegate = Configurable.boolean$default(INSTANCE, "JumpStrafe", false, null, 4, null);
        jumpStraightStrafe$delegate = Configurable.floatRange$default(INSTANCE, "JumpStraightStrafe", RangesKt.rangeTo(0.4f, 0.45f), RangesKt.rangeTo(0.1f, 1.0f), null, Scaffold::jumpStraightStrafe_delegate$lambda$50, 8, null);
        jumpDiagonalStrafe$delegate = Configurable.floatRange$default(INSTANCE, "JumpDiagonalStrafe", RangesKt.rangeTo(0.4f, 0.45f), RangesKt.rangeTo(0.1f, 1.0f), null, Scaffold::jumpDiagonalStrafe_delegate$lambda$51, 8, null);
        sameY$delegate = INSTANCE.boolean("SameY", false, Scaffold::sameY_delegate$lambda$52);
        jumpOnUserInput$delegate = INSTANCE.boolean("JumpOnUserInput", true, Scaffold::jumpOnUserInput_delegate$lambda$53);
        safeWalkValue = INSTANCE.boolean("SafeWalk", true, Scaffold::safeWalkValue$lambda$54);
        airSafe$delegate = INSTANCE.boolean("AirSafe", false, Scaffold::airSafe_delegate$lambda$55);
        mark$delegate = Configurable.boolean$default(INSTANCE, "Mark", false, null, 4, null).subjective();
        trackCPS$delegate = Configurable.boolean$default(INSTANCE, "TrackCPS", false, null, 4, null).subjective();
        launchY = -999;
        int n = INSTANCE.getDelay().getFirst();
        int $this$options_u24lambda_u24392 = INSTANCE.getDelay().getLast();
        MSTimer $i$a$-apply-Scaffold$options$22 = new MSTimer();
        delayTimer = new DelayTimer(n, $this$options_u24lambda_u24392, $i$a$-apply-Scaffold$options$22){

            public boolean hasTimePassed() {
                return !Scaffold.access$getPlaceDelayValue$p().isActive() || super.hasTimePassed();
            }
        };
        zitterTickTimer = new TickDelayTimer(INSTANCE.getZitterTicks().getFirst(), INSTANCE.getZitterTicks().getLast(), null, 4, null);
        extraClick = new ExtraClickInfo(TimeUtils.INSTANCE.randomClickDelay(INSTANCE.getExtraClickCPS().getFirst(), INSTANCE.getExtraClickCPS().getLast()), 0L, 0);
        blocksToJump = RangesKt.random(INSTANCE.getBlocksToJumpRange(), (Random)Random.Default);
        breezilyEdgeDist = 0.45;
        jumpTicks = RangesKt.random(INSTANCE.getJumpTicksRange(), (Random)Random.Default);
        horizontalPlacements = RangesKt.random(INSTANCE.getHorizontalPlacementsRange(), (Random)Random.Default);
        verticalPlacements = RangesKt.random(INSTANCE.getVerticalPlacementsRange(), (Random)Random.Default);
        ExtensionsKt.loopSequence$default(INSTANCE, null, false, (byte)0, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;
            private /* synthetic */ Object L$0;

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(var1_1);
                        $this$loopSequence = (CoroutineScope)this.L$0;
                        v0 = Scaffold.INSTANCE.getMc().thePlayer;
                        if (v0 == null) {
                            return Unit.INSTANCE;
                        }
                        player = v0;
                        if (Scaffold.INSTANCE.getMc().playerController.getCurrentGameType() == WorldSettings.GameType.SPECTATOR) {
                            return Unit.INSTANCE;
                        }
                        Scaffold.INSTANCE.getMc().timer.timerSpeed = Scaffold.INSTANCE.getTimer();
                        if (player.onGround) {
                            var4_4 = Scaffold.access$getTicksUntilJump$p();
                            Scaffold.access$setTicksUntilJump$p(var4_4 + 1);
                        }
                        if (Scaffold.INSTANCE.getShouldGoDown()) {
                            Scaffold.INSTANCE.getMc().gameSettings.keyBindSneak.pressed = false;
                        }
                        if (Scaffold.access$getSlow(Scaffold.INSTANCE) && (!Scaffold.access$getSlowGround(Scaffold.INSTANCE) || Scaffold.access$getSlowGround(Scaffold.INSTANCE) && player.onGround)) {
                            player.motionX *= (double)Scaffold.access$getSlowSpeed(Scaffold.INSTANCE);
                            player.motionZ *= (double)Scaffold.access$getSlowSpeed(Scaffold.INSTANCE);
                        }
                        if (!Scaffold.access$isEagleEnabled(Scaffold.INSTANCE)) ** GOTO lbl81
                        dif = new Ref.DoubleRef();
                        dif.element = 0.5;
                        blockPos = new BlockPos(player).down();
                        for (EnumFacing side : onUpdate.EntriesMappings.entries$0) {
                            if (side.getAxis() == EnumFacing.Axis.Y) continue;
                            neighbor = blockPos.offset(side);
                            Intrinsics.checkNotNull(neighbor);
                            if (!BlockExtensionKt.isReplaceable(neighbor)) continue;
                            v1 = side.getAxis() == EnumFacing.Axis.Z ? Math.abs((double)neighbor.getZ() + 0.5 - player.posZ) : Math.abs((double)neighbor.getX() + 0.5 - player.posX);
                            calcDif = v1 - 0.5;
                            if (!(calcDif < dif.element)) continue;
                            dif.element = calcDif;
                        }
                        blockSneaking = WaitTickUtils.INSTANCE.hasScheduled("block");
                        alreadySneaking = WaitTickUtils.INSTANCE.hasScheduled("sneak");
                        options = Scaffold.INSTANCE.getMc().gameSettings;
                        $i$a$-run-Scaffold$onUpdate$1$1 = false;
                        if (Scaffold.access$getPlacedBlocksWithoutEagle$p() < RangesKt.random(Scaffold.access$getBlocksToEagle(Scaffold.INSTANCE), (Random)Random.Default) && !alreadySneaking && !blockSneaking && !Scaffold.INSTANCE.getEagleSneaking() && !Scaffold.access$getRequestedStopSneak$p()) ** GOTO lbl81
                        var12_14 = Scaffold.access$getEagleMode(Scaffold.INSTANCE);
                        eagleCondition = Intrinsics.areEqual(var12_14, "OnGround") ? player.onGround : (Intrinsics.areEqual(var12_14, "InAir") ? !player.onGround : true);
                        pressedOnKeyboard = Keyboard.isKeyDown(options.keyBindSneak.getKeyCode());
                        if (!eagleCondition) ** GOTO lbl49
                        Intrinsics.checkNotNull(blockPos);
                        if (BlockExtensionKt.isReplaceable(blockPos) || dif.element < (double)Scaffold.access$getEdgeDistance(Scaffold.INSTANCE)) ** GOTO lbl-1000
lbl49:
                        // 2 sources

                        if (pressedOnKeyboard) lbl-1000:
                        // 2 sources

                        {
                            v2 = true;
                        } else {
                            v2 = false;
                        }
                        shouldEagle = v2;
                        v3 = shouldSchedule = Scaffold.access$getRequestedStopSneak$p() == false;
                        if (!Scaffold.access$getRequestedStopSneak$p()) ** GOTO lbl61
                        Scaffold.access$setRequestedStopSneak$p(false);
                        if (!player.onGround) {
                            shouldEagle = pressedOnKeyboard;
                        }
                        ** GOTO lbl62
lbl61:
                        // 1 sources

                        if (blockSneaking || alreadySneaking) ** GOTO lbl81
lbl62:
                        // 2 sources

                        if (Intrinsics.areEqual(Scaffold.INSTANCE.getEagle(), "Silent")) {
                            if (Scaffold.INSTANCE.getEagleSneaking() != shouldEagle) {
                                PacketUtils.sendPacket$default(new C0BPacketEntityAction(player, shouldEagle != false ? C0BPacketEntityAction.Action.START_SNEAKING : C0BPacketEntityAction.Action.STOP_SNEAKING), false, 2, null);
                                if (Scaffold.access$getAdjustedSneakSpeed(Scaffold.INSTANCE) && shouldEagle) {
                                    player.motionX *= (double)Scaffold.access$getEagleSpeed(Scaffold.INSTANCE);
                                    player.motionZ *= (double)Scaffold.access$getEagleSpeed(Scaffold.INSTANCE);
                                }
                            }
                            Scaffold.INSTANCE.setEagleSneaking(shouldEagle != false);
                        } else {
                            options.keyBindSneak.pressed = shouldEagle != false;
                            Scaffold.INSTANCE.setEagleSneaking(shouldEagle != false);
                        }
                        if (Scaffold.INSTANCE.getEagleSneaking() && shouldSchedule) {
                            if (Scaffold.access$getUseMaxSneakTime(Scaffold.INSTANCE)) {
                                WaitTickUtils.conditionalSchedule$default(WaitTickUtils.INSTANCE, "sneak", null, false, (Function1<Integer, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$4$lambda$1(int ), (Ljava/lang/Integer;)Ljava/lang/Boolean;)(), 6, null);
                            }
                            if (Scaffold.access$getBlockSneakingAgainUntilOnGround(Scaffold.INSTANCE) && !player.onGround) {
                                WaitTickUtils.conditionalSchedule$default(WaitTickUtils.INSTANCE, "block", null, false, (Function1<Integer, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$4$lambda$3(int ), (Ljava/lang/Integer;)Ljava/lang/Boolean;)(), 6, null);
                            }
                        }
                        Scaffold.access$setPlacedBlocksWithoutEagle$p(0);
lbl81:
                        // 4 sources

                        if (player.onGround && Intrinsics.areEqual(Scaffold.INSTANCE.getScaffoldMode(), "Rewinside")) {
                            MovementUtils.strafe$default(MovementUtils.INSTANCE, 0.2f, false, null, 0.0, 14, null);
                            player.motionY = 0.0;
                        }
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

            private static final Boolean invokeSuspend$lambda$4$lambda$1(int elapsed) {
                Boolean bl = elapsed >= RangesKt.random(Scaffold.access$getMaxSneakTicks(Scaffold.INSTANCE), (Random)Random.Default) + 1;
                boolean it = bl;
                boolean bl2 = false;
                Scaffold.access$setRequestedStopSneak$p(it);
                return bl;
            }

            private static final Boolean invokeSuspend$lambda$4$lambda$3(int it) {
                Boolean bl;
                EntityPlayerSP entityPlayerSP = Scaffold.INSTANCE.getMc().thePlayer;
                Boolean it2 = bl = entityPlayerSP != null ? Boolean.valueOf(entityPlayerSP.onGround) : null;
                boolean bl2 = false;
                if (!Intrinsics.areEqual(it2, false)) {
                    Scaffold.access$setRequestedStopSneak$p(true);
                }
                Boolean bl3 = bl;
                return bl3 != null ? bl3 : true;
            }
        }, 7, null);
        onUpdate = Unit.INSTANCE;
        Listenable listenable = INSTANCE;
        Function1<Event, Unit> action$iv = Scaffold::onStrafe$lambda$56;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(StrafeEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onStrafe = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::onRotationUpdate$lambda$57;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::onTick$lambda$61;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::onSneakSlowDown$lambda$62;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(SneakSlowDownEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onSneakSlowDown = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::onMovementInput$lambda$64;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MovementInputEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMovementInput = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::onMove$lambda$70;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MoveEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::jumpHandler$lambda$71;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(JumpEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        jumpHandler = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Scaffold::onRender3D$lambda$75;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<StrafeEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class EntriesMappings {
        public static final /* synthetic */ EnumEntries<EnumFacing> entries$0;

        static {
            entries$0 = EnumEntriesKt.enumEntries((Enum[])EnumFacing.values());
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2={"Lnet/ccbluex/avocado/features/module/modules/world/scaffolds/Scaffold$ExtraClickInfo;", "", "delay", "", "lastClick", "", "clicks", "<init>", "(IJI)V", "getDelay", "()I", "getLastClick", "()J", "getClicks", "setClicks", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    public static final class ExtraClickInfo {
        private final int delay;
        private final long lastClick;
        private int clicks;

        public ExtraClickInfo(int delay, long lastClick, int clicks) {
            this.delay = delay;
            this.lastClick = lastClick;
            this.clicks = clicks;
        }

        public final int getDelay() {
            return this.delay;
        }

        public final long getLastClick() {
            return this.lastClick;
        }

        public final int getClicks() {
            return this.clicks;
        }

        public final void setClicks(int n) {
            this.clicks = n;
        }

        public final int component1() {
            return this.delay;
        }

        public final long component2() {
            return this.lastClick;
        }

        public final int component3() {
            return this.clicks;
        }

        @NotNull
        public final ExtraClickInfo copy(int delay, long lastClick, int clicks) {
            return new ExtraClickInfo(delay, lastClick, clicks);
        }

        public static /* synthetic */ ExtraClickInfo copy$default(ExtraClickInfo extraClickInfo, int n, long l, int n2, int n3, Object object) {
            if ((n3 & 1) != 0) {
                n = extraClickInfo.delay;
            }
            if ((n3 & 2) != 0) {
                l = extraClickInfo.lastClick;
            }
            if ((n3 & 4) != 0) {
                n2 = extraClickInfo.clicks;
            }
            return extraClickInfo.copy(n, l, n2);
        }

        @NotNull
        public String toString() {
            return "ExtraClickInfo(delay=" + this.delay + ", lastClick=" + this.lastClick + ", clicks=" + this.clicks + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.delay);
            result2 = result2 * 31 + Long.hashCode(this.lastClick);
            result2 = result2 * 31 + Integer.hashCode(this.clicks);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtraClickInfo)) {
                return false;
            }
            ExtraClickInfo extraClickInfo = (ExtraClickInfo)other;
            if (this.delay != extraClickInfo.delay) {
                return false;
            }
            if (this.lastClick != extraClickInfo.lastClick) {
                return false;
            }
            return this.clicks == extraClickInfo.clicks;
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[EnumFacing.Axis.values().length];
            try {
                nArray[EnumFacing.Axis.Y.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.Axis.X.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.Axis.Z.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[EnumFacing.values().length];
            try {
                nArray[EnumFacing.SOUTH.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.NORTH.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.EAST.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[EnumFacing.WEST.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

