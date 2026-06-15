/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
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
import kotlin.text.StringsKt;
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
import net.ccbluex.avocado.event.GameTickEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.RotationUpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.features.module.modules.combat.ForwardTrack;
import net.ccbluex.avocado.features.module.modules.combat.KeepSprint;
import net.ccbluex.avocado.features.module.modules.combat.NoFriends;
import net.ccbluex.avocado.features.module.modules.combat.SwingFailData;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.features.module.modules.world.Fucker;
import net.ccbluex.avocado.features.module.modules.world.Nuker;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Tower;
import net.ccbluex.avocado.utils.attack.CPSCounter;
import net.ccbluex.avocado.utils.attack.CooldownHelper;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.BlinkUtils;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.MovingObjectExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtils;
import net.ccbluex.avocado.utils.inventory.SilentHotbar;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.movement.MovementUtils;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.RandomizationSettings;
import net.ccbluex.avocado.utils.rotation.RaycastUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationSettings;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayer;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.ccbluex.avocado.utils.timing.TimeUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u00ca\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\bn\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u00d8\u0002\u001a\u00030\u00d9\u00022\u0007\u0010\u00da\u0002\u001a\u00020\u0005H\u0016J\b\u0010\u00df\u0002\u001a\u00030\u00d9\u0002J\u001c\u0010\u00e6\u0002\u001a\u00030\u00d9\u00022\u0007\u0010\u00e7\u0002\u001a\u00020\u00052\u0007\u0010\u00e8\u0002\u001a\u00020\u0005H\u0002J\n\u0010\u00e9\u0002\u001a\u00030\u00d9\u0002H\u0002J\u001d\u0010\u00ea\u0002\u001a\u00030\u00d9\u00022\b\u0010\u00eb\u0002\u001a\u00030\u00bb\u00022\u0007\u0010\u00e8\u0002\u001a\u00020\u0005H\u0002J\u0013\u0010\u00ec\u0002\u001a\u00020\u00052\b\u0010\u00eb\u0002\u001a\u00030\u00ed\u0002H\u0002J\u0014\u0010\u00ee\u0002\u001a\u00030\u00ef\u00022\b\u0010\u00f0\u0002\u001a\u00030\u00ef\u0002H\u0002J\t\u0010\u00f1\u0002\u001a\u00020\u0014H\u0002J\n\u0010\u00f2\u0002\u001a\u00030\u00d9\u0002H\u0002J(\u0010\u00f3\u0002\u001a\u00030\u00d9\u00022\b\u0010\u00f4\u0002\u001a\u00030\u00ed\u00022\u0007\u0010\u00f5\u0002\u001a\u00020\u00052\t\b\u0002\u0010\u00f6\u0002\u001a\u00020\u0005H\u0002J\u0015\u0010\u00f7\u0002\u001a\u00030\u00d9\u00022\t\b\u0002\u0010\u00f8\u0002\u001a\u00020\u0005H\u0002J\u0013\u0010\u00fb\u0002\u001a\u00020\u00052\b\u0010\u00fc\u0002\u001a\u00030\u00fd\u0002H\u0002JL\u0010\u00fe\u0002\u001a\u00030\u00d9\u00022\b\u0010\u00ff\u0002\u001a\u00030\u00ed\u00022\b\u0010\u0080\u0003\u001a\u00030\u0081\u00032\b\u0010\u0082\u0003\u001a\u00030\u0083\u00032\u000f\u0010\u0084\u0003\u001a\n\u0012\u0005\u0012\u00030\u00d9\u00020\u0085\u00032\u0011\b\u0002\u0010\u0086\u0003\u001a\n\u0012\u0005\u0012\u00030\u00d9\u00020\u0085\u0003H\u0002J\u0013\u0010\u0087\u0003\u001a\u00030\u00d9\u00022\u0007\u0010\u0088\u0003\u001a\u00020\u0014H\u0002J\t\u0010\u0089\u0003\u001a\u00020\u0005H\u0002J\n\u0010\u008a\u0003\u001a\u00030\u00d9\u0002H\u0002J\n\u0010\u008b\u0003\u001a\u00030\u00d9\u0002H\u0002J\u0013\u0010\u008e\u0003\u001a\u00020\u00052\b\u0010\u00eb\u0002\u001a\u00030\u00bb\u0002H\u0002J\u0012\u0010$\u001a\u00020#2\b\u0010\u00eb\u0002\u001a\u00030\u00ed\u0002H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b(\u0010%R\u001b\u0010+\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b,\u0010%R\u001b\u0010.\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b/\u0010%R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00104R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u00106\u001a\u0004\b8\u00104R\u001b\u0010:\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b;\u0010\u0016R\u001b\u0010=\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b>\u0010%R\u001b\u0010@\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\u0018\u001a\u0004\bA\u0010\u0016R\u001b\u0010C\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u001b\u0010L\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bM\u0010\u0007R\u001b\u0010O\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bQ\u0010\t\u001a\u0004\bP\u0010\u0007R\u001b\u0010R\u001a\u0002028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u00106\u001a\u0004\bS\u00104R\u001b\u0010U\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bW\u00106\u001a\u0004\bV\u00104R\u001b\u0010X\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bZ\u0010\t\u001a\u0004\bY\u0010\u0007R\u001b\u0010[\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b]\u0010*\u001a\u0004\b\\\u0010%R\u001b\u0010^\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b`\u00106\u001a\u0004\b_\u00104R\u001b\u0010a\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bc\u0010\t\u001a\u0004\bb\u0010\u0007R\u001b\u0010d\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bf\u0010\t\u001a\u0004\be\u0010\u0007R\u001b\u0010g\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bi\u0010\u0018\u001a\u0004\bh\u0010\u0016R\u001b\u0010j\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bl\u0010\t\u001a\u0004\bk\u0010\u0007R\u001b\u0010m\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bo\u0010\t\u001a\u0004\bn\u0010\u0007R\u001b\u0010p\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\br\u0010\t\u001a\u0004\bq\u0010\u0007R\u001b\u0010s\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bu\u0010\t\u001a\u0004\bt\u0010\u0007R\u001b\u0010v\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bx\u0010\u0018\u001a\u0004\bw\u0010\u0016R\u001b\u0010y\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b{\u0010\t\u001a\u0004\bz\u0010\u0007R\u001b\u0010|\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b~\u0010\t\u001a\u0004\b}\u0010\u0007R\u001d\u0010\u007f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0081\u0001\u0010\t\u001a\u0005\b\u0080\u0001\u0010\u0007R1\u0010\u0083\u0001\u001a\u00020#2\u0007\u0010\u0082\u0001\u001a\u00020#8B@BX\u0082\u008e\u0002\u00a2\u0006\u0016\n\u0005\b\u0087\u0001\u0010\u0012\u001a\u0005\b\u0084\u0001\u0010%\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u0088\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0018\u001a\u0005\b\u0089\u0001\u0010\u0016R\u001e\u0010\u008b\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008d\u0001\u0010*\u001a\u0005\b\u008c\u0001\u0010%R\u001e\u0010\u008e\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u0018\u001a\u0005\b\u008f\u0001\u0010\u0016R\u001e\u0010\u0091\u0001\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0093\u0001\u00106\u001a\u0005\b\u0092\u0001\u00104R\u001e\u0010\u0094\u0001\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0096\u0001\u00106\u001a\u0005\b\u0095\u0001\u00104R\u001e\u0010\u0097\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0099\u0001\u0010*\u001a\u0005\b\u0098\u0001\u0010%R\u001e\u0010\u009a\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009c\u0001\u0010*\u001a\u0005\b\u009b\u0001\u0010%R\u001e\u0010\u009d\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u009f\u0001\u0010*\u001a\u0005\b\u009e\u0001\u0010%R\u0010\u0010\u00a0\u0001\u001a\u00030\u00a1\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u00a2\u0001\u001a\u00030\u00a3\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u00a4\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000f\u001a\u0005\b\u00a7\u0001\u0010\u0007*\u0006\b\u00a5\u0001\u0010\u00a6\u0001R\u001e\u0010\u00a8\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00aa\u0001\u0010\t\u001a\u0005\b\u00a9\u0001\u0010\u0007R\u001e\u0010\u00ab\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ad\u0001\u0010\t\u001a\u0005\b\u00ac\u0001\u0010\u0007R\u001e\u0010\u00ae\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b0\u0001\u0010\t\u001a\u0005\b\u00af\u0001\u0010\u0007R\u001e\u0010\u00b1\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b3\u0001\u0010\u0018\u001a\u0005\b\u00b2\u0001\u0010\u0016R\u001e\u0010\u00b4\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b6\u0001\u0010\t\u001a\u0005\b\u00b5\u0001\u0010\u0007R\u001f\u0010\u00b7\u0001\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0006\b\u00b9\u0001\u0010\u00ba\u0001\u001a\u0005\b\u00b8\u0001\u0010\u0010R'\u0010\u00bb\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u00bc\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00bf\u0001\u0010\u00c0\u0001\u001a\u0006\b\u00bd\u0001\u0010\u00be\u0001R\u001e\u0010\u00c1\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00c3\u0001\u0010\t\u001a\u0005\b\u00c2\u0001\u0010\u0007R\u0010\u0010\u00c4\u0001\u001a\u00030\u00c5\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u00c6\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00c8\u0001\u0010\t\u001a\u0005\b\u00c7\u0001\u0010\u0007R\u0016\u0010\u00c9\u0001\u001a\t\u0012\u0004\u0012\u0002020\u00ca\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u00cb\u0001\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\u000f\u001a\u0005\b\u00cd\u0001\u00104*\u0006\b\u00cc\u0001\u0010\u00a6\u0001R\u0016\u0010\u00ce\u0001\u001a\t\u0012\u0004\u0012\u0002020\u00ca\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u00cf\u0001\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\u000f\u001a\u0005\b\u00d1\u0001\u00104*\u0006\b\u00d0\u0001\u0010\u00a6\u0001R'\u0010\u00d2\u0001\u001a\t\u0012\u0004\u0012\u00020#0\u00bc\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\b\u00d4\u0001\u0010\u00c0\u0001\u001a\u0006\b\u00d3\u0001\u0010\u00be\u0001R\u001e\u0010\u00d5\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00d7\u0001\u0010*\u001a\u0005\b\u00d6\u0001\u0010%R\u001e\u0010\u00d8\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00da\u0001\u0010\u0018\u001a\u0005\b\u00d9\u0001\u0010\u0016R\u001e\u0010\u00db\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00dd\u0001\u0010\t\u001a\u0005\b\u00dc\u0001\u0010\u0007R\u001e\u0010\u00de\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e0\u0001\u0010*\u001a\u0005\b\u00df\u0001\u0010%R\u001e\u0010\u00e1\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e3\u0001\u0010\t\u001a\u0005\b\u00e2\u0001\u0010\u0007R\u001e\u0010\u00e4\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e6\u0001\u0010\t\u001a\u0005\b\u00e5\u0001\u0010\u0007R\u001e\u0010\u00e7\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00e9\u0001\u0010\t\u001a\u0005\b\u00e8\u0001\u0010\u0007R\u001e\u0010\u00ea\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ec\u0001\u0010\t\u001a\u0005\b\u00eb\u0001\u0010\u0007R\u001e\u0010\u00ed\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ef\u0001\u0010*\u001a\u0005\b\u00ee\u0001\u0010%R\u0010\u0010\u00f0\u0001\u001a\u00030\u00a3\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u00f1\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00f3\u0001\u0010\u0018\u001a\u0005\b\u00f2\u0001\u0010\u0016R\u001e\u0010\u00f4\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00f6\u0001\u0010\t\u001a\u0005\b\u00f5\u0001\u0010\u0007R\u0010\u0010\u00f7\u0001\u001a\u00030\u00f8\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u00f9\u0001\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00fb\u0001\u0010*\u001a\u0005\b\u00fa\u0001\u0010%R\u001e\u0010\u00fc\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00fe\u0001\u0010\t\u001a\u0005\b\u00fd\u0001\u0010\u0007R\u001e\u0010\u00ff\u0001\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0081\u0002\u0010\t\u001a\u0005\b\u0080\u0002\u0010\u0007R\u001e\u0010\u0082\u0002\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0084\u0002\u0010\u0018\u001a\u0005\b\u0083\u0002\u0010\u0016R\u001e\u0010\u0085\u0002\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0087\u0002\u0010\u0012\u001a\u0005\b\u0086\u0002\u00104R\u001e\u0010\u0088\u0002\u001a\u0002028BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008a\u0002\u0010\u0012\u001a\u0005\b\u0089\u0002\u00104R\u001e\u0010\u008b\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u008d\u0002\u0010\u0012\u001a\u0005\b\u008c\u0002\u0010\u0007R\u001e\u0010\u008e\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0090\u0002\u0010\u0012\u001a\u0005\b\u008f\u0002\u0010\u0007R \u0010\u0091\u0002\u001a\u00030\u0092\u00028BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u0095\u0002\u0010\u0012\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002R\u001e\u0010\u0096\u0002\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u0098\u0002\u0010\u0012\u001a\u0005\b\u0097\u0002\u0010%R \u0010\u0099\u0002\u001a\u00030\u0092\u00028BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u009b\u0002\u0010\u0012\u001a\u0006\b\u009a\u0002\u0010\u0094\u0002R \u0010\u009c\u0002\u001a\u00030\u0092\u00028BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u009e\u0002\u0010\u0012\u001a\u0006\b\u009d\u0002\u0010\u0094\u0002R\u001e\u0010\u009f\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a1\u0002\u0010\u0012\u001a\u0005\b\u00a0\u0002\u0010\u0007R\u001e\u0010\u00a2\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a4\u0002\u0010\u0012\u001a\u0005\b\u00a3\u0002\u0010\u0007R\u001e\u0010\u00a5\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00a7\u0002\u0010\u0012\u001a\u0005\b\u00a6\u0002\u0010\u0007R&\u0010\u00a8\u0002\u001a\t\u0012\u0004\u0012\u00020#0\u00bc\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00aa\u0002\u0010\u0012\u001a\u0006\b\u00a9\u0002\u0010\u00be\u0001R\u001e\u0010\u00ab\u0002\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00ad\u0002\u0010\u0012\u001a\u0005\b\u00ac\u0002\u0010%R\u001e\u0010\u00ae\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b0\u0002\u0010\u0012\u001a\u0005\b\u00af\u0002\u0010\u0007R&\u0010\u00b1\u0002\u001a\t\u0012\u0004\u0012\u00020#0\u00bc\u00018BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0005\b\u00b3\u0002\u0010\u0012\u001a\u0006\b\u00b2\u0002\u0010\u00be\u0001R\u001e\u0010\u00b4\u0002\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b6\u0002\u0010\u0012\u001a\u0005\b\u00b5\u0002\u0010%R\u001e\u0010\u00b7\u0002\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\u000e\n\u0005\b\u00b9\u0002\u0010\u0012\u001a\u0005\b\u00b8\u0002\u0010\u0007R\"\u0010\u00ba\u0002\u001a\u0005\u0018\u00010\u00bb\u0002X\u0086\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u00bc\u0002\u0010\u00bd\u0002\"\u0006\b\u00be\u0002\u0010\u00bf\u0002R\u000f\u0010\u00c0\u0002\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u00c1\u0002\u001a\t\u0012\u0004\u0012\u00020\u00140\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u00c3\u0002\u001a\u00030\u00c4\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c5\u0002\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00c6\u0002\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R$\u0010\u00c7\u0002\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u00c9\u0002\u0012\u0004\u0012\u00020\u00140\u00c8\u00020\u00c2\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u00ca\u0002\u001a\u00030\u00cb\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u00cc\u0002\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u00cd\u0002\u0010\u0007\"\u0006\b\u00ce\u0002\u0010\u00cf\u0002R\u001e\u0010\u00d0\u0002\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u0011\n\u0000\u001a\u0005\b\u00d1\u0002\u0010\u0007\"\u0006\b\u00d2\u0002\u0010\u00cf\u0002R\u000f\u0010\u00d3\u0002\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u00d4\u0002\u001a\u00030\u00c4\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u00d5\u0002\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u00d6\u0002\u001a\n\u0012\u0005\u0012\u00030\u00d7\u00020\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u00db\u0002\u001a\u00030\u00d9\u0002\u00a2\u0006\r\n\u0003\u0010\u00de\u0002\u001a\u0006\b\u00dc\u0002\u0010\u00dd\u0002R\u0018\u0010\u00e0\u0002\u001a\u00030\u00d9\u0002\u00a2\u0006\r\n\u0003\u0010\u00de\u0002\u001a\u0006\b\u00e1\u0002\u0010\u00dd\u0002R\u0018\u0010\u00e2\u0002\u001a\u00030\u00d9\u0002\u00a2\u0006\r\n\u0003\u0010\u00de\u0002\u001a\u0006\b\u00e3\u0002\u0010\u00dd\u0002R\u0018\u0010\u00e4\u0002\u001a\u00030\u00d9\u0002\u00a2\u0006\r\n\u0003\u0010\u00de\u0002\u001a\u0006\b\u00e5\u0002\u0010\u00dd\u0002R\u0018\u0010\u00f9\u0002\u001a\u00030\u00d9\u0002\u00a2\u0006\r\n\u0003\u0010\u00de\u0002\u001a\u0006\b\u00fa\u0002\u0010\u00dd\u0002R\u0017\u0010\u008c\u0003\u001a\u00020\u00058\u00c2\u0002X\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u008d\u0003\u0010\u0007R\u0016\u0010\u008f\u0003\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0090\u0003\u0010\u0007R\u0016\u0010\u0091\u0003\u001a\u00020#8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0092\u0003\u0010%R\u0016\u0010\u0093\u0003\u001a\u0002028VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0094\u0003\u00104R\u0013\u0010\u0095\u0003\u001a\u00020\u00058F\u00a2\u0006\u0007\u001a\u0005\b\u0095\u0003\u0010\u0007\u00a8\u0006\u0096\u0003"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/KillAura;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "simulateCooldown", "", "getSimulateCooldown", "()Z", "simulateCooldown$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "simulateDoubleClicking", "getSimulateDoubleClicking", "simulateDoubleClicking$delegate", "cps", "Lkotlin/ranges/IntRange;", "getCps", "()Lkotlin/ranges/IntRange;", "cps$delegate", "Lnet/ccbluex/avocado/config/Value;", "hurtTime", "", "getHurtTime", "()I", "hurtTime$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "activationSlot", "getActivationSlot", "activationSlot$delegate", "preferredSlot", "getPreferredSlot", "preferredSlot$delegate", "clickOnly", "getClickOnly", "clickOnly$delegate", "range", "", "getRange", "()F", "range$delegate", "scanRange", "getScanRange", "scanRange$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "throughWallsRange", "getThroughWallsRange", "throughWallsRange$delegate", "rangeSprintReduction", "getRangeSprintReduction", "rangeSprintReduction$delegate", "priority", "", "getPriority", "()Ljava/lang/String;", "priority$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "targetMode", "getTargetMode", "targetMode$delegate", "limitedMultiTargets", "getLimitedMultiTargets", "limitedMultiTargets$delegate", "maxSwitchFOV", "getMaxSwitchFOV", "maxSwitchFOV$delegate", "switchDelay", "getSwitchDelay", "switchDelay$delegate", "swing", "getSwing", "swing$delegate", "keepSprint", "getKeepSprint", "keepSprint$delegate", "autoF5", "getAutoF5", "autoF5$delegate", "onScaffold", "getOnScaffold", "onScaffold$delegate", "onDestroyBlock", "getOnDestroyBlock", "onDestroyBlock$delegate", "autoBlock", "getAutoBlock", "autoBlock$delegate", "autoBlockTiming", "getAutoBlockTiming", "autoBlockTiming$delegate", "releaseBlocking", "getReleaseBlocking", "releaseBlocking$delegate", "blockMaxRange", "getBlockMaxRange", "blockMaxRange$delegate", "unblockMode", "getUnblockMode", "unblockMode$delegate", "forceBlockRender", "getForceBlockRender", "forceBlockRender$delegate", "ignoreTickRule", "getIgnoreTickRule", "ignoreTickRule$delegate", "blockRate", "getBlockRate", "blockRate$delegate", "uncpAutoBlock", "getUncpAutoBlock", "uncpAutoBlock$delegate", "switchStartBlock", "getSwitchStartBlock", "switchStartBlock$delegate", "interactAutoBlock", "getInteractAutoBlock", "interactAutoBlock$delegate", "blinkAutoBlock", "getBlinkAutoBlock", "blinkAutoBlock$delegate", "blinkBlockTicks", "getBlinkBlockTicks", "blinkBlockTicks$delegate", "smartAutoBlock", "getSmartAutoBlock", "smartAutoBlock$delegate", "forceBlock", "getForceBlock", "forceBlock$delegate", "checkWeapon", "getCheckWeapon", "checkWeapon$delegate", "<set-?>", "blockRange", "getBlockRange", "setBlockRange", "(F)V", "blockRange$delegate", "maxOwnHurtTime", "getMaxOwnHurtTime", "maxOwnHurtTime$delegate", "maxDirectionDiff", "getMaxDirectionDiff", "maxDirectionDiff$delegate", "maxSwingProgress", "getMaxSwingProgress", "maxSwingProgress$delegate", "rotationMode", "getRotationMode", "rotationMode$delegate", "smoothMode", "getSmoothMode", "smoothMode$delegate", "customSmooth", "getCustomSmooth", "customSmooth$delegate", "maxTurnSpeed", "getMaxTurnSpeed", "maxTurnSpeed$delegate", "minTurnSpeed", "getMinTurnSpeed", "minTurnSpeed$delegate", "options", "Lnet/ccbluex/avocado/utils/rotation/RotationSettings;", "raycastValue", "Lnet/ccbluex/avocado/config/BoolValue;", "raycast", "getRaycast$delegate", "(Lnet/ccbluex/avocado/features/module/modules/combat/KillAura;)Ljava/lang/Object;", "getRaycast", "raycastIgnored", "getRaycastIgnored", "raycastIgnored$delegate", "livingRaycast", "getLivingRaycast", "livingRaycast$delegate", "useHitDelay", "getUseHitDelay", "useHitDelay$delegate", "hitDelayTicks", "getHitDelayTicks", "hitDelayTicks$delegate", "generateClicksBasedOnDist", "getGenerateClicksBasedOnDist", "generateClicksBasedOnDist$delegate", "cpsMultiplier", "getCpsMultiplier", "cpsMultiplier$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "distanceFactor", "Lkotlin/ranges/ClosedFloatingPointRange;", "getDistanceFactor", "()Lkotlin/ranges/ClosedFloatingPointRange;", "distanceFactor$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "generateSpotBasedOnDistance", "getGenerateSpotBasedOnDistance", "generateSpotBasedOnDistance$delegate", "randomization", "Lnet/ccbluex/avocado/utils/rotation/RandomizationSettings;", "outBorder", "getOutBorder", "outBorder$delegate", "highestBodyPointToTargetValue", "Lnet/ccbluex/avocado/config/Value;", "highestBodyPointToTarget", "getHighestBodyPointToTarget$delegate", "getHighestBodyPointToTarget", "lowestBodyPointToTargetValue", "lowestBodyPointToTarget", "getLowestBodyPointToTarget$delegate", "getLowestBodyPointToTarget", "horizontalBodySearchRange", "getHorizontalBodySearchRange", "horizontalBodySearchRange$delegate", "fov", "getFov", "fov$delegate", "predictClientMovement", "getPredictClientMovement", "predictClientMovement$delegate", "predictOnlyWhenOutOfRange", "getPredictOnlyWhenOutOfRange", "predictOnlyWhenOutOfRange$delegate", "predictEnemyPosition", "getPredictEnemyPosition", "predictEnemyPosition$delegate", "forceFirstHit", "getForceFirstHit", "forceFirstHit$delegate", "failSwing", "getFailSwing", "failSwing$delegate", "respectMissCooldown", "getRespectMissCooldown", "respectMissCooldown$delegate", "swingOnlyInAir", "getSwingOnlyInAir", "swingOnlyInAir$delegate", "maxRotationDifferenceToSwing", "getMaxRotationDifferenceToSwing", "maxRotationDifferenceToSwing$delegate", "swingWhenTicksLate", "ticksLateToSwing", "getTicksLateToSwing", "ticksLateToSwing$delegate", "renderBoxOnSwingFail", "getRenderBoxOnSwingFail", "renderBoxOnSwingFail$delegate", "renderBoxColor", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "renderBoxFadeSeconds", "getRenderBoxFadeSeconds", "renderBoxFadeSeconds$delegate", "simulateClosingInventory", "getSimulateClosingInventory", "simulateClosingInventory$delegate", "noInventoryAttack", "getNoInventoryAttack", "noInventoryAttack$delegate", "noInventoryDelay", "getNoInventoryDelay", "noInventoryDelay$delegate", "noConsumeAttack", "getNoConsumeAttack", "noConsumeAttack$delegate", "mark", "getMark", "mark$delegate", "fakeSharp", "getFakeSharp", "fakeSharp$delegate", "renderAimPointBox", "getRenderAimPointBox", "renderAimPointBox$delegate", "aimPointBoxColor", "Ljava/awt/Color;", "getAimPointBoxColor", "()Ljava/awt/Color;", "aimPointBoxColor$delegate", "aimPointBoxSize", "getAimPointBoxSize", "aimPointBoxSize$delegate", "circleStartColor", "getCircleStartColor", "circleStartColor$delegate", "circleEndColor", "getCircleEndColor", "circleEndColor$delegate", "fillInnerCircle", "getFillInnerCircle", "fillInnerCircle$delegate", "withHeight", "getWithHeight", "withHeight$delegate", "animateHeight", "getAnimateHeight", "animateHeight$delegate", "heightRange", "getHeightRange", "heightRange$delegate", "extraWidth", "getExtraWidth", "extraWidth$delegate", "animateCircleY", "getAnimateCircleY", "animateCircleY$delegate", "circleYRange", "getCircleYRange", "circleYRange$delegate", "duration", "getDuration", "duration$delegate", "boxOutline", "getBoxOutline", "boxOutline$delegate", "target", "Lnet/minecraft/entity/EntityLivingBase;", "getTarget", "()Lnet/minecraft/entity/EntityLivingBase;", "setTarget", "(Lnet/minecraft/entity/EntityLivingBase;)V", "hittable", "prevTargetEntities", "", "attackTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "attackDelay", "clicks", "attackTickTimes", "Lkotlin/Pair;", "Lnet/minecraft/util/MovingObjectPosition;", "containerOpen", "", "renderBlocking", "getRenderBlocking", "setRenderBlocking", "(Z)V", "blockStatus", "getBlockStatus", "setBlockStatus", "blockStopInDead", "switchTimer", "blinked", "swingFails", "Lnet/ccbluex/avocado/features/module/modules/combat/SwingFailData;", "onToggle", "", "state", "onRotationUpdate", "getOnRotationUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "update", "onWorld", "getOnWorld", "onTick", "getOnTick", "onRender3D", "getOnRender3D", "runAttack", "isFirstClick", "isLastClick", "updateTarget", "attackEntity", "entity", "updateRotations", "Lnet/minecraft/entity/Entity;", "calculateSmoothSpeed", "", "diffAngle", "ticksSinceClick", "updateHittable", "startBlocking", "interactEntity", "interact", "fake", "stopBlocking", "forceStop", "onPacket", "getOnPacket", "shouldDelayClick", "currentType", "Lnet/minecraft/util/MovingObjectPosition$MovingObjectType;", "checkIfAimingAtBox", "targetToCheck", "currentRotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "eyes", "Lnet/minecraft/util/Vec3;", "onSuccess", "Lkotlin/Function0;", "onFail", "switchToSlot", "slot", "shouldPrioritize", "handleFailedSwings", "drawAimPointBox", "cancelRun", "getCancelRun", "isAlive", "canBlock", "getCanBlock", "maxRange", "getMaxRange", "tag", "getTag", "isBlockingChestAura", "Avocado"})
@SourceDebugExtension(value={"SMAP\nKillAura.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KillAura.kt\nnet/ccbluex/avocado/features/module/modules/combat/KillAura\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 PlayerExtension.kt\nnet/ccbluex/avocado/utils/extensions/PlayerExtensionKt\n+ 4 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,1331:1\n1285#1:1332\n1285#1:1349\n1285#1:1350\n1#2:1333\n317#3,15:1334\n22#4,7:1351\n22#4,7:1358\n22#4,7:1365\n22#4,7:1372\n22#4,7:1379\n*S KotlinDebug\n*F\n+ 1 KillAura.kt\nnet/ccbluex/avocado/features/module/modules/combat/KillAura\n*L\n371#1:1332\n421#1:1349\n522#1:1350\n785#1:1334,15\n366#1:1351,7\n382#1:1358,7\n392#1:1365,7\n517#1:1372,7\n1166#1:1379,7\n*E\n"})
public final class KillAura
extends Module {
    @NotNull
    public static final KillAura INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue simulateCooldown$delegate;
    @NotNull
    private static final BoolValue simulateDoubleClicking$delegate;
    @NotNull
    private static final Value cps$delegate;
    @NotNull
    private static final IntValue hurtTime$delegate;
    @NotNull
    private static final BoolValue activationSlot$delegate;
    @NotNull
    private static final IntValue preferredSlot$delegate;
    @NotNull
    private static final BoolValue clickOnly$delegate;
    @NotNull
    private static final Value range$delegate;
    @NotNull
    private static final FloatValue scanRange$delegate;
    @NotNull
    private static final FloatValue throughWallsRange$delegate;
    @NotNull
    private static final FloatValue rangeSprintReduction$delegate;
    @NotNull
    private static final ListValue priority$delegate;
    @NotNull
    private static final ListValue targetMode$delegate;
    @NotNull
    private static final IntValue limitedMultiTargets$delegate;
    @NotNull
    private static final FloatValue maxSwitchFOV$delegate;
    @NotNull
    private static final IntValue switchDelay$delegate;
    @NotNull
    private static final BoolValue swing$delegate;
    @NotNull
    private static final BoolValue keepSprint$delegate;
    @NotNull
    private static final BoolValue autoF5$delegate;
    @NotNull
    private static final BoolValue onScaffold$delegate;
    @NotNull
    private static final BoolValue onDestroyBlock$delegate;
    @NotNull
    private static final ListValue autoBlock$delegate;
    @NotNull
    private static final ListValue autoBlockTiming$delegate;
    @NotNull
    private static final BoolValue releaseBlocking$delegate;
    @NotNull
    private static final FloatValue blockMaxRange$delegate;
    @NotNull
    private static final ListValue unblockMode$delegate;
    @NotNull
    private static final BoolValue forceBlockRender$delegate;
    @NotNull
    private static final BoolValue ignoreTickRule$delegate;
    @NotNull
    private static final IntValue blockRate$delegate;
    @NotNull
    private static final BoolValue uncpAutoBlock$delegate;
    @NotNull
    private static final BoolValue switchStartBlock$delegate;
    @NotNull
    private static final BoolValue interactAutoBlock$delegate;
    @NotNull
    private static final BoolValue blinkAutoBlock$delegate;
    @NotNull
    private static final IntValue blinkBlockTicks$delegate;
    @NotNull
    private static final BoolValue smartAutoBlock$delegate;
    @NotNull
    private static final BoolValue forceBlock$delegate;
    @NotNull
    private static final BoolValue checkWeapon$delegate;
    @NotNull
    private static final Value blockRange$delegate;
    @NotNull
    private static final IntValue maxOwnHurtTime$delegate;
    @NotNull
    private static final FloatValue maxDirectionDiff$delegate;
    @NotNull
    private static final IntValue maxSwingProgress$delegate;
    @NotNull
    private static final ListValue rotationMode$delegate;
    @NotNull
    private static final ListValue smoothMode$delegate;
    @NotNull
    private static final FloatValue customSmooth$delegate;
    @NotNull
    private static final FloatValue maxTurnSpeed$delegate;
    @NotNull
    private static final FloatValue minTurnSpeed$delegate;
    @NotNull
    private static final RotationSettings options;
    @NotNull
    private static final BoolValue raycastValue;
    @NotNull
    private static final BoolValue raycastIgnored$delegate;
    @NotNull
    private static final BoolValue livingRaycast$delegate;
    @NotNull
    private static final BoolValue useHitDelay$delegate;
    @NotNull
    private static final IntValue hitDelayTicks$delegate;
    @NotNull
    private static final BoolValue generateClicksBasedOnDist$delegate;
    @NotNull
    private static final IntRangeValue cpsMultiplier$delegate;
    @NotNull
    private static final FloatRangeValue distanceFactor$delegate;
    @NotNull
    private static final BoolValue generateSpotBasedOnDistance$delegate;
    @NotNull
    private static final RandomizationSettings randomization;
    @NotNull
    private static final BoolValue outBorder$delegate;
    @NotNull
    private static final Value<String> highestBodyPointToTargetValue;
    @NotNull
    private static final Value<String> lowestBodyPointToTargetValue;
    @NotNull
    private static final FloatRangeValue horizontalBodySearchRange$delegate;
    @NotNull
    private static final FloatValue fov$delegate;
    @NotNull
    private static final IntValue predictClientMovement$delegate;
    @NotNull
    private static final BoolValue predictOnlyWhenOutOfRange$delegate;
    @NotNull
    private static final FloatValue predictEnemyPosition$delegate;
    @NotNull
    private static final BoolValue forceFirstHit$delegate;
    @NotNull
    private static final BoolValue failSwing$delegate;
    @NotNull
    private static final BoolValue respectMissCooldown$delegate;
    @NotNull
    private static final BoolValue swingOnlyInAir$delegate;
    @NotNull
    private static final FloatValue maxRotationDifferenceToSwing$delegate;
    @NotNull
    private static final BoolValue swingWhenTicksLate;
    @NotNull
    private static final IntValue ticksLateToSwing$delegate;
    @NotNull
    private static final BoolValue renderBoxOnSwingFail$delegate;
    @NotNull
    private static final ColorSettingsInteger renderBoxColor;
    @NotNull
    private static final FloatValue renderBoxFadeSeconds$delegate;
    @NotNull
    private static final BoolValue simulateClosingInventory$delegate;
    @NotNull
    private static final BoolValue noInventoryAttack$delegate;
    @NotNull
    private static final IntValue noInventoryDelay$delegate;
    @NotNull
    private static final Value noConsumeAttack$delegate;
    @NotNull
    private static final Value mark$delegate;
    @NotNull
    private static final Value fakeSharp$delegate;
    @NotNull
    private static final Value renderAimPointBox$delegate;
    @NotNull
    private static final Value aimPointBoxColor$delegate;
    @NotNull
    private static final Value aimPointBoxSize$delegate;
    @NotNull
    private static final Value circleStartColor$delegate;
    @NotNull
    private static final Value circleEndColor$delegate;
    @NotNull
    private static final Value fillInnerCircle$delegate;
    @NotNull
    private static final Value withHeight$delegate;
    @NotNull
    private static final Value animateHeight$delegate;
    @NotNull
    private static final Value heightRange$delegate;
    @NotNull
    private static final Value extraWidth$delegate;
    @NotNull
    private static final Value animateCircleY$delegate;
    @NotNull
    private static final Value circleYRange$delegate;
    @NotNull
    private static final Value duration$delegate;
    @NotNull
    private static final Value boxOutline$delegate;
    @Nullable
    private static EntityLivingBase target;
    private static boolean hittable;
    @NotNull
    private static final List<Integer> prevTargetEntities;
    @NotNull
    private static final MSTimer attackTimer;
    private static int attackDelay;
    private static int clicks;
    @NotNull
    private static List<Pair<MovingObjectPosition, Integer>> attackTickTimes;
    private static long containerOpen;
    private static boolean renderBlocking;
    private static boolean blockStatus;
    private static boolean blockStopInDead;
    @NotNull
    private static final MSTimer switchTimer;
    private static boolean blinked;
    @NotNull
    private static final List<SwingFailData> swingFails;
    @NotNull
    private static final Unit onRotationUpdate;
    @NotNull
    private static final Unit onWorld;
    @NotNull
    private static final Unit onTick;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onPacket;

    private KillAura() {
        super("KillAura", Category.COMBAT, 19, false, null, null, false, false, false, false, 1016, null);
    }

    private final boolean getSimulateCooldown() {
        return (Boolean)simulateCooldown$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getSimulateDoubleClicking() {
        return (Boolean)simulateDoubleClicking$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final IntRange getCps() {
        return (IntRange)cps$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final int getHurtTime() {
        return ((Number)hurtTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getActivationSlot() {
        return (Boolean)activationSlot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final int getPreferredSlot() {
        return ((Number)preferredSlot$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final boolean getClickOnly() {
        return (Boolean)clickOnly$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).floatValue();
    }

    private final float getScanRange() {
        return ((Number)scanRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    private final float getThroughWallsRange() {
        return ((Number)throughWallsRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final float getRangeSprintReduction() {
        return ((Number)rangeSprintReduction$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final String getPriority() {
        return (String)priority$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11]);
    }

    private final String getTargetMode() {
        return (String)targetMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12]);
    }

    private final int getLimitedMultiTargets() {
        return ((Number)limitedMultiTargets$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).intValue();
    }

    private final float getMaxSwitchFOV() {
        return ((Number)maxSwitchFOV$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    private final int getSwitchDelay() {
        return ((Number)switchDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    private final boolean getSwing() {
        return (Boolean)swing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final boolean getKeepSprint() {
        return (Boolean)keepSprint$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final boolean getAutoF5() {
        return (Boolean)autoF5$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final boolean getOnScaffold() {
        return (Boolean)onScaffold$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final boolean getOnDestroyBlock() {
        return (Boolean)onDestroyBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    @NotNull
    public final String getAutoBlock() {
        return (String)autoBlock$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[21]);
    }

    private final String getAutoBlockTiming() {
        return (String)autoBlockTiming$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[22]);
    }

    private final boolean getReleaseBlocking() {
        return (Boolean)releaseBlocking$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    private final float getBlockMaxRange() {
        return ((Number)blockMaxRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[24])).floatValue();
    }

    private final String getUnblockMode() {
        return (String)unblockMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25]);
    }

    public final boolean getForceBlockRender() {
        return (Boolean)forceBlockRender$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[26]);
    }

    private final boolean getIgnoreTickRule() {
        return (Boolean)ignoreTickRule$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[27]);
    }

    private final int getBlockRate() {
        return ((Number)blockRate$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28])).intValue();
    }

    private final boolean getUncpAutoBlock() {
        return (Boolean)uncpAutoBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[29]);
    }

    private final boolean getSwitchStartBlock() {
        return (Boolean)switchStartBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[30]);
    }

    private final boolean getInteractAutoBlock() {
        return (Boolean)interactAutoBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[31]);
    }

    public final boolean getBlinkAutoBlock() {
        return (Boolean)blinkAutoBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[32]);
    }

    private final int getBlinkBlockTicks() {
        return ((Number)blinkBlockTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[33])).intValue();
    }

    private final boolean getSmartAutoBlock() {
        return (Boolean)smartAutoBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[34]);
    }

    private final boolean getForceBlock() {
        return (Boolean)forceBlock$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[35]);
    }

    private final boolean getCheckWeapon() {
        return (Boolean)checkWeapon$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[36]);
    }

    private final float getBlockRange() {
        return ((Number)blockRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[37])).floatValue();
    }

    private final void setBlockRange(float f) {
        blockRange$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[37], Float.valueOf(f));
    }

    private final int getMaxOwnHurtTime() {
        return ((Number)maxOwnHurtTime$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[38])).intValue();
    }

    private final float getMaxDirectionDiff() {
        return ((Number)maxDirectionDiff$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[39])).floatValue();
    }

    private final int getMaxSwingProgress() {
        return ((Number)maxSwingProgress$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[40])).intValue();
    }

    private final String getRotationMode() {
        return (String)rotationMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[41]);
    }

    private final String getSmoothMode() {
        return (String)smoothMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[42]);
    }

    private final float getCustomSmooth() {
        return ((Number)customSmooth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[43])).floatValue();
    }

    private final float getMaxTurnSpeed() {
        return ((Number)maxTurnSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[44])).floatValue();
    }

    private final float getMinTurnSpeed() {
        return ((Number)minTurnSpeed$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[45])).floatValue();
    }

    private final boolean getRaycast() {
        return (Boolean)raycastValue.getValue((Object)this, (KProperty)$$delegatedProperties[46]);
    }

    private static Object getRaycast$delegate(KillAura killAura) {
        return raycastValue;
    }

    private final boolean getRaycastIgnored() {
        return (Boolean)raycastIgnored$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[47]);
    }

    private final boolean getLivingRaycast() {
        return (Boolean)livingRaycast$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[48]);
    }

    private final boolean getUseHitDelay() {
        return (Boolean)useHitDelay$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[49]);
    }

    private final int getHitDelayTicks() {
        return ((Number)hitDelayTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[50])).intValue();
    }

    private final boolean getGenerateClicksBasedOnDist() {
        return (Boolean)generateClicksBasedOnDist$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[51]);
    }

    private final IntRange getCpsMultiplier() {
        return (IntRange)cpsMultiplier$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[52]);
    }

    private final ClosedFloatingPointRange<Float> getDistanceFactor() {
        return (ClosedFloatingPointRange)distanceFactor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[53]);
    }

    private final boolean getGenerateSpotBasedOnDistance() {
        return (Boolean)generateSpotBasedOnDistance$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[54]);
    }

    private final boolean getOutBorder() {
        return (Boolean)outBorder$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[55]);
    }

    private final String getHighestBodyPointToTarget() {
        return highestBodyPointToTargetValue.getValue(this, $$delegatedProperties[56]);
    }

    private static Object getHighestBodyPointToTarget$delegate(KillAura killAura) {
        return highestBodyPointToTargetValue;
    }

    private final String getLowestBodyPointToTarget() {
        return lowestBodyPointToTargetValue.getValue(this, $$delegatedProperties[57]);
    }

    private static Object getLowestBodyPointToTarget$delegate(KillAura killAura) {
        return lowestBodyPointToTargetValue;
    }

    private final ClosedFloatingPointRange<Float> getHorizontalBodySearchRange() {
        return (ClosedFloatingPointRange)horizontalBodySearchRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[58]);
    }

    private final float getFov() {
        return ((Number)fov$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[59])).floatValue();
    }

    private final int getPredictClientMovement() {
        return ((Number)predictClientMovement$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[60])).intValue();
    }

    private final boolean getPredictOnlyWhenOutOfRange() {
        return (Boolean)predictOnlyWhenOutOfRange$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[61]);
    }

    private final float getPredictEnemyPosition() {
        return ((Number)predictEnemyPosition$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[62])).floatValue();
    }

    private final boolean getForceFirstHit() {
        return (Boolean)forceFirstHit$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[63]);
    }

    private final boolean getFailSwing() {
        return (Boolean)failSwing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[64]);
    }

    private final boolean getRespectMissCooldown() {
        return (Boolean)respectMissCooldown$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[65]);
    }

    private final boolean getSwingOnlyInAir() {
        return (Boolean)swingOnlyInAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[66]);
    }

    private final float getMaxRotationDifferenceToSwing() {
        return ((Number)maxRotationDifferenceToSwing$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[67])).floatValue();
    }

    private final int getTicksLateToSwing() {
        return ((Number)ticksLateToSwing$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[68])).intValue();
    }

    private final boolean getRenderBoxOnSwingFail() {
        return (Boolean)renderBoxOnSwingFail$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[69]);
    }

    private final float getRenderBoxFadeSeconds() {
        return ((Number)renderBoxFadeSeconds$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[70])).floatValue();
    }

    private final boolean getSimulateClosingInventory() {
        return (Boolean)simulateClosingInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[71]);
    }

    private final boolean getNoInventoryAttack() {
        return (Boolean)noInventoryAttack$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[72]);
    }

    private final int getNoInventoryDelay() {
        return ((Number)noInventoryDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[73])).intValue();
    }

    private final String getNoConsumeAttack() {
        return (String)noConsumeAttack$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[74]);
    }

    private final String getMark() {
        return (String)mark$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[75]);
    }

    private final boolean getFakeSharp() {
        return (Boolean)fakeSharp$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[76]);
    }

    private final boolean getRenderAimPointBox() {
        return (Boolean)renderAimPointBox$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[77]);
    }

    private final Color getAimPointBoxColor() {
        return (Color)aimPointBoxColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[78]);
    }

    private final float getAimPointBoxSize() {
        return ((Number)aimPointBoxSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[79])).floatValue();
    }

    private final Color getCircleStartColor() {
        return (Color)circleStartColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[80]);
    }

    private final Color getCircleEndColor() {
        return (Color)circleEndColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[81]);
    }

    private final boolean getFillInnerCircle() {
        return (Boolean)fillInnerCircle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[82]);
    }

    private final boolean getWithHeight() {
        return (Boolean)withHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[83]);
    }

    private final boolean getAnimateHeight() {
        return (Boolean)animateHeight$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[84]);
    }

    private final ClosedFloatingPointRange<Float> getHeightRange() {
        return (ClosedFloatingPointRange)heightRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[85]);
    }

    private final float getExtraWidth() {
        return ((Number)extraWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[86])).floatValue();
    }

    private final boolean getAnimateCircleY() {
        return (Boolean)animateCircleY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[87]);
    }

    private final ClosedFloatingPointRange<Float> getCircleYRange() {
        return (ClosedFloatingPointRange)circleYRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[88]);
    }

    private final float getDuration() {
        return ((Number)duration$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[89])).floatValue();
    }

    private final boolean getBoxOutline() {
        return (Boolean)boxOutline$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[90]);
    }

    @Nullable
    public final EntityLivingBase getTarget() {
        return target;
    }

    public final void setTarget(@Nullable EntityLivingBase entityLivingBase) {
        target = entityLivingBase;
    }

    public final boolean getRenderBlocking() {
        return renderBlocking;
    }

    public final void setRenderBlocking(boolean bl) {
        renderBlocking = bl;
    }

    public final boolean getBlockStatus() {
        return blockStatus;
    }

    public final void setBlockStatus(boolean bl) {
        blockStatus = bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onToggle(boolean state) {
        target = null;
        hittable = false;
        prevTargetEntities.clear();
        attackTickTimes.clear();
        attackTimer.reset();
        clicks = 0;
        if (this.getBlinkAutoBlock()) {
            BlinkUtils.INSTANCE.unblink();
            blinked = false;
        }
        if (this.getAutoF5()) {
            this.getMc().gameSettings.thirdPersonView = 0;
        }
        this.stopBlocking(true);
        List<SwingFailData> list = swingFails;
        synchronized (list) {
            boolean bl = false;
            swingFails.clear();
            Unit unit = Unit.INSTANCE;
        }
        RotationUtils.INSTANCE.setCurrentRotation(null);
    }

    @NotNull
    public final Unit getOnRotationUpdate() {
        return onRotationUpdate;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void update() {
        KillAura this_$iv = this;
        boolean $i$f$getCancelRun = false;
        if (this_$iv.getMc().thePlayer.isSpectator()) return;
        EntityPlayerSP entityPlayerSP = this_$iv.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        if (!this_$iv.isAlive(entityPlayerSP)) return;
        if (Intrinsics.areEqual(this_$iv.getNoConsumeAttack(), "NoRotation") && ItemUtils.INSTANCE.isConsumingItem()) {
            return;
        }
        boolean bl = false;
        if (bl) return;
        if (this.getNoInventoryAttack()) {
            if (this.getMc().currentScreen instanceof GuiContainer) return;
            if (System.currentTimeMillis() - containerOpen < (long)this.getNoInventoryDelay()) {
                return;
            }
        }
        this.updateTarget();
        if (!this.getAutoF5()) return;
        if (this.getMc().gameSettings.thirdPersonView == 1) return;
        if (target == null) return;
        this.getMc().gameSettings.thirdPersonView = 1;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @NotNull
    public final Unit getOnTick() {
        return onTick;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    private final void runAttack(boolean isFirstClick, boolean isLastClick) {
        boolean manipulateInventory;
        EntityLivingBase entityLivingBase = target;
        if (entityLivingBase == null) {
            return;
        }
        EntityLivingBase currentTarget = entityLivingBase;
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
        if (Intrinsics.areEqual(this.getNoConsumeAttack(), "NoHits") && ItemUtils.INSTANCE.isConsumingItem()) {
            return;
        }
        boolean multi = Intrinsics.areEqual(this.getTargetMode(), "Multi");
        boolean bl = manipulateInventory = this.getSimulateClosingInventory() && !this.getNoInventoryAttack() && InventoryUtils.INSTANCE.getServerOpenInventory();
        if (hittable && currentTarget.hurtTime > this.getHurtTime()) {
            return;
        }
        if (!hittable && options.getRotationsActive()) {
            if (this.getSwing() && this.getFailSwing()) {
                Rotation rotation;
                Rotation rotation2 = RotationUtils.INSTANCE.getCurrentRotation();
                if (rotation2 == null) {
                    rotation2 = PlayerExtensionKt.getRotation(player);
                }
                if (RotationUtils.rotationDifference$default(RotationUtils.INSTANCE, rotation = rotation2, null, 2, null) > this.getMaxRotationDifferenceToSwing()) {
                    boolean shouldIgnore;
                    boolean bl2 = shouldIgnore = swingWhenTicksLate.isActive() && this.ticksSinceClick() >= this.getTicksLateToSwing();
                    if (!shouldIgnore) {
                        return;
                    }
                }
                RaycastUtils.INSTANCE.runWithModifiedRaycastResult(rotation, this.getRange(), this.getThroughWallsRange(), arg_0 -> KillAura.runAttack$lambda$84(manipulateInventory, isFirstClick, isLastClick, currentTarget, player, rotation, arg_0));
            }
            return;
        }
        if (manipulateInventory && isFirstClick) {
            InventoryUtils.INSTANCE.setServerOpenInventory(false);
        }
        blockStopInDead = false;
        if (!multi) {
            this.attackEntity(currentTarget, isLastClick);
        } else {
            int targets = 0;
            for (Entity entity : world.loadedEntityList) {
                Entity entity2 = player;
                Intrinsics.checkNotNull(entity);
                double distance = PlayerExtensionKt.getDistanceToEntityBox(entity2, entity);
                if (!(entity instanceof EntityLivingBase) || !EntityUtils.INSTANCE.isSelected(entity, true) || !(distance <= (double)this.getRange(entity))) continue;
                this.attackEntity((EntityLivingBase)entity, isLastClick);
                if (this.getLimitedMultiTargets() == 0 || this.getLimitedMultiTargets() > ++targets) continue;
            }
        }
        if (!isLastClick) {
            return;
        }
        boolean switchMode = Intrinsics.areEqual(this.getTargetMode(), "Switch");
        if (!switchMode || switchTimer.hasTimePassed(this.getSwitchDelay())) {
            ((Collection)prevTargetEntities).add(currentTarget.getEntityId());
            if (switchMode) {
                switchTimer.reset();
            }
        }
        if (manipulateInventory) {
            InventoryUtils.INSTANCE.setServerOpenInventory(true);
        }
    }

    private final void updateTarget() {
        if (this.shouldPrioritize()) {
            return;
        }
        target = null;
        boolean switchMode = Intrinsics.areEqual(this.getTargetMode(), "Switch");
        WorldClient worldClient = this.getMc().theWorld;
        if (worldClient == null) {
            return;
        }
        WorldClient theWorld = worldClient;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        Ref.ObjectRef bestTarget = new Ref.ObjectRef();
        Double bestValue = null;
        for (Entity entity : theWorld.loadedEntityList) {
            String string;
            if (!(entity instanceof EntityLivingBase) || !EntityUtils.INSTANCE.isSelected(entity, true) || switchMode && prevTargetEntities.contains(((EntityLivingBase)entity).getEntityId())) continue;
            double distance = ((Number)Backtrack.INSTANCE.runWithNearestTrackedDistance(entity, () -> KillAura.updateTarget$lambda$85(thePlayer, entity))).doubleValue();
            if (switchMode && distance > (double)this.getRange() && !((Collection)prevTargetEntities).isEmpty()) continue;
            float entityFov = RotationUtils.INSTANCE.rotationDifference(entity);
            if (distance > (double)this.getMaxRange() || !(this.getFov() == 180.0f) && entityFov > this.getFov() || switchMode && !EntityUtils.INSTANCE.isLookingOnEntities(entity, this.getMaxSwitchFOV())) continue;
            Intrinsics.checkNotNullExpressionValue(this.getPriority().toLowerCase(Locale.ROOT), "toLowerCase(...)");
            int n = -1;
            switch (string.hashCode()) {
                case -2090783039: {
                    if (string.equals("onladder")) {
                        n = 1;
                    }
                    break;
                }
                case 345048737: {
                    if (string.equals("inliquid")) {
                        n = 2;
                    }
                    break;
                }
                case 93086015: {
                    if (string.equals("armor")) {
                        n = 3;
                    }
                    break;
                }
                case 288459765: {
                    if (string.equals("distance")) {
                        n = 4;
                    }
                    break;
                }
                case 100364303: {
                    if (string.equals("inweb")) {
                        n = 5;
                    }
                    break;
                }
                case 399498632: {
                    if (string.equals("hurtresistance")) {
                        n = 6;
                    }
                    break;
                }
                case -930933036: {
                    if (string.equals("regenamplifier")) {
                        n = 7;
                    }
                    break;
                }
                case 701808476: {
                    if (string.equals("hurttime")) {
                        n = 8;
                    }
                    break;
                }
                case -1221262756: {
                    if (string.equals("health")) {
                        n = 9;
                    }
                    break;
                }
                case 886905078: {
                    if (string.equals("livingtime")) {
                        n = 10;
                    }
                    break;
                }
                case -109771221: {
                    if (string.equals("healthabsorption")) {
                        n = 11;
                    }
                    break;
                }
                case -962590849: {
                    if (string.equals("direction")) {
                        n = 12;
                    }
                    break;
                }
            }
            Double d2 = switch (n) {
                case 4 -> distance;
                case 12 -> entityFov;
                case 9 -> ((EntityLivingBase)entity).getHealth();
                case 10 -> -((double)((EntityLivingBase)entity).ticksExisted);
                case 3 -> ((EntityLivingBase)entity).getTotalArmorValue();
                case 6 -> ((EntityLivingBase)entity).hurtResistantTime;
                case 8 -> ((EntityLivingBase)entity).hurtTime;
                case 11 -> ((EntityLivingBase)entity).getHealth() + ((EntityLivingBase)entity).getAbsorptionAmount();
                case 7 -> ((EntityLivingBase)entity).isPotionActive(Potion.regeneration) ? (double)((EntityLivingBase)entity).getActivePotionEffect(Potion.regeneration).getAmplifier() : -1.0;
                case 5 -> ((EntityLivingBase)entity).isInWeb ? -1.0 : Double.MAX_VALUE;
                case 1 -> ((EntityLivingBase)entity).isOnLadder() ? -1.0 : Double.MAX_VALUE;
                case 2 -> ((EntityLivingBase)entity).isInWater() || ((EntityLivingBase)entity).isInLava() ? -1.0 : Double.MAX_VALUE;
                default -> null;
            };
            if (d2 == null) {
                continue;
            }
            double currentValue = d2;
            if (bestValue != null && !(currentValue < bestValue)) continue;
            bestValue = currentValue;
            bestTarget.element = entity;
        }
        if (bestTarget.element != null && Backtrack.INSTANCE.runWithNearestTrackedDistance((Entity)bestTarget.element, () -> KillAura.updateTarget$lambda$86(bestTarget)).booleanValue()) {
            target = (EntityLivingBase)bestTarget.element;
            return;
        }
        if (!((Collection)prevTargetEntities).isEmpty()) {
            prevTargetEntities.clear();
            this.updateTarget();
        }
    }

    private final void attackEntity(EntityLivingBase entity, boolean isLastClick) {
        String[] stringArray;
        EntityPlayerSP thePlayer = this.getMc().thePlayer;
        if (this.shouldPrioritize()) {
            return;
        }
        if (thePlayer.isBlocking() && !ArraysKt.contains(stringArray = new String[]{"Off", "Fake"}, this.getAutoBlock()) && blockStatus && this.getReleaseBlocking()) {
            KillAura.stopBlocking$default(this, false, 1, null);
            if (!this.getIgnoreTickRule() || Intrinsics.areEqual(this.getAutoBlock(), "Off")) {
                return;
            }
        }
        if (this.shouldDelayClick(MovingObjectPosition.MovingObjectType.ENTITY)) {
            return;
        }
        if (!this.getBlinkAutoBlock() || !BlinkUtils.INSTANCE.isBlinking()) {
            Boolean bl = false;
            boolean it = bl;
            boolean bl2 = false;
            Boolean affectSprint = KeepSprint.INSTANCE.handleEvents() || INSTANCE.getKeepSprint() ? bl : null;
            Intrinsics.checkNotNull(thePlayer);
            EntityPlayerSP $this$attackEntityWithModifiedSprint$iv = thePlayer;
            boolean $i$f$attackEntityWithModifiedSprint = false;
            boolean bl3 = false;
            if (INSTANCE.getSwing()) {
                thePlayer.swingItem();
            }
            MovementUtils.INSTANCE.setAffectSprintOnAttack(affectSprint);
            try {
                PlayerControllerMP playerControllerMP = MinecraftInstance.mc.playerController;
                if (playerControllerMP != null) {
                    playerControllerMP.attackEntity($this$attackEntityWithModifiedSprint$iv, entity);
                }
            }
            catch (Exception any$iv) {
                any$iv.printStackTrace();
            }
            MovementUtils.INSTANCE.setAffectSprintOnAttack(null);
            CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.LEFT);
            if (EnchantmentHelper.getModifierForCreature(thePlayer.getHeldItem(), entity.getCreatureAttribute()) <= 0.0f && this.getFakeSharp()) {
                thePlayer.onEnchantmentCritical(entity);
            }
        }
        if (!ArraysKt.contains(stringArray = new String[]{"Off", "Fake"}, this.getAutoBlock()) && (thePlayer.isBlocking() || this.getCanBlock()) && (!this.getBlinkAutoBlock() && isLastClick || this.getBlinkAutoBlock() && (!blinked || !BlinkUtils.INSTANCE.isBlinking()))) {
            if (Intrinsics.areEqual(this.getAutoBlockTiming(), "Post") || this.getReleaseBlocking() && blockStatus) {
                this.startBlocking(entity, this.getInteractAutoBlock(), false);
            }
        } else if (Intrinsics.areEqual(this.getAutoBlock(), "Fake") && (thePlayer.isBlocking() || this.getCanBlock())) {
            renderBlocking = true;
        }
        CooldownHelper.INSTANCE.resetLastAttackedTicks();
    }

    private final boolean updateRotations(Entity entity) {
        Rotation rotation;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (this.shouldPrioritize()) {
            return false;
        }
        if (!options.getRotationsActive()) {
            return PlayerExtensionKt.getDistanceToEntityBox(player, entity) <= (double)this.getRange();
        }
        Vec3 vec3 = PlayerExtensionKt.getCurrPos(entity).subtract(PlayerExtensionKt.getPrevPos(entity));
        Intrinsics.checkNotNullExpressionValue(vec3, "subtract(...)");
        Vec3 prediction = MathExtensionsKt.times(vec3, (double)2 + (double)this.getPredictEnemyPosition());
        AxisAlignedBB boundingBox = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(entity), prediction);
        Pair<Vec3, Vec3> pair = TuplesKt.to(PlayerExtensionKt.getCurrPos(player), PlayerExtensionKt.getPrevPos(player));
        Vec3 currPos = pair.component1();
        Vec3 oldPos = pair.component2();
        SimulatedPlayer simPlayer = SimulatedPlayer.Companion.fromClientPlayer(RotationUtils.INSTANCE.getModifiedInput());
        Rotation rotation2 = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation2 == null) {
            rotation2 = PlayerExtensionKt.getRotation(player);
        }
        simPlayer.setRotationYaw(rotation2.getYaw());
        Vec3 pos = null;
        pos = currPos;
        int n = this.getPredictClientMovement();
        for (int j = 0; j < n; ++j) {
            int it = j;
            boolean bl = false;
            Vec3 previousPos = simPlayer.getPos();
            simPlayer.tick();
            if (INSTANCE.getPredictOnlyWhenOutOfRange()) {
                PlayerExtensionKt.setPosAndPrevPos$default(player, simPlayer.getPos(), null, null, 6, null);
                double currDist = PlayerExtensionKt.getDistanceToEntityBox(player, entity);
                PlayerExtensionKt.setPosAndPrevPos$default(player, previousPos, null, null, 6, null);
                double prevDist = PlayerExtensionKt.getDistanceToEntityBox(player, entity);
                PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
                pos = simPlayer.getPos();
                if (currDist <= (double)INSTANCE.getRange() && currDist <= prevDist) continue;
            }
            pos = previousPos;
        }
        PlayerExtensionKt.setPosAndPrevPos$default(player, pos, null, null, 6, null);
        String string = this.getRotationMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "legit": {
                Intrinsics.checkNotNull(boundingBox);
                Rotation rotation3 = RotationUtils.toRotation$default(RotationUtils.INSTANCE, MathExtensionsKt.getCenter(boundingBox), true, null, 4, null);
                break;
            }
            case "ncp": {
                Rotation rotation3;
                boolean predict = Math.random() > 0.5;
                Vec3 simulatedTargetPos = new Vec3(entity.posX + (entity.posX - entity.prevPosX) * (double)predict, entity.posY, entity.posZ + (entity.posZ - entity.prevPosZ) * (double)predict);
                Object simulatedPlayerPos = new Vec3(player.posX + player.motionX * (double)predict, player.posY + (player.motionY + 0.17) * (double)predict, player.posZ + player.motionZ * (double)predict);
                double diffX = simulatedTargetPos.xCoord - simulatedPlayerPos.xCoord;
                double diffY = simulatedTargetPos.yCoord + (double)entity.getEyeHeight() - (simulatedPlayerPos.yCoord + (double)player.getEyeHeight());
                double diffZ = simulatedTargetPos.zCoord - simulatedPlayerPos.zCoord;
                float dist = MathHelper.sqrt_double(diffX * diffX + diffZ * diffZ);
                float yaw = (float)(Math.atan2(diffZ, diffX) * 180.0 / Math.PI) - 90.0f;
                float pitch = (float)(-(Math.atan2(diffY, dist) * 180.0 / Math.PI));
                if (Math.random() > 0.1) {
                    rotation3 = new Rotation(yaw, pitch);
                    break;
                }
                rotation3 = new Rotation(yaw + (float)((Math.random() - 0.5) * (double)10), pitch + (float)((Math.random() - 0.5) * (double)3));
                break;
            }
            case "snap": {
                Rotation rotation3;
                if (attackTimer.hasTimePassed(Math.max(0, attackDelay - 50))) {
                    options.setInstant(true);
                    Intrinsics.checkNotNull(boundingBox);
                    rotation3 = RotationUtils.toRotation$default(RotationUtils.INSTANCE, MathExtensionsKt.getCenter(boundingBox), true, null, 4, null);
                    break;
                }
                options.setInstant(false);
                rotation3 = RotationUtils.INSTANCE.getCurrentRotation();
                if (rotation3 != null) break;
                rotation3 = PlayerExtensionKt.getRotation(player);
                break;
            }
            case "smoothliquid": {
                Rotation serverRot;
                double diffAngle;
                Intrinsics.checkNotNull(boundingBox);
                Object simulatedPlayerPos = new String[]{this.getHighestBodyPointToTarget(), this.getLowestBodyPointToTarget()};
                Rotation rotation4 = RotationUtils.INSTANCE.searchCenter(boundingBox, this.getGenerateSpotBasedOnDistance(), this.getOutBorder() && !attackTimer.hasTimePassed(attackDelay / 2), randomization, false, this.getRange() + this.getScanRange(), this.getRange(), this.getThroughWallsRange(), CollectionsKt.listOf(simulatedPlayerPos), this.getHorizontalBodySearchRange());
                if (rotation4 == null) {
                    KillAura $this$updateRotations_u24lambda_u2490 = this;
                    boolean bl = false;
                    PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
                    return false;
                }
                Rotation directRotation = rotation4;
                Rotation rotation5 = RotationUtils.INSTANCE.getCurrentRotation();
                if (rotation5 == null) {
                    rotation5 = RotationUtils.INSTANCE.getServerRotation();
                }
                if ((diffAngle = (double)RotationUtils.INSTANCE.rotationDifference(serverRot = rotation5, directRotation)) < 0.0) {
                    diffAngle = -diffAngle;
                }
                if (diffAngle > 180.0) {
                    diffAngle = 180.0;
                }
                double speed = this.calculateSmoothSpeed(diffAngle);
                Rotation rotation3 = RotationUtils.performAngleChange$default(RotationUtils.INSTANCE, serverRot, directRotation, (float)speed, (float)speed, false, 0.0f, "OnStart", null, false, 0.0f, 0.0f, 0.0f, 3968, null);
                break;
            }
            default: {
                options.setInstant(false);
                Intrinsics.checkNotNull(boundingBox);
                String[] stringArray = new String[]{this.getHighestBodyPointToTarget(), this.getLowestBodyPointToTarget()};
                Rotation rotation3 = rotation = RotationUtils.INSTANCE.searchCenter(boundingBox, this.getGenerateSpotBasedOnDistance(), this.getOutBorder() && !attackTimer.hasTimePassed(attackDelay / 2), randomization, false, this.getRange() + this.getScanRange(), this.getRange(), this.getThroughWallsRange(), CollectionsKt.listOf(stringArray), this.getHorizontalBodySearchRange());
            }
        }
        if (rotation == null) {
            PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
            options.setInstant(false);
            return false;
        }
        RotationUtils.setTargetRotation$default(RotationUtils.INSTANCE, Rotation.fixedSensitivity$default(rotation, 0.0f, 1, null), options, 0, 4, null);
        PlayerExtensionKt.setPosAndPrevPos$default(player, currPos, oldPos, null, 4, null);
        options.setInstant(false);
        return true;
    }

    private final double calculateSmoothSpeed(double diffAngle) {
        return switch (this.getSmoothMode()) {
            case "Custom" -> diffAngle / (double)this.getCustomSmooth();
            case "Line" -> diffAngle / 360.0 * (double)this.getMaxTurnSpeed() + (1.0 - diffAngle / 360.0) * (double)this.getMinTurnSpeed();
            case "Quad" -> Math.pow(diffAngle / 360.0, 2.0) * (double)this.getMaxTurnSpeed() + (1.0 - Math.pow(diffAngle / 360.0, 2.0)) * (double)this.getMinTurnSpeed();
            case "Sine" -> (-Math.cos(diffAngle / 180.0 * Math.PI) * 0.5 + 0.5) * (double)this.getMaxTurnSpeed() + (Math.cos(diffAngle / 360.0 * Math.PI) * 0.5 + 0.5) * (double)this.getMinTurnSpeed();
            case "QuadSine" -> {
                double sineFactor = Math.pow(-Math.cos(diffAngle / 180.0 * Math.PI) * 0.5 + 0.5, 2.0);
                yield sineFactor * (double)this.getMaxTurnSpeed() + (1.0 - sineFactor) * (double)this.getMinTurnSpeed();
            }
            default -> 360.0;
        };
    }

    private final int ticksSinceClick() {
        Pair<MovingObjectPosition, Integer> pair = CollectionsKt.lastOrNull(attackTickTimes);
        return ClientUtils.INSTANCE.getRunTimeTicks() - (pair != null ? ((Number)pair.getSecond()).intValue() : 0);
    }

    /*
     * Unable to fully structure code
     */
    private final void updateHittable() {
        block23: {
            block22: {
                v0 = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(v0, "thePlayer");
                eyes = PlayerExtensionKt.getEyes(v0);
                v1 = RotationUtils.INSTANCE.getCurrentRotation();
                if (v1 == null) {
                    v1 = PlayerExtensionKt.getRotation(this.getMc().thePlayer);
                }
                currentRotation = v1;
                v2 = KillAura.target;
                if (v2 == null) {
                    return;
                }
                target = v2;
                if (this.shouldPrioritize()) {
                    return;
                }
                if (!KillAura.options.getRotationsActive()) {
                    v3 = this.getMc().thePlayer;
                    Intrinsics.checkNotNullExpressionValue(v3, "thePlayer");
                    KillAura.hittable = PlayerExtensionKt.getDistanceToEntityBox(v3, target) <= (double)this.getRange();
                    return;
                }
                chosenEntity = null;
                if (this.getRaycast()) {
                    chosenEntity = RaycastUtils.INSTANCE.raycastEntity(this.getRange(), currentRotation.getYaw(), currentRotation.getPitch(), (Function1<Entity, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, updateHittable$lambda$91(net.minecraft.entity.Entity ), (Lnet/minecraft/entity/Entity;)Ljava/lang/Boolean;)());
                    if (chosenEntity != null && chosenEntity instanceof EntityLivingBase && (NoFriends.INSTANCE.handleEvents() || !(chosenEntity instanceof EntityPlayer) || !PlayerExtensionKt.isClientFriend((EntityPlayer)chosenEntity)) && this.getRaycastIgnored() && !Intrinsics.areEqual(target, chosenEntity)) {
                        KillAura.target = (EntityLivingBase)chosenEntity;
                    }
                    KillAura.hittable = Intrinsics.areEqual(KillAura.target, chosenEntity);
                } else {
                    KillAura.hittable = RotationUtils.INSTANCE.isRotationFaced(target, this.getRange(), currentRotation);
                }
                shouldExcept = new Ref.BooleanRef();
                v4 = chosenEntity;
                if (v4 == null) {
                    v5 = KillAura.target;
                    if (v5 != null) {
                        $this$updateHittable_u24lambda_u2494 = v5;
                        $i$a$-run-KillAura$updateHittable$2 = false;
                        if (ForwardTrack.INSTANCE.handleEvents()) {
                            ForwardTrack.INSTANCE.includeEntityTruePos($this$updateHittable_u24lambda_u2494, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, updateHittable$lambda$94$lambda$93(net.minecraft.entity.EntityLivingBase net.ccbluex.avocado.utils.rotation.Rotation net.minecraft.util.Vec3 kotlin.jvm.internal.Ref$BooleanRef ), ()Lkotlin/Unit;)((EntityLivingBase)$this$updateHittable_u24lambda_u2494, (Rotation)currentRotation, (Vec3)eyes, (Ref.BooleanRef)shouldExcept));
                        }
                        v4 = Unit.INSTANCE;
                    } else {
                        v4 = null;
                    }
                }
                if (!KillAura.hittable || shouldExcept.element) {
                    return;
                }
                v6 = chosenEntity;
                if (v6 == null) {
                    v7 = KillAura.target;
                    if (v7 != null) {
                        v6 = v7;
                    } else {
                        return;
                    }
                }
                if (PlayerExtensionKt.getHitBox(targetToCheck = v6).isVecInside(eyes)) {
                    return;
                }
                checkNormally = new Ref.BooleanRef();
                checkNormally.element = true;
                if (Backtrack.INSTANCE.handleEvents()) {
                    Backtrack.INSTANCE.loopThroughBacktrackData(targetToCheck, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, updateHittable$lambda$97(net.minecraft.entity.Entity net.ccbluex.avocado.utils.rotation.Rotation net.minecraft.util.Vec3 kotlin.jvm.internal.Ref$BooleanRef ), ()Ljava/lang/Boolean;)((Entity)targetToCheck, (Rotation)currentRotation, (Vec3)eyes, (Ref.BooleanRef)checkNormally));
                } else if (ForwardTrack.INSTANCE.handleEvents()) {
                    ForwardTrack.INSTANCE.includeEntityTruePos(targetToCheck, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, updateHittable$lambda$99(net.minecraft.entity.Entity net.ccbluex.avocado.utils.rotation.Rotation net.minecraft.util.Vec3 kotlin.jvm.internal.Ref$BooleanRef ), ()Lkotlin/Unit;)((Entity)targetToCheck, (Rotation)currentRotation, (Vec3)eyes, (Ref.BooleanRef)checkNormally));
                }
                if (!checkNormally.element) {
                    return;
                }
                intercept = PlayerExtensionKt.getHitBox(targetToCheck).calculateIntercept(eyes, MathExtensionsKt.plus(eyes, MathExtensionsKt.times(RotationUtils.INSTANCE.getVectorForRotation(currentRotation), this.getRange())));
                if (intercept == null) break block22;
                v8 = intercept.hitVec;
                Intrinsics.checkNotNullExpressionValue(v8, "hitVec");
                if (RotationUtils.INSTANCE.isVisible(v8)) ** GOTO lbl-1000
                v9 = this.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(v9, "thePlayer");
                if (PlayerExtensionKt.getDistanceToEntityBox(v9, targetToCheck) <= (double)this.getThroughWallsRange()) lbl-1000:
                // 2 sources

                {
                    v10 = true;
                } else {
                    v10 = false;
                }
                break block23;
            }
            v11 = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(v11, "thePlayer");
            v10 = PlayerExtensionKt.getDistanceToEntityBox(v11, targetToCheck) <= (double)this.getThroughWallsRange();
        }
        KillAura.hittable = v10;
    }

    private final void startBlocking(Entity interactEntity, boolean interact, boolean fake) {
        block29: {
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            if (entityPlayerSP == null) {
                return;
            }
            EntityPlayerSP player = entityPlayerSP;
            if (blockStatus && (!this.getUncpAutoBlock() || !this.getBlinkAutoBlock()) || this.shouldPrioritize()) {
                return;
            }
            if (this.getMc().thePlayer.isBlocking()) {
                blockStatus = true;
                renderBlocking = true;
                return;
            }
            if (Intrinsics.areEqual(this.getUnblockMode(), "Empty")) {
                int n = player.inventory.getFirstEmptyStack();
                if (!(0 <= n ? n < 9 : false)) {
                    return;
                }
            }
            if (fake) break block29;
            if (this.getBlockRate() <= 0 || RandomUtils.nextInt$default(RandomUtils.INSTANCE, 0, 100, 1, null) > this.getBlockRate()) {
                return;
            }
            Vec3 hitVec = null;
            if (interact) {
                Vec3 positionEye = PlayerExtensionKt.getEyes(player);
                AxisAlignedBB boundingBox = PlayerExtensionKt.getHitBox(interactEntity);
                Rotation rotation = RotationUtils.INSTANCE.getCurrentRotation();
                if (rotation == null) {
                    rotation = PlayerExtensionKt.getRotation(player);
                }
                Rotation rotation2 = rotation;
                float yaw = rotation2.component1();
                float pitch = rotation2.component2();
                Vec3 vec = RotationUtils.INSTANCE.getVectorForRotation(new Rotation(yaw, pitch));
                Vec3 lookAt = positionEye.add(MathExtensionsKt.times(vec, this.getMaxRange()));
                MovingObjectPosition movingObjectPosition = boundingBox.calculateIntercept(positionEye, lookAt);
                if (movingObjectPosition == null) {
                    return;
                }
                MovingObjectPosition movingObject = movingObjectPosition;
                hitVec = movingObject.hitVec;
                Packet[] packetArray = new Packet[2];
                Vec3 vec3 = hitVec;
                Intrinsics.checkNotNull(vec3);
                Vec3 vec32 = interactEntity.getPositionVector();
                Intrinsics.checkNotNullExpressionValue(vec32, "getPositionVector(...)");
                packetArray[0] = new C02PacketUseEntity(interactEntity, MathExtensionsKt.minus(vec3, vec32));
                packetArray[1] = new C02PacketUseEntity(interactEntity, C02PacketUseEntity.Action.INTERACT);
                PacketUtils.sendPackets$default(packetArray, false, 2, null);
            }
            String string = this.getAutoBlock().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            switch (string) {
                case "vanilla": {
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(player.getHeldItem()), false, 2, null);
                    break;
                }
                case "ncp": {
                    player.setItemInUse(player.getHeldItem(), 72000);
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(player.getHeldItem()), false, 2, null);
                    break;
                }
                case "intave": 
                case "aac": 
                case "interact": 
                case "grim": {
                    PacketUtils.sendPacket$default(new C08PacketPlayerBlockPlacement(player.getHeldItem()), false, 2, null);
                }
            }
            if (this.getSwitchStartBlock()) {
                this.switchToSlot((SilentHotbar.INSTANCE.getCurrentSlot() + 1) % 9);
            }
            blockStatus = true;
        }
        renderBlocking = true;
        CPSCounter.INSTANCE.registerClick(CPSCounter.MouseButton.RIGHT);
    }

    static /* synthetic */ void startBlocking$default(KillAura killAura, Entity entity, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 4) != 0) {
            bl2 = false;
        }
        killAura.startBlocking(entity, bl, bl2);
    }

    private final void stopBlocking(boolean forceStop) {
        block17: {
            block16: {
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return;
                }
                EntityPlayerSP player = entityPlayerSP;
                if (forceStop) break block16;
                if (!blockStatus) break block17;
                String string = this.getUnblockMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                switch (string) {
                    case "stop": {
                        PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
                        break;
                    }
                    case "switch": {
                        this.switchToSlot((SilentHotbar.INSTANCE.getCurrentSlot() + 1) % 9);
                        break;
                    }
                    case "empty": {
                        Integer n = player.inventory.getFirstEmptyStack();
                        int it = ((Number)n).intValue();
                        boolean bl = false;
                        Integer it2 = (0 <= it ? it < 9 : false) ? n : null;
                        boolean bl2 = false;
                        if (it2 == null) {
                            PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
                            break;
                        }
                        INSTANCE.switchToSlot(it2);
                    }
                }
                blockStatus = false;
                break block17;
            }
            if (blockStatus) {
                PacketUtils.sendPacket$default(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN), false, 2, null);
            }
            blockStatus = false;
        }
        renderBlocking = false;
    }

    static /* synthetic */ void stopBlocking$default(KillAura killAura, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        killAura.stopBlocking(bl);
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final boolean shouldDelayClick(MovingObjectPosition.MovingObjectType currentType) {
        if (!this.getUseHitDelay()) {
            return false;
        }
        Pair<MovingObjectPosition, Integer> lastAttack = CollectionsKt.lastOrNull(attackTickTimes);
        return lastAttack != null && lastAttack.getFirst().typeOfHit != currentType && ClientUtils.INSTANCE.getRunTimeTicks() - ((Number)lastAttack.getSecond()).intValue() <= this.getHitDelayTicks();
    }

    /*
     * Unable to fully structure code
     */
    private final void checkIfAimingAtBox(Entity targetToCheck, Rotation currentRotation, Vec3 eyes, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        block4: {
            if (PlayerExtensionKt.getHitBox(targetToCheck).isVecInside(eyes)) {
                onSuccess.invoke();
                return;
            }
            intercept = PlayerExtensionKt.getHitBox(targetToCheck).calculateIntercept(eyes, MathExtensionsKt.plus(eyes, MathExtensionsKt.times(RotationUtils.INSTANCE.getVectorForRotation(currentRotation), this.getRange())));
            if (intercept == null) break block4;
            v0 = intercept.hitVec;
            Intrinsics.checkNotNullExpressionValue(v0, "hitVec");
            if (RotationUtils.INSTANCE.isVisible(v0)) ** GOTO lbl-1000
            v1 = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(v1, "thePlayer");
            if (PlayerExtensionKt.getDistanceToEntityBox(v1, targetToCheck) <= (double)this.getThroughWallsRange()) lbl-1000:
            // 2 sources

            {
                v2 = true;
            } else {
                v2 = KillAura.hittable = false;
            }
            if (KillAura.hittable) {
                onSuccess.invoke();
                return;
            }
        }
        onFail.invoke();
    }

    static /* synthetic */ void checkIfAimingAtBox$default(KillAura killAura, Entity entity, Rotation rotation, Vec3 vec3, Function0 function0, Function0 function02, int n, Object object) {
        if ((n & 0x10) != 0) {
            function02 = KillAura::checkIfAimingAtBox$lambda$103;
        }
        killAura.checkIfAimingAtBox(entity, rotation, vec3, function0, function02);
    }

    private final void switchToSlot(int slot) {
        SilentHotbar.selectSlotSilently$default(SilentHotbar.INSTANCE, this, slot, null, true, false, false, 52, null);
        SilentHotbar.INSTANCE.resetSlot(this, true);
    }

    private final boolean shouldPrioritize() {
        return !this.getOnScaffold() && (Scaffold.INSTANCE.handleEvents() && (Scaffold.INSTANCE.getPlaceRotation() != null || RotationUtils.INSTANCE.getCurrentRotation() != null) || Tower.INSTANCE.handleEvents() && Tower.INSTANCE.isTowering()) ? true : (!this.getOnDestroyBlock() && (Fucker.INSTANCE.handleEvents() && !Fucker.INSTANCE.getNoHit() && Fucker.INSTANCE.getPos() != null && !Fucker.INSTANCE.isOwnBed() || Nuker.INSTANCE.handleEvents()) ? true : this.getActivationSlot() && SilentHotbar.INSTANCE.getCurrentSlot() != this.getPreferredSlot() - 1);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void handleFailedSwings() {
        if (!this.getRenderBoxOnSwingFail()) {
            return;
        }
        AxisAlignedBB box = new AxisAlignedBB(0.0, 0.0, 0.0, 0.05, 0.05, 0.05);
        List<SwingFailData> list = swingFails;
        synchronized (list) {
            boolean bl = false;
            float fadeSeconds = INSTANCE.getRenderBoxFadeSeconds() * (float)1000L;
            ColorSettingsInteger colorSettings = renderBoxColor;
            RenderManager renderManager = INSTANCE.getMc().getRenderManager();
            boolean bl2 = CollectionsKt.removeAll(swingFails, arg_0 -> KillAura.handleFailedSwings$lambda$105$lambda$104(fadeSeconds, box, renderManager, colorSettings, arg_0));
        }
    }

    private final void drawAimPointBox() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP player = entityPlayerSP;
        EntityLivingBase entityLivingBase = target;
        if (entityLivingBase == null) {
            return;
        }
        EntityLivingBase target = entityLivingBase;
        if (!this.getRenderAimPointBox()) {
            return;
        }
        double f = this.getAimPointBoxSize();
        AxisAlignedBB box = new AxisAlignedBB(0.0, 0.0, 0.0, f, f, f);
        RenderManager renderManager = this.getMc().getRenderManager();
        Backtrack.INSTANCE.runWithSimulatedPosition(player, PlayerExtensionKt.interpolatedPosition$default(player, PlayerExtensionKt.getPrevPos(player), null, 2, null), () -> KillAura.drawAimPointBox$lambda$107(target, player, box, renderManager));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean getCancelRun() {
        boolean $i$f$getCancelRun = false;
        if (this.getMc().thePlayer.isSpectator()) return true;
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        if (!this.isAlive(entityPlayerSP)) return true;
        if (!Intrinsics.areEqual(this.getNoConsumeAttack(), "NoRotation")) return false;
        if (!ItemUtils.INSTANCE.isConsumingItem()) return false;
        return true;
    }

    private final boolean isAlive(EntityLivingBase entity) {
        return entity.isEntityAlive() && entity.getHealth() > 0.0f;
    }

    private final boolean getCanBlock() {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP player = entityPlayerSP;
        if (target != null) {
            ItemStack itemStack = player.getHeldItem();
            if ((itemStack != null ? itemStack.getItem() : null) instanceof ItemSword) {
                if (this.getSmartAutoBlock()) {
                    Object object;
                    Object object2;
                    if (PlayerExtensionKt.isMoving(player) && this.getForceBlock()) {
                        return false;
                    }
                    if (this.getCheckWeapon() && !(((object2 = target) != null && (object2 = ((EntityLivingBase)object2).getHeldItem()) != null ? ((ItemStack)object2).getItem() : null) instanceof ItemSword) && !(((object = target) != null && (object = ((EntityLivingBase)object).getHeldItem()) != null ? ((ItemStack)object).getItem() : null) instanceof ItemAxe)) {
                        return false;
                    }
                    if (player.hurtTime > this.getMaxOwnHurtTime()) {
                        return false;
                    }
                    Vec3 vec3 = MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox(player));
                    EntityLivingBase entityLivingBase = target;
                    Intrinsics.checkNotNull(entityLivingBase);
                    Rotation rotationToPlayer = RotationUtils.INSTANCE.toRotation(vec3, true, entityLivingBase);
                    EntityLivingBase entityLivingBase2 = target;
                    Intrinsics.checkNotNull(entityLivingBase2);
                    if (RotationUtils.INSTANCE.rotationDifference(rotationToPlayer, PlayerExtensionKt.getRotation(entityLivingBase2)) > this.getMaxDirectionDiff()) {
                        return false;
                    }
                    EntityLivingBase entityLivingBase3 = target;
                    Intrinsics.checkNotNull(entityLivingBase3);
                    if (entityLivingBase3.swingProgressInt > this.getMaxSwingProgress()) {
                        return false;
                    }
                    EntityLivingBase entityLivingBase4 = target;
                    Intrinsics.checkNotNull(entityLivingBase4);
                    if (PlayerExtensionKt.getDistanceToEntityBox(entityLivingBase4, player) > (double)this.getBlockRange()) {
                        return false;
                    }
                }
                Entity entity = player;
                EntityLivingBase entityLivingBase = target;
                Intrinsics.checkNotNull(entityLivingBase);
                return !(PlayerExtensionKt.getDistanceToEntityBox(entity, entityLivingBase) > (double)this.getBlockMaxRange());
            }
        }
        return false;
    }

    private final float getMaxRange() {
        return Math.max(this.getRange() + this.getScanRange(), this.getThroughWallsRange());
    }

    private final float getRange(Entity entity) {
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        return (PlayerExtensionKt.getDistanceToEntityBox(entityPlayerSP, entity) >= (double)this.getThroughWallsRange() ? this.getRange() + this.getScanRange() : this.getThroughWallsRange()) - (this.getMc().thePlayer.isSprinting() ? this.getRangeSprintReduction() : 0.0f);
    }

    @Override
    @NotNull
    public String getTag() {
        return this.getTargetMode();
    }

    public final boolean isBlockingChestAura() {
        return this.handleEvents() && target != null;
    }

    private static final boolean simulateDoubleClicking_delegate$lambda$0() {
        return !INSTANCE.getSimulateCooldown();
    }

    private static final boolean cps_delegate$lambda$1() {
        return !INSTANCE.getSimulateCooldown();
    }

    private static final Unit cps_delegate$lambda$2(IntRange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        attackDelay = TimeUtils.INSTANCE.randomClickDelay(it.getFirst(), it.getLast());
        return Unit.INSTANCE;
    }

    private static final boolean hurtTime_delegate$lambda$3() {
        return !INSTANCE.getSimulateCooldown();
    }

    private static final boolean preferredSlot_delegate$lambda$4() {
        return INSTANCE.getActivationSlot();
    }

    private static final Unit range_delegate$lambda$5(float it) {
        INSTANCE.setBlockRange(RangesKt.coerceAtMost(INSTANCE.getBlockRange(), it));
        return Unit.INSTANCE;
    }

    private static final boolean limitedMultiTargets_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getTargetMode(), "Multi");
    }

    private static final boolean maxSwitchFOV_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getTargetMode(), "Switch");
    }

    private static final boolean switchDelay_delegate$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getTargetMode(), "Switch");
    }

    private static final boolean autoBlockTiming_delegate$lambda$9() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean releaseBlocking_delegate$lambda$10() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean blockMaxRange_delegate$lambda$11() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean unblockMode_delegate$lambda$12() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock()) && INSTANCE.getReleaseBlocking();
    }

    private static final boolean forceBlockRender_delegate$lambda$13() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock()) && INSTANCE.getReleaseBlocking();
    }

    private static final boolean ignoreTickRule_delegate$lambda$14() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock()) && INSTANCE.getReleaseBlocking();
    }

    private static final boolean blockRate_delegate$lambda$15() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock()) && INSTANCE.getReleaseBlocking();
    }

    private static final boolean uncpAutoBlock_delegate$lambda$16() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock()) && !INSTANCE.getReleaseBlocking();
    }

    private static final boolean switchStartBlock_delegate$lambda$17() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean interactAutoBlock_delegate$lambda$18() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean blinkAutoBlock_delegate$lambda$19() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean blinkBlockTicks_delegate$lambda$20() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock()) && INSTANCE.getBlinkAutoBlock();
    }

    private static final boolean smartAutoBlock_delegate$lambda$21() {
        String[] stringArray = new String[]{"Off", "Fake"};
        return !ArraysKt.contains(stringArray, INSTANCE.getAutoBlock());
    }

    private static final boolean forceBlock_delegate$lambda$22() {
        return INSTANCE.getSmartAutoBlock();
    }

    private static final boolean checkWeapon_delegate$lambda$23() {
        return INSTANCE.getSmartAutoBlock();
    }

    private static final boolean blockRange_delegate$lambda$24() {
        return INSTANCE.getSmartAutoBlock();
    }

    private static final float blockRange_delegate$lambda$25(float f, float f2) {
        return RangesKt.coerceAtMost(f2, INSTANCE.getRange());
    }

    private static final boolean maxOwnHurtTime_delegate$lambda$26() {
        return INSTANCE.getSmartAutoBlock();
    }

    private static final boolean maxDirectionDiff_delegate$lambda$27() {
        return INSTANCE.getSmartAutoBlock();
    }

    private static final boolean maxSwingProgress_delegate$lambda$28() {
        return INSTANCE.getSmartAutoBlock();
    }

    private static final boolean smoothMode_delegate$lambda$29() {
        return Intrinsics.areEqual(INSTANCE.getRotationMode(), "SmoothLiquid");
    }

    private static final boolean customSmooth_delegate$lambda$30() {
        return Intrinsics.areEqual(INSTANCE.getSmoothMode(), "Custom") && Intrinsics.areEqual(INSTANCE.getRotationMode(), "SmoothLiquid");
    }

    private static final boolean maxTurnSpeed_delegate$lambda$31() {
        return Intrinsics.areEqual(INSTANCE.getRotationMode(), "SmoothLiquid");
    }

    private static final boolean minTurnSpeed_delegate$lambda$32() {
        return Intrinsics.areEqual(INSTANCE.getRotationMode(), "SmoothLiquid");
    }

    private static final boolean raycastValue$lambda$33() {
        return options.getRotationsActive();
    }

    private static final boolean raycastIgnored_delegate$lambda$34() {
        return raycastValue.isActive() && options.getRotationsActive();
    }

    private static final boolean livingRaycast_delegate$lambda$35() {
        return raycastValue.isActive() && options.getRotationsActive();
    }

    private static final boolean hitDelayTicks_delegate$lambda$36() {
        return INSTANCE.getUseHitDelay();
    }

    private static final boolean cpsMultiplier_delegate$lambda$37() {
        return INSTANCE.getGenerateClicksBasedOnDist();
    }

    private static final boolean distanceFactor_delegate$lambda$38() {
        return INSTANCE.getGenerateClicksBasedOnDist();
    }

    private static final boolean generateSpotBasedOnDistance_delegate$lambda$39() {
        return options.getRotationsActive();
    }

    private static final boolean randomization$lambda$40() {
        return options.getRotationsActive();
    }

    private static final boolean outBorder_delegate$lambda$41() {
        return options.getRotationsActive();
    }

    private static final boolean highestBodyPointToTargetValue$lambda$42() {
        return options.getRotationsActive();
    }

    private static final String highestBodyPointToTargetValue$lambda$43(String string, String string2) {
        Intrinsics.checkNotNullParameter(string, "<unused var>");
        Intrinsics.checkNotNullParameter(string2, "new");
        RotationUtils.BodyPoint newPoint = RotationUtils.BodyPoint.Companion.fromString(string2);
        RotationUtils.BodyPoint lowestPoint = RotationUtils.BodyPoint.Companion.fromString(INSTANCE.getLowestBodyPointToTarget());
        RotationUtils.BodyPoint coercedPoint = RotationUtils.INSTANCE.coerceBodyPoint(newPoint, lowestPoint, RotationUtils.BodyPoint.HEAD);
        return coercedPoint.getDisplayName();
    }

    private static final boolean lowestBodyPointToTargetValue$lambda$44() {
        return options.getRotationsActive();
    }

    private static final String lowestBodyPointToTargetValue$lambda$45(String string, String string2) {
        Intrinsics.checkNotNullParameter(string, "<unused var>");
        Intrinsics.checkNotNullParameter(string2, "new");
        RotationUtils.BodyPoint newPoint = RotationUtils.BodyPoint.Companion.fromString(string2);
        RotationUtils.BodyPoint highestPoint = RotationUtils.BodyPoint.Companion.fromString(INSTANCE.getHighestBodyPointToTarget());
        RotationUtils.BodyPoint coercedPoint = RotationUtils.INSTANCE.coerceBodyPoint(newPoint, RotationUtils.BodyPoint.FEET, highestPoint);
        return coercedPoint.getDisplayName();
    }

    private static final boolean horizontalBodySearchRange_delegate$lambda$46() {
        return options.getRotationsActive();
    }

    private static final boolean predictOnlyWhenOutOfRange_delegate$lambda$47() {
        return INSTANCE.getPredictClientMovement() != 0;
    }

    private static final boolean forceFirstHit_delegate$lambda$48() {
        return !INSTANCE.getRespectMissCooldown() && !INSTANCE.getUseHitDelay();
    }

    private static final boolean failSwing_delegate$lambda$49() {
        return INSTANCE.getSwing() && options.getRotationsActive();
    }

    private static final boolean respectMissCooldown_delegate$lambda$50() {
        return INSTANCE.getSwing() && INSTANCE.getFailSwing() && options.getRotationsActive();
    }

    private static final boolean swingOnlyInAir_delegate$lambda$51() {
        return INSTANCE.getSwing() && INSTANCE.getFailSwing() && options.getRotationsActive();
    }

    private static final boolean maxRotationDifferenceToSwing_delegate$lambda$52() {
        return INSTANCE.getSwing() && INSTANCE.getFailSwing() && options.getRotationsActive();
    }

    private static final boolean swingWhenTicksLate$lambda$53() {
        return INSTANCE.getSwing() && INSTANCE.getFailSwing() && !(INSTANCE.getMaxRotationDifferenceToSwing() == 180.0f) && options.getRotationsActive();
    }

    private static final boolean ticksLateToSwing_delegate$lambda$54() {
        return INSTANCE.getSwing() && INSTANCE.getFailSwing() && swingWhenTicksLate.isActive() && options.getRotationsActive();
    }

    private static final boolean renderBoxOnSwingFail_delegate$lambda$55() {
        return INSTANCE.getFailSwing();
    }

    private static final boolean renderBoxColor$lambda$56() {
        return INSTANCE.getRenderBoxOnSwingFail();
    }

    private static final boolean renderBoxFadeSeconds_delegate$lambda$57() {
        return INSTANCE.getRenderBoxOnSwingFail();
    }

    private static final boolean simulateClosingInventory_delegate$lambda$58() {
        return !INSTANCE.getNoInventoryAttack();
    }

    private static final boolean noInventoryDelay_delegate$lambda$59() {
        return INSTANCE.getNoInventoryAttack();
    }

    private static final boolean aimPointBoxColor_delegate$lambda$60() {
        return INSTANCE.getRenderAimPointBox();
    }

    private static final boolean aimPointBoxSize_delegate$lambda$61() {
        return INSTANCE.getRenderAimPointBox();
    }

    private static final boolean circleStartColor_delegate$lambda$62() {
        return Intrinsics.areEqual(INSTANCE.getMark(), "Circle");
    }

    private static final boolean circleEndColor_delegate$lambda$63() {
        return Intrinsics.areEqual(INSTANCE.getMark(), "Circle");
    }

    private static final boolean fillInnerCircle_delegate$lambda$64() {
        return Intrinsics.areEqual(INSTANCE.getMark(), "Circle");
    }

    private static final boolean withHeight_delegate$lambda$65() {
        return Intrinsics.areEqual(INSTANCE.getMark(), "Circle");
    }

    private static final boolean animateHeight_delegate$lambda$66() {
        return INSTANCE.getWithHeight();
    }

    private static final boolean heightRange_delegate$lambda$67() {
        return INSTANCE.getWithHeight();
    }

    private static final boolean extraWidth_delegate$lambda$68() {
        return Intrinsics.areEqual(INSTANCE.getMark(), "Circle");
    }

    private static final boolean animateCircleY_delegate$lambda$69() {
        return INSTANCE.getFillInnerCircle() || INSTANCE.getWithHeight();
    }

    private static final boolean circleYRange_delegate$lambda$70() {
        return INSTANCE.getAnimateCircleY();
    }

    private static final boolean duration_delegate$lambda$71() {
        return INSTANCE.getAnimateCircleY() || INSTANCE.getAnimateHeight();
    }

    private static final boolean boxOutline_delegate$lambda$72() {
        return Intrinsics.areEqual(INSTANCE.getMark(), "Box");
    }

    private static final Unit onRotationUpdate$lambda$74(RotationUpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.update();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onWorld$lambda$76(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        attackTickTimes.clear();
        if (INSTANCE.getBlinkAutoBlock() && BlinkUtils.INSTANCE.isBlinking()) {
            BlinkUtils.INSTANCE.unblink();
        }
        List<SwingFailData> list = swingFails;
        synchronized (list) {
            boolean bl = false;
            swingFails.clear();
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onTick$lambda$78(GameTickEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        v0 = KillAura.INSTANCE.getMc().thePlayer;
        if (v0 == null) {
            return Unit.INSTANCE;
        }
        player = v0;
        if (KillAura.blockStatus) {
            v1 = player.getHeldItem();
            if (!((v1 != null ? v1.getItem() : null) instanceof ItemSword)) {
                KillAura.blockStatus = false;
                KillAura.renderBlocking = false;
                return Unit.INSTANCE;
            }
        }
        if (KillAura.INSTANCE.shouldPrioritize()) {
            KillAura.target = null;
            KillAura.renderBlocking = false;
            return Unit.INSTANCE;
        }
        if (KillAura.INSTANCE.getClickOnly() && !KillAura.INSTANCE.getMc().gameSettings.keyBindAttack.isKeyDown()) {
            KillAura.clicks = 0;
            return Unit.INSTANCE;
        }
        if (KillAura.INSTANCE.getReleaseBlocking()) {
            if (KillAura.blockStatus) {
                KillAura.stopBlocking$default(KillAura.INSTANCE, false, 1, null);
                if (!KillAura.INSTANCE.getIgnoreTickRule()) {
                    KillAura.clicks = 0;
                    return Unit.INSTANCE;
                }
            }
        }
        this_$iv = KillAura.INSTANCE;
        $i$f$getCancelRun = false;
        if (this_$iv.getMc().thePlayer.isSpectator()) ** GOTO lbl-1000
        v2 = this_$iv.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(v2, "thePlayer");
        if (!this_$iv.isAlive(v2) || Intrinsics.areEqual(this_$iv.getNoConsumeAttack(), "NoRotation") && ItemUtils.INSTANCE.isConsumingItem()) lbl-1000:
        // 2 sources

        {
            v3 = true;
        } else {
            v3 = false;
        }
        if (v3) {
            KillAura.target = null;
            KillAura.hittable = false;
            KillAura.INSTANCE.stopBlocking(true);
            return Unit.INSTANCE;
        }
        if (KillAura.INSTANCE.getNoInventoryAttack() && (KillAura.INSTANCE.getMc().currentScreen instanceof GuiContainer || System.currentTimeMillis() - KillAura.containerOpen < (long)KillAura.INSTANCE.getNoInventoryDelay())) {
            KillAura.target = null;
            KillAura.hittable = false;
            if (KillAura.INSTANCE.getMc().currentScreen instanceof GuiContainer) {
                KillAura.containerOpen = System.currentTimeMillis();
            }
            return Unit.INSTANCE;
        }
        if (KillAura.INSTANCE.getSimulateCooldown() && CooldownHelper.INSTANCE.getAttackCooldownProgress() < 1.0) {
            return Unit.INSTANCE;
        }
        if (KillAura.target == null && !KillAura.blockStopInDead) {
            KillAura.blockStopInDead = true;
            KillAura.stopBlocking$default(KillAura.INSTANCE, false, 1, null);
            return Unit.INSTANCE;
        }
        if (KillAura.INSTANCE.getBlinkAutoBlock()) {
            this_$iv = player.ticksExisted % (KillAura.INSTANCE.getBlinkBlockTicks() + 1);
            if (this_$iv == 0) {
                if (KillAura.blockStatus && !KillAura.blinked && !BlinkUtils.INSTANCE.isBlinking()) {
                    KillAura.blinked = true;
                }
            } else if (this_$iv == 1) {
                if (KillAura.blockStatus && KillAura.blinked && BlinkUtils.INSTANCE.isBlinking()) {
                    KillAura.stopBlocking$default(KillAura.INSTANCE, false, 1, null);
                }
            } else if (this_$iv == KillAura.INSTANCE.getBlinkBlockTicks()) {
                if (!KillAura.blockStatus && KillAura.blinked && BlinkUtils.INSTANCE.isBlinking()) {
                    BlinkUtils.INSTANCE.unblink();
                    KillAura.blinked = false;
                    v4 = KillAura.target;
                    Intrinsics.checkNotNull(v4);
                    KillAura.INSTANCE.startBlocking(v4, KillAura.INSTANCE.getInteractAutoBlock(), Intrinsics.areEqual(KillAura.INSTANCE.getAutoBlock(), "Fake"));
                }
            }
        }
        if (KillAura.target != null) {
            v5 = player;
            v6 = KillAura.target;
            Intrinsics.checkNotNull(v6);
            if (PlayerExtensionKt.getDistanceToEntityBox(v5, v6) > (double)KillAura.INSTANCE.getBlockMaxRange()) {
                if (KillAura.blockStatus) {
                    KillAura.INSTANCE.stopBlocking(true);
                    return Unit.INSTANCE;
                }
            }
            if (!ArraysKt.contains(this_$iv = new String[]{"Off", "Fake"}, KillAura.INSTANCE.getAutoBlock())) {
                if (Intrinsics.areEqual(KillAura.INSTANCE.getAutoBlockTiming(), "Pre")) {
                    if (!KillAura.blockStatus) {
                        v7 = KillAura.target;
                        Intrinsics.checkNotNull(v7);
                        KillAura.INSTANCE.startBlocking(v7, KillAura.INSTANCE.getInteractAutoBlock(), false);
                    }
                }
                if (!KillAura.INSTANCE.getReleaseBlocking()) {
                    KillAura.renderBlocking = true;
                }
            }
            KillAura.INSTANCE.updateHittable();
            v8 = extraClicks = KillAura.INSTANCE.getSimulateDoubleClicking() != false && KillAura.INSTANCE.getSimulateCooldown() == false ? RandomUtils.INSTANCE.nextInt(-1, 1) : 0;
            if (KillAura.INSTANCE.getGenerateClicksBasedOnDist()) {
                v9 = player;
                v10 = KillAura.target;
                Intrinsics.checkNotNull(v10);
                distance = PlayerExtensionKt.getDistanceToEntityBox(v9, v10);
                v11 = MathKt.roundToInt(distance / (double)MathExtensionsKt.random(KillAura.INSTANCE.getDistanceFactor()) * (double)RangesKt.random(KillAura.INSTANCE.getCpsMultiplier(), (Random)Random.Default));
            } else {
                v11 = 0;
            }
            generatedClicks = v11;
            maxClicks = 0;
            maxClicks = KillAura.clicks + extraClicks + generatedClicks;
            prevHittable = KillAura.hittable;
            if (!prevHittable && KillAura.hittable && maxClicks == 0 && KillAura.INSTANCE.getForceFirstHit()) {
                var6_9 = maxClicks;
                maxClicks = var6_9 + 1;
            }
            var6_9 = maxClicks;
            for (var7_10 = 0; var7_10 < var6_9; ++var7_10) {
                it = var7_10;
                $i$a$-repeat-KillAura$onTick$1$1 = false;
                wasBlocking = KillAura.blockStatus;
                KillAura.INSTANCE.runAttack(it == 0, it + 1 == maxClicks);
                var11_14 = KillAura.clicks;
                KillAura.clicks = var11_14 + -1;
                if (!wasBlocking) continue;
                if (KillAura.blockStatus || (!KillAura.INSTANCE.getReleaseBlocking() || KillAura.INSTANCE.getIgnoreTickRule()) && !Intrinsics.areEqual(KillAura.INSTANCE.getAutoBlock(), "Off")) continue;
                return Unit.INSTANCE;
            }
        } else {
            KillAura.renderBlocking = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit onRender3D$lambda$81(Render3DEvent it) {
        block25: {
            Intrinsics.checkNotNullParameter(it, "it");
            KillAura.INSTANCE.handleFailedSwings();
            KillAura.INSTANCE.drawAimPointBox();
            this_$iv = KillAura.INSTANCE;
            $i$f$getCancelRun = false;
            if (this_$iv.getMc().thePlayer.isSpectator()) ** GOTO lbl-1000
            v0 = this_$iv.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(v0, "thePlayer");
            if (!this_$iv.isAlive(v0) || Intrinsics.areEqual(this_$iv.getNoConsumeAttack(), "NoRotation") && ItemUtils.INSTANCE.isConsumingItem()) lbl-1000:
            // 2 sources

            {
                v1 = true;
            } else {
                v1 = false;
            }
            if (v1) {
                KillAura.target = null;
                KillAura.hittable = false;
                return Unit.INSTANCE;
            }
            if (KillAura.INSTANCE.getNoInventoryAttack() && (KillAura.INSTANCE.getMc().currentScreen instanceof GuiContainer || System.currentTimeMillis() - KillAura.containerOpen < (long)KillAura.INSTANCE.getNoInventoryDelay())) {
                KillAura.target = null;
                KillAura.hittable = false;
                if (KillAura.INSTANCE.getMc().currentScreen instanceof GuiContainer) {
                    KillAura.containerOpen = System.currentTimeMillis();
                }
                return Unit.INSTANCE;
            }
            if (KillAura.target == null) {
                return Unit.INSTANCE;
            }
            if (KillAura.attackTimer.hasTimePassed(KillAura.attackDelay)) {
                if (KillAura.INSTANCE.getCps().getLast() > 0) {
                    this_$iv = KillAura.clicks;
                    KillAura.clicks = this_$iv + 1;
                }
                KillAura.attackTimer.reset();
                KillAura.attackDelay = TimeUtils.INSTANCE.randomClickDelay(KillAura.INSTANCE.getCps().getFirst(), KillAura.INSTANCE.getCps().getLast());
            }
            v2 = hittableColor = KillAura.hittable != false ? new Color(37, 126, 255, 70) : new Color(255, 0, 0, 70);
            if (Intrinsics.areEqual(KillAura.INSTANCE.getTargetMode(), "Multi")) break block25;
            v3 = KillAura.INSTANCE.getMark().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(v3, "toLowerCase(...)");
            var2_4 = v3;
            tmp = -1;
            switch (var2_4.hashCode()) {
                case 97739: {
                    if (var2_4.equals("box")) {
                        tmp = 1;
                    }
                    break;
                }
                case 3387192: {
                    if (var2_4.equals("none")) {
                        tmp = 2;
                    }
                    break;
                }
                case -1360216880: {
                    if (var2_4.equals("circle")) {
                        tmp = 3;
                    }
                    break;
                }
                case 1874684019: {
                    if (var2_4.equals("platform")) {
                        tmp = 4;
                    }
                    break;
                }
            }
            switch (tmp) {
                case 2: {
                    return Unit.INSTANCE;
                }
                case 4: {
                    v4 = KillAura.target;
                    Intrinsics.checkNotNull(v4);
                    RenderUtils.INSTANCE.drawPlatform(v4, hittableColor);
                    break;
                }
                case 1: {
                    v5 = KillAura.target;
                    Intrinsics.checkNotNull(v5);
                    RenderUtils.INSTANCE.drawEntityBox(v5, hittableColor, KillAura.INSTANCE.getBoxOutline());
                    break;
                }
                case 3: {
                    v6 = KillAura.target;
                    Intrinsics.checkNotNull(v6);
                    var5_6 = var4_5 = KillAura.INSTANCE.getHeightRange();
                    var9_8 = KillAura.INSTANCE.getDuration() * 1000.0f;
                    var8_9 = v6;
                    var7_10 = RenderUtils.INSTANCE;
                    $i$a$-takeIf-KillAura$onRender3D$1$1 = false;
                    var10_12 = KillAura.INSTANCE.getAnimateHeight();
                    v7 = var10_12 != false ? var4_5 : null;
                    if (v7 == null) {
                        v7 = RangesKt.rangeTo(((Number)KillAura.INSTANCE.getHeightRange().getEndInclusive()).floatValue(), ((Number)KillAura.INSTANCE.getHeightRange().getEndInclusive()).floatValue());
                    }
                    var3_14 = KillAura.INSTANCE.getCircleYRange();
                    var4_5 = var3_14;
                    var13_15 = KillAura.INSTANCE.getWithHeight();
                    var12_16 = KillAura.INSTANCE.getFillInnerCircle();
                    var11_17 = KillAura.INSTANCE.getExtraWidth();
                    var10_13 = v7;
                    $i$a$-takeIf-KillAura$onRender3D$1$2 = false;
                    var14_18 = KillAura.INSTANCE.getAnimateCircleY();
                    var7_10.drawCircle(var8_9, var9_8, var10_13, var11_17, var12_16, var13_15, var14_18 != false ? var3_14 : null, KillAura.INSTANCE.getCircleStartColor().getRGB(), KillAura.INSTANCE.getCircleEndColor().getRGB());
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final void runAttack$lambda$84$lambda$83(boolean $manipulateInventory) {
        INSTANCE.getMc().sendClickBlockToController(false);
        clicks = 0;
        if ($manipulateInventory) {
            InventoryUtils.INSTANCE.setServerOpenInventory(true);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit runAttack$lambda$84(boolean $manipulateInventory, boolean $isFirstClick, boolean $isLastClick, EntityLivingBase $currentTarget, EntityPlayerSP $player, Rotation $rotation, MovingObjectPosition it) {
        boolean isAnyClientGuiActive;
        boolean shouldEnterBlockBreakProgress;
        Object object;
        Intrinsics.checkNotNullParameter(it, "it");
        if (INSTANCE.getSwingOnlyInAir()) {
            MovingObjectPosition.MovingObjectType movingObjectType = it.typeOfHit;
            Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
            if (!MovingObjectExtensionKt.isMiss(movingObjectType)) {
                return Unit.INSTANCE;
            }
        }
        if (INSTANCE.getRespectMissCooldown() && INSTANCE.ticksSinceClick() <= 1) {
            MovingObjectPosition.MovingObjectType movingObjectType = it.typeOfHit;
            Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
            if (MovingObjectExtensionKt.isMiss(movingObjectType)) {
                return Unit.INSTANCE;
            }
        }
        MovingObjectPosition.MovingObjectType movingObjectType = it.typeOfHit;
        Intrinsics.checkNotNullExpressionValue((Object)movingObjectType, "typeOfHit");
        boolean bl = !INSTANCE.shouldDelayClick(movingObjectType) || ((object = CollectionsKt.lastOrNull(attackTickTimes)) != null && (object = ((Pair)object).getFirst()) != null ? ((MovingObjectPosition)object).typeOfHit : null) == MovingObjectPosition.MovingObjectType.BLOCK ? true : (shouldEnterBlockBreakProgress = false);
        if (shouldEnterBlockBreakProgress && $manipulateInventory && $isFirstClick) {
            InventoryUtils.INSTANCE.setServerOpenInventory(false);
        }
        int prevCooldown = KillAura.INSTANCE.getMc().leftClickCounter;
        Object object2 = KillAura.INSTANCE.getMc().currentScreen;
        boolean bl2 = object2 != null && (object2 = object2.getClass()) != null && (object2 = ((Class)object2).getPackage()) != null && (object2 = ((Package)object2).getName()) != null ? StringsKt.contains((CharSequence)object2, "Avocado", true) : (isAnyClientGuiActive = false);
        if (isAnyClientGuiActive) {
            KillAura.INSTANCE.getMc().leftClickCounter = 0;
        }
        MovingObjectPosition.MovingObjectType movingObjectType2 = it.typeOfHit;
        Intrinsics.checkNotNullExpressionValue((Object)movingObjectType2, "typeOfHit");
        if (!INSTANCE.shouldDelayClick(movingObjectType2)) {
            ((Collection)attackTickTimes).add(TuplesKt.to(it, ClientUtils.INSTANCE.getRunTimeTicks()));
            MovingObjectPosition.MovingObjectType movingObjectType3 = it.typeOfHit;
            Intrinsics.checkNotNullExpressionValue((Object)movingObjectType3, "typeOfHit");
            if (MovingObjectExtensionKt.isEntity(movingObjectType3)) {
                Entity entity = it.entityHit;
                if (entity instanceof EntityLivingBase && EntityUtils.INSTANCE.isSelected(entity, true)) {
                    INSTANCE.attackEntity((EntityLivingBase)entity, $isLastClick);
                } else {
                    ((Collection)attackTickTimes).remove(TuplesKt.to(it, ClientUtils.INSTANCE.getRunTimeTicks()));
                }
            } else {
                INSTANCE.getMc().clickMouse();
                if (INSTANCE.getRenderBoxOnSwingFail()) {
                    List<SwingFailData> list = swingFails;
                    synchronized (list) {
                        boolean bl3 = false;
                        double centerDistance = MathExtensionsKt.minus(MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox($currentTarget)), PlayerExtensionKt.getEyes($player)).lengthVector();
                        Vec3 spot = MathExtensionsKt.plus(PlayerExtensionKt.getEyes($player), MathExtensionsKt.times(RotationUtils.INSTANCE.getVectorForRotation($rotation), centerDistance));
                        ((Collection)swingFails).add(new SwingFailData(spot, System.currentTimeMillis()));
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (shouldEnterBlockBreakProgress && $isLastClick) {
            INSTANCE.getMc().sendClickBlockToController(true);
            TickedActions.nextTick$default(TickedActions.INSTANCE, INSTANCE, 0, false, () -> KillAura.runAttack$lambda$84$lambda$83($manipulateInventory), 3, null);
        }
        if (isAnyClientGuiActive) {
            KillAura.INSTANCE.getMc().leftClickCounter = prevCooldown;
        }
        return Unit.INSTANCE;
    }

    private static final double updateTarget$lambda$85(EntityPlayerSP $thePlayer, Entity $entity) {
        return PlayerExtensionKt.getDistanceToEntityBox($thePlayer, $entity);
    }

    private static final boolean updateTarget$lambda$86(Ref.ObjectRef $bestTarget) {
        return INSTANCE.updateRotations((Entity)$bestTarget.element);
    }

    private static final boolean updateHittable$lambda$91(Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return !INSTANCE.getLivingRaycast() || entity instanceof EntityLivingBase && !(entity instanceof EntityArmorStand);
    }

    private static final Unit updateHittable$lambda$94$lambda$93$lambda$92(Ref.BooleanRef $shouldExcept) {
        hittable = true;
        $shouldExcept.element = true;
        return Unit.INSTANCE;
    }

    private static final Unit updateHittable$lambda$94$lambda$93(EntityLivingBase $this_run, Rotation $currentRotation, Vec3 $eyes, Ref.BooleanRef $shouldExcept) {
        KillAura.checkIfAimingAtBox$default(INSTANCE, $this_run, $currentRotation, $eyes, () -> KillAura.updateHittable$lambda$94$lambda$93$lambda$92($shouldExcept), null, 16, null);
        return Unit.INSTANCE;
    }

    private static final Unit updateHittable$lambda$97$lambda$95(Ref.BooleanRef $checkNormally, Ref.BooleanRef $result) {
        $checkNormally.element = false;
        $result.element = true;
        return Unit.INSTANCE;
    }

    private static final Unit updateHittable$lambda$97$lambda$96(Ref.BooleanRef $result) {
        $result.element = false;
        return Unit.INSTANCE;
    }

    private static final boolean updateHittable$lambda$97(Entity $targetToCheck, Rotation $currentRotation, Vec3 $eyes, Ref.BooleanRef $checkNormally) {
        Ref.BooleanRef result2 = new Ref.BooleanRef();
        INSTANCE.checkIfAimingAtBox($targetToCheck, $currentRotation, $eyes, () -> KillAura.updateHittable$lambda$97$lambda$95($checkNormally, result2), () -> KillAura.updateHittable$lambda$97$lambda$96(result2));
        return result2.element;
    }

    private static final Unit updateHittable$lambda$99$lambda$98(Ref.BooleanRef $checkNormally) {
        $checkNormally.element = false;
        return Unit.INSTANCE;
    }

    private static final Unit updateHittable$lambda$99(Entity $targetToCheck, Rotation $currentRotation, Vec3 $eyes, Ref.BooleanRef $checkNormally) {
        KillAura.checkIfAimingAtBox$default(INSTANCE, $targetToCheck, $currentRotation, $eyes, () -> KillAura.updateHittable$lambda$99$lambda$98($checkNormally), null, 16, null);
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$102(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        EntityPlayerSP entityPlayerSP = KillAura.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP player = entityPlayerSP;
        Packet<?> packet = event2.getPacket();
        if (Intrinsics.areEqual(INSTANCE.getAutoBlock(), "Off") || !INSTANCE.getBlinkAutoBlock() || !blinked) {
            return Unit.INSTANCE;
        }
        if (player.isDead || player.ticksExisted < 20) {
            BlinkUtils.INSTANCE.unblink();
            return Unit.INSTANCE;
        }
        if (Blink.INSTANCE.blinkingSend() || Blink.INSTANCE.blinkingReceive()) {
            BlinkUtils.INSTANCE.unblink();
            return Unit.INSTANCE;
        }
        BlinkUtils.blink$default(BlinkUtils.INSTANCE, packet, event2, null, null, 12, null);
        return Unit.INSTANCE;
    }

    private static final Unit checkIfAimingAtBox$lambda$103() {
        return Unit.INSTANCE;
    }

    private static final boolean handleFailedSwings$lambda$105$lambda$104(float $fadeSeconds, AxisAlignedBB $box, RenderManager $renderManager, ColorSettingsInteger $colorSettings, SwingFailData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long timestamp = System.currentTimeMillis() - it.getStartTime();
        float transparency = MathExtensionsKt.lerpWith(RangesKt.rangeTo(0.0f, 255.0f), (Number)Float.valueOf(1.0f - RangesKt.coerceAtMost((float)timestamp / $fadeSeconds, 1.0f)));
        Vec3 vec3 = it.getVec3();
        Intrinsics.checkNotNull($renderManager);
        AxisAlignedBB offsetBox = MathExtensionsKt.offset($box, MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos($renderManager)));
        Intrinsics.checkNotNull(offsetBox);
        RenderUtils.INSTANCE.drawAxisAlignedBB(offsetBox, $colorSettings.color(MathKt.roundToInt(transparency)));
        return (float)timestamp > $fadeSeconds;
    }

    private static final Unit drawAimPointBox$lambda$107$lambda$106(EntityPlayerSP $player, EntityLivingBase $target, AxisAlignedBB $box, RenderManager $renderManager) {
        Vec3 vec3 = PlayerExtensionKt.getEyes($player);
        Rotation rotation = RotationUtils.INSTANCE.getServerRotation();
        Rotation rotation2 = RotationUtils.INSTANCE.getCurrentRotation();
        if (rotation2 == null) {
            rotation2 = PlayerExtensionKt.getRotation($player);
        }
        Vec3 rotationVec = MathExtensionsKt.plus(vec3, MathExtensionsKt.times(RotationUtils.INSTANCE.getVectorForRotation(MathExtensionsKt.lerpWith(rotation, rotation2, Float.valueOf(KillAura.INSTANCE.getMc().timer.renderPartialTicks))), RangesKt.coerceAtMost(PlayerExtensionKt.getDistanceToEntityBox($player, $target), (double)INSTANCE.getRange())));
        Intrinsics.checkNotNull($renderManager);
        AxisAlignedBB offSetBox = MathExtensionsKt.offset($box, MathExtensionsKt.minus(rotationVec, MathExtensionsKt.getRenderPos($renderManager)));
        Intrinsics.checkNotNull(offSetBox);
        RenderUtils.INSTANCE.drawAxisAlignedBB(offSetBox, INSTANCE.getAimPointBoxColor());
        return Unit.INSTANCE;
    }

    private static final Unit drawAimPointBox$lambda$107(EntityLivingBase $target, EntityPlayerSP $player, AxisAlignedBB $box, RenderManager $renderManager) {
        return Backtrack.INSTANCE.runWithSimulatedPosition($target, PlayerExtensionKt.interpolatedPosition$default($target, PlayerExtensionKt.getPrevPos($target), null, 2, null), () -> KillAura.drawAimPointBox$lambda$107$lambda$106($player, $target, $box, $renderManager));
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(KillAura.class, "simulateCooldown", "getSimulateCooldown()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "simulateDoubleClicking", "getSimulateDoubleClicking()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "cps", "getCps()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "hurtTime", "getHurtTime()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "activationSlot", "getActivationSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "preferredSlot", "getPreferredSlot()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "clickOnly", "getClickOnly()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "scanRange", "getScanRange()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "throughWallsRange", "getThroughWallsRange()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "rangeSprintReduction", "getRangeSprintReduction()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "priority", "getPriority()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "targetMode", "getTargetMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "limitedMultiTargets", "getLimitedMultiTargets()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "maxSwitchFOV", "getMaxSwitchFOV()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "switchDelay", "getSwitchDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "keepSprint", "getKeepSprint()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "autoF5", "getAutoF5()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "onScaffold", "getOnScaffold()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "onDestroyBlock", "getOnDestroyBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "autoBlock", "getAutoBlock()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "autoBlockTiming", "getAutoBlockTiming()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "releaseBlocking", "getReleaseBlocking()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "blockMaxRange", "getBlockMaxRange()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "unblockMode", "getUnblockMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "forceBlockRender", "getForceBlockRender()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "ignoreTickRule", "getIgnoreTickRule()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "blockRate", "getBlockRate()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "uncpAutoBlock", "getUncpAutoBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "switchStartBlock", "getSwitchStartBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "interactAutoBlock", "getInteractAutoBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "blinkAutoBlock", "getBlinkAutoBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "blinkBlockTicks", "getBlinkBlockTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "smartAutoBlock", "getSmartAutoBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "forceBlock", "getForceBlock()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "checkWeapon", "getCheckWeapon()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(KillAura.class, "blockRange", "getBlockRange()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "maxOwnHurtTime", "getMaxOwnHurtTime()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "maxDirectionDiff", "getMaxDirectionDiff()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "maxSwingProgress", "getMaxSwingProgress()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "rotationMode", "getRotationMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "smoothMode", "getSmoothMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "customSmooth", "getCustomSmooth()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "maxTurnSpeed", "getMaxTurnSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "minTurnSpeed", "getMinTurnSpeed()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "raycast", "getRaycast()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "raycastIgnored", "getRaycastIgnored()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "livingRaycast", "getLivingRaycast()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "useHitDelay", "getUseHitDelay()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "hitDelayTicks", "getHitDelayTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "generateClicksBasedOnDist", "getGenerateClicksBasedOnDist()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "cpsMultiplier", "getCpsMultiplier()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "distanceFactor", "getDistanceFactor()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "generateSpotBasedOnDistance", "getGenerateSpotBasedOnDistance()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "outBorder", "getOutBorder()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "highestBodyPointToTarget", "getHighestBodyPointToTarget()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "lowestBodyPointToTarget", "getLowestBodyPointToTarget()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "horizontalBodySearchRange", "getHorizontalBodySearchRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "fov", "getFov()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "predictClientMovement", "getPredictClientMovement()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "predictOnlyWhenOutOfRange", "getPredictOnlyWhenOutOfRange()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "predictEnemyPosition", "getPredictEnemyPosition()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "forceFirstHit", "getForceFirstHit()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "failSwing", "getFailSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "respectMissCooldown", "getRespectMissCooldown()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "swingOnlyInAir", "getSwingOnlyInAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "maxRotationDifferenceToSwing", "getMaxRotationDifferenceToSwing()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "ticksLateToSwing", "getTicksLateToSwing()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "renderBoxOnSwingFail", "getRenderBoxOnSwingFail()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "renderBoxFadeSeconds", "getRenderBoxFadeSeconds()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "simulateClosingInventory", "getSimulateClosingInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "noInventoryAttack", "getNoInventoryAttack()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "noInventoryDelay", "getNoInventoryDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "noConsumeAttack", "getNoConsumeAttack()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "mark", "getMark()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "fakeSharp", "getFakeSharp()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "renderAimPointBox", "getRenderAimPointBox()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "aimPointBoxColor", "getAimPointBoxColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "aimPointBoxSize", "getAimPointBoxSize()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "circleStartColor", "getCircleStartColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "circleEndColor", "getCircleEndColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "fillInnerCircle", "getFillInnerCircle()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "withHeight", "getWithHeight()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "animateHeight", "getAnimateHeight()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "heightRange", "getHeightRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "extraWidth", "getExtraWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "animateCircleY", "getAnimateCircleY()Z", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "circleYRange", "getCircleYRange()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "duration", "getDuration()F", 0)), Reflection.property1(new PropertyReference1Impl(KillAura.class, "boxOutline", "getBoxOutline()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new KillAura();
        simulateCooldown$delegate = Configurable.boolean$default(INSTANCE, "SimulateCooldown", false, null, 4, null);
        simulateDoubleClicking$delegate = INSTANCE.boolean("SimulateDoubleClicking", false, KillAura::simulateDoubleClicking_delegate$lambda$0);
        cps$delegate = Configurable.intRange$default(INSTANCE, "CPS", new IntRange(5, 8), new IntRange(1, 50), null, KillAura::cps_delegate$lambda$1, 8, null).onChanged(KillAura::cps_delegate$lambda$2);
        hurtTime$delegate = Configurable.int$default(INSTANCE, "HurtTime", 10, new IntRange(0, 10), null, KillAura::hurtTime_delegate$lambda$3, 8, null);
        activationSlot$delegate = Configurable.boolean$default(INSTANCE, "ActivationSlot", false, null, 4, null);
        preferredSlot$delegate = Configurable.int$default(INSTANCE, "PreferredSlot", 1, new IntRange(1, 9), null, KillAura::preferredSlot_delegate$lambda$4, 8, null);
        clickOnly$delegate = Configurable.boolean$default(INSTANCE, "ClickOnly", false, null, 4, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 3.7f, RangesKt.rangeTo(1.0f, 8.0f), null, null, 24, null).onChanged(KillAura::range_delegate$lambda$5);
        scanRange$delegate = Configurable.float$default(INSTANCE, "ScanRange", 2.0f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, null);
        throughWallsRange$delegate = Configurable.float$default(INSTANCE, "ThroughWallsRange", 3.0f, RangesKt.rangeTo(0.0f, 8.0f), null, null, 24, null);
        rangeSprintReduction$delegate = Configurable.float$default(INSTANCE, "RangeSprintReduction", 0.0f, RangesKt.rangeTo(0.0f, 0.4f), null, null, 24, null);
        object = new String[]{"Health", "Distance", "Direction", "LivingTime", "Armor", "HurtResistance", "HurtTime", "HealthAbsorption", "RegenAmplifier", "OnLadder", "InLiquid", "InWeb"};
        priority$delegate = Configurable.choices$default(INSTANCE, "Priority", (String[])object, "Distance", null, 8, null);
        object = new String[]{"Single", "Switch", "Multi"};
        targetMode$delegate = Configurable.choices$default(INSTANCE, "TargetMode", (String[])object, "Switch", null, 8, null);
        limitedMultiTargets$delegate = Configurable.int$default(INSTANCE, "LimitedMultiTargets", 0, new IntRange(0, 50), null, KillAura::limitedMultiTargets_delegate$lambda$6, 8, null);
        maxSwitchFOV$delegate = Configurable.float$default(INSTANCE, "MaxSwitchFOV", 90.0f, RangesKt.rangeTo(30.0f, 180.0f), null, KillAura::maxSwitchFOV_delegate$lambda$7, 8, null);
        switchDelay$delegate = Configurable.int$default(INSTANCE, "SwitchDelay", 15, new IntRange(1, 1000), null, KillAura::switchDelay_delegate$lambda$8, 8, null);
        swing$delegate = Configurable.boolean$default(INSTANCE, "Swing", true, null, 4, null);
        keepSprint$delegate = Configurable.boolean$default(INSTANCE, "KeepSprint", true, null, 4, null);
        autoF5$delegate = Configurable.boolean$default(INSTANCE, "AutoF5", false, null, 4, null);
        onScaffold$delegate = Configurable.boolean$default(INSTANCE, "OnScaffold", false, null, 4, null);
        onDestroyBlock$delegate = Configurable.boolean$default(INSTANCE, "OnDestroyBlock", false, null, 4, null);
        object = new String[]{"Off", "Vanilla", "NCP", "AAC", "Interact", "Grim", "Intave", "Fake"};
        autoBlock$delegate = Configurable.choices$default(INSTANCE, "AutoBlock", (String[])object, "Vanilla", null, 8, null);
        object = new String[]{"Pre", "Post"};
        autoBlockTiming$delegate = INSTANCE.choices("AutoBlockTiming", (String[])object, "Pre", KillAura::autoBlockTiming_delegate$lambda$9);
        releaseBlocking$delegate = INSTANCE.boolean("ReleaseBlocking", true, KillAura::releaseBlocking_delegate$lambda$10);
        blockMaxRange$delegate = Configurable.float$default(INSTANCE, "BlockMaxRange", 3.0f, RangesKt.rangeTo(0.0f, 8.0f), null, KillAura::blockMaxRange_delegate$lambda$11, 8, null);
        object = new String[]{"Stop", "Switch", "Empty"};
        unblockMode$delegate = INSTANCE.choices("UnblockMode", (String[])object, "Stop", KillAura::unblockMode_delegate$lambda$12);
        forceBlockRender$delegate = INSTANCE.boolean("ForceBlockRender", true, KillAura::forceBlockRender_delegate$lambda$13);
        ignoreTickRule$delegate = INSTANCE.boolean("IgnoreTickRule", false, KillAura::ignoreTickRule_delegate$lambda$14);
        blockRate$delegate = Configurable.int$default(INSTANCE, "BlockRate", 100, new IntRange(1, 100), null, KillAura::blockRate_delegate$lambda$15, 8, null);
        uncpAutoBlock$delegate = INSTANCE.boolean("UpdatedNCPAutoBlock", false, KillAura::uncpAutoBlock_delegate$lambda$16);
        switchStartBlock$delegate = INSTANCE.boolean("SwitchStartBlock", false, KillAura::switchStartBlock_delegate$lambda$17);
        interactAutoBlock$delegate = INSTANCE.boolean("InteractAutoBlock", true, KillAura::interactAutoBlock_delegate$lambda$18);
        blinkAutoBlock$delegate = INSTANCE.boolean("BlinkAutoBlock", false, KillAura::blinkAutoBlock_delegate$lambda$19);
        blinkBlockTicks$delegate = Configurable.int$default(INSTANCE, "BlinkBlockTicks", 3, new IntRange(2, 5), null, KillAura::blinkBlockTicks_delegate$lambda$20, 8, null);
        smartAutoBlock$delegate = INSTANCE.boolean("SmartAutoBlock", false, KillAura::smartAutoBlock_delegate$lambda$21);
        forceBlock$delegate = INSTANCE.boolean("ForceBlockWhenStill", true, KillAura::forceBlock_delegate$lambda$22);
        checkWeapon$delegate = INSTANCE.boolean("CheckEnemyWeapon", true, KillAura::checkWeapon_delegate$lambda$23);
        blockRange$delegate = Configurable.float$default(INSTANCE, "BlockRange", INSTANCE.getRange(), RangesKt.rangeTo(1.0f, 8.0f), null, KillAura::blockRange_delegate$lambda$24, 8, null).onChange(KillAura::blockRange_delegate$lambda$25);
        maxOwnHurtTime$delegate = Configurable.int$default(INSTANCE, "MaxOwnHurtTime", 3, new IntRange(0, 10), null, KillAura::maxOwnHurtTime_delegate$lambda$26, 8, null);
        maxDirectionDiff$delegate = Configurable.float$default(INSTANCE, "MaxOpponentDirectionDiff", 60.0f, RangesKt.rangeTo(30.0f, 180.0f), null, KillAura::maxDirectionDiff_delegate$lambda$27, 8, null);
        maxSwingProgress$delegate = Configurable.int$default(INSTANCE, "MaxOpponentSwingProgress", 1, new IntRange(0, 5), null, KillAura::maxSwingProgress_delegate$lambda$28, 8, null);
        object = new String[]{"Default", "Legit", "NCP", "Snap", "SmoothLiquid"};
        rotationMode$delegate = Configurable.choices$default(INSTANCE, "RotationMode", (String[])object, "Default", null, 8, null);
        object = new String[]{"Custom", "Line", "Quad", "Sine", "QuadSine"};
        smoothMode$delegate = INSTANCE.choices("LiquidSmoothMode", (String[])object, "Custom", KillAura::smoothMode_delegate$lambda$29);
        customSmooth$delegate = Configurable.float$default(INSTANCE, "CustomSmooth", 2.0f, RangesKt.rangeTo(1.0f, 10.0f), null, KillAura::customSmooth_delegate$lambda$30, 8, null);
        maxTurnSpeed$delegate = Configurable.float$default(INSTANCE, "MaxTurnSpeed", 180.0f, RangesKt.rangeTo(1.0f, 360.0f), null, KillAura::maxTurnSpeed_delegate$lambda$31, 8, null);
        minTurnSpeed$delegate = Configurable.float$default(INSTANCE, "MinTurnSpeed", 180.0f, RangesKt.rangeTo(1.0f, 360.0f), null, KillAura::minTurnSpeed_delegate$lambda$32, 8, null);
        options = new RotationSettings(INSTANCE, null, null, 6, null).withoutKeepRotation();
        raycastValue = INSTANCE.boolean("RayCast", true, KillAura::raycastValue$lambda$33);
        raycastIgnored$delegate = INSTANCE.boolean("RayCastIgnored", false, KillAura::raycastIgnored_delegate$lambda$34);
        livingRaycast$delegate = INSTANCE.boolean("LivingRayCast", true, KillAura::livingRaycast_delegate$lambda$35);
        useHitDelay$delegate = Configurable.boolean$default(INSTANCE, "UseHitDelay", false, null, 4, null);
        hitDelayTicks$delegate = Configurable.int$default(INSTANCE, "HitDelayTicks", 1, new IntRange(1, 5), null, KillAura::hitDelayTicks_delegate$lambda$36, 8, null);
        generateClicksBasedOnDist$delegate = Configurable.boolean$default(INSTANCE, "GenerateClicksBasedOnDistance", false, null, 4, null);
        cpsMultiplier$delegate = Configurable.intRange$default(INSTANCE, "CPS-Multiplier", new IntRange(1, 2), new IntRange(1, 10), null, KillAura::cpsMultiplier_delegate$lambda$37, 8, null);
        distanceFactor$delegate = Configurable.floatRange$default(INSTANCE, "DistanceFactor", RangesKt.rangeTo(5.0f, 10.0f), RangesKt.rangeTo(1.0f, 10.0f), null, KillAura::distanceFactor_delegate$lambda$38, 8, null);
        generateSpotBasedOnDistance$delegate = INSTANCE.boolean("GenerateSpotBasedOnDistance", false, KillAura::generateSpotBasedOnDistance_delegate$lambda$39);
        randomization = new RandomizationSettings(INSTANCE, KillAura::randomization$lambda$40);
        outBorder$delegate = INSTANCE.boolean("OutBorder", false, KillAura::outBorder_delegate$lambda$41);
        object = new String[]{"Head", "Body", "Feet"};
        highestBodyPointToTargetValue = INSTANCE.choices("HighestBodyPointToTarget", (String[])object, "Head", KillAura::highestBodyPointToTargetValue$lambda$42).onChange(KillAura::highestBodyPointToTargetValue$lambda$43);
        object = new String[]{"Head", "Body", "Feet"};
        lowestBodyPointToTargetValue = INSTANCE.choices("LowestBodyPointToTarget", (String[])object, "Feet", KillAura::lowestBodyPointToTargetValue$lambda$44).onChange(KillAura::lowestBodyPointToTargetValue$lambda$45);
        horizontalBodySearchRange$delegate = Configurable.floatRange$default(INSTANCE, "HorizontalBodySearchRange", RangesKt.rangeTo(0.0f, 1.0f), RangesKt.rangeTo(0.0f, 1.0f), null, KillAura::horizontalBodySearchRange_delegate$lambda$46, 8, null);
        fov$delegate = Configurable.float$default(INSTANCE, "FOV", 180.0f, RangesKt.rangeTo(0.0f, 180.0f), null, null, 24, null);
        predictClientMovement$delegate = Configurable.int$default(INSTANCE, "PredictClientMovement", 2, new IntRange(0, 5), null, null, 24, null);
        predictOnlyWhenOutOfRange$delegate = INSTANCE.boolean("PredictOnlyWhenOutOfRange", false, KillAura::predictOnlyWhenOutOfRange_delegate$lambda$47);
        predictEnemyPosition$delegate = Configurable.float$default(INSTANCE, "PredictEnemyPosition", 1.5f, RangesKt.rangeTo(-1.0f, 2.0f), null, null, 24, null);
        forceFirstHit$delegate = INSTANCE.boolean("ForceFirstHit", false, KillAura::forceFirstHit_delegate$lambda$48);
        failSwing$delegate = INSTANCE.boolean("FailSwing", true, KillAura::failSwing_delegate$lambda$49);
        respectMissCooldown$delegate = INSTANCE.boolean("RespectMissCooldown", false, KillAura::respectMissCooldown_delegate$lambda$50);
        swingOnlyInAir$delegate = INSTANCE.boolean("SwingOnlyInAir", true, KillAura::swingOnlyInAir_delegate$lambda$51);
        maxRotationDifferenceToSwing$delegate = Configurable.float$default(INSTANCE, "MaxRotationDifferenceToSwing", 180.0f, RangesKt.rangeTo(0.0f, 180.0f), null, KillAura::maxRotationDifferenceToSwing_delegate$lambda$52, 8, null);
        swingWhenTicksLate = INSTANCE.boolean("SwingWhenTicksLate", false, KillAura::swingWhenTicksLate$lambda$53);
        ticksLateToSwing$delegate = Configurable.int$default(INSTANCE, "TicksLateToSwing", 4, new IntRange(0, 20), null, KillAura::ticksLateToSwing_delegate$lambda$54, 8, null);
        renderBoxOnSwingFail$delegate = INSTANCE.boolean("RenderBoxOnSwingFail", false, KillAura::renderBoxOnSwingFail_delegate$lambda$55);
        ColorSettingsInteger colorSettingsInteger = new ColorSettingsInteger(INSTANCE, "RenderBoxColor", null, false, KillAura::renderBoxColor$lambda$56, 12, null);
        Color color = Color.CYAN;
        Intrinsics.checkNotNullExpressionValue(color, "CYAN");
        renderBoxColor = colorSettingsInteger.with(color);
        renderBoxFadeSeconds$delegate = Configurable.float$default(INSTANCE, "RenderBoxFadeSeconds", 1.0f, RangesKt.rangeTo(0.0f, 5.0f), null, KillAura::renderBoxFadeSeconds_delegate$lambda$57, 8, null);
        simulateClosingInventory$delegate = INSTANCE.boolean("SimulateClosingInventory", false, KillAura::simulateClosingInventory_delegate$lambda$58);
        noInventoryAttack$delegate = Configurable.boolean$default(INSTANCE, "NoInvAttack", false, null, 4, null);
        noInventoryDelay$delegate = Configurable.int$default(INSTANCE, "NoInvDelay", 200, new IntRange(0, 500), null, KillAura::noInventoryDelay_delegate$lambda$59, 8, null);
        object = new String[]{"Off", "NoHits", "NoRotation"};
        noConsumeAttack$delegate = Configurable.choices$default(INSTANCE, "NoConsumeAttack", (String[])object, "Off", null, 8, null).subjective();
        object = new String[]{"None", "Platform", "Box", "Circle"};
        mark$delegate = Configurable.choices$default(INSTANCE, "Mark", (String[])object, "Circle", null, 8, null).subjective();
        fakeSharp$delegate = Configurable.boolean$default(INSTANCE, "FakeSharp", true, null, 4, null).subjective();
        renderAimPointBox$delegate = Configurable.boolean$default(INSTANCE, "RenderAimPointBox", false, null, 4, null).subjective();
        Configurable configurable = INSTANCE;
        Color color2 = Color.CYAN;
        Intrinsics.checkNotNullExpressionValue(color2, "CYAN");
        aimPointBoxColor$delegate = Configurable.color$default(configurable, "AimPointBoxColor", color2, false, KillAura::aimPointBoxColor_delegate$lambda$60, 4, null).subjective();
        aimPointBoxSize$delegate = Configurable.float$default(INSTANCE, "AimPointBoxSize", 0.1f, RangesKt.rangeTo(0.0f, 0.2f), null, KillAura::aimPointBoxSize_delegate$lambda$61, 8, null).subjective();
        circleStartColor$delegate = Configurable.color$default((Configurable)INSTANCE, "CircleStartColor", new Color(0, 255, 170), false, KillAura::circleStartColor_delegate$lambda$62, 4, null).subjective();
        circleEndColor$delegate = Configurable.color$default((Configurable)INSTANCE, "CircleEndColor", ColorUtils.INSTANCE.withAlpha(new Color(0, 200, 255), 0), false, KillAura::circleEndColor_delegate$lambda$63, 4, null).subjective();
        fillInnerCircle$delegate = INSTANCE.boolean("FillInnerCircle", false, KillAura::fillInnerCircle_delegate$lambda$64).subjective();
        withHeight$delegate = INSTANCE.boolean("WithHeight", true, KillAura::withHeight_delegate$lambda$65).subjective();
        animateHeight$delegate = INSTANCE.boolean("AnimateHeight", false, KillAura::animateHeight_delegate$lambda$66).subjective();
        heightRange$delegate = Configurable.floatRange$default(INSTANCE, "HeightRange", RangesKt.rangeTo(0.0f, 0.4f), RangesKt.rangeTo(-2.0f, 2.0f), null, KillAura::heightRange_delegate$lambda$67, 8, null).subjective();
        extraWidth$delegate = Configurable.float$default(INSTANCE, "ExtraWidth", 0.0f, RangesKt.rangeTo(0.0f, 2.0f), null, KillAura::extraWidth_delegate$lambda$68, 8, null).subjective();
        animateCircleY$delegate = INSTANCE.boolean("AnimateCircleY", true, KillAura::animateCircleY_delegate$lambda$69).subjective();
        circleYRange$delegate = Configurable.floatRange$default(INSTANCE, "CircleYRange", RangesKt.rangeTo(0.0f, 0.5f), RangesKt.rangeTo(0.0f, 2.0f), null, KillAura::circleYRange_delegate$lambda$70, 8, null).subjective();
        duration$delegate = INSTANCE.float("Duration", 1.5f, RangesKt.rangeTo(0.5f, 3.0f), "Seconds", KillAura::duration_delegate$lambda$71).subjective();
        boxOutline$delegate = INSTANCE.boolean("Outline", true, KillAura::boxOutline_delegate$lambda$72).subjective();
        prevTargetEntities = new ArrayList();
        attackTimer = new MSTimer();
        attackTickTimes = new ArrayList();
        containerOpen = -1L;
        switchTimer = new MSTimer();
        swingFails = new ArrayList();
        object = INSTANCE;
        Function1<Event, Unit> action$iv = KillAura::onRotationUpdate$lambda$74;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(RotationUpdateEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRotationUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = KillAura::onWorld$lambda$76;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        priority$iv = 2;
        action$iv = KillAura::onTick$lambda$78;
        always$iv = false;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameTickEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onTick = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = KillAura::onRender3D$lambda$81;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = KillAura::onPacket$lambda$102;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<RotationUpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

