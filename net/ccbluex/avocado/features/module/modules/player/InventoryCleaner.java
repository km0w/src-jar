/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.player;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.DelayKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.AutoArmor;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleaner;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleanerKt;
import net.ccbluex.avocado.utils.block.BlockUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.inventory.ArmorComparator;
import net.ccbluex.avocado.utils.inventory.ArmorComparatorKt;
import net.ccbluex.avocado.utils.inventory.InventoryManager;
import net.ccbluex.avocado.utils.inventory.InventoryUtils;
import net.ccbluex.avocado.utils.inventory.ItemUtilsKt;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBed;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBoat;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemMinecart;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u00a4\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010q\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010rJ\u000e\u0010(\u001a\u00020sH\u0086@\u00a2\u0006\u0002\u0010rJ\u000e\u0010+\u001a\u00020sH\u0086@\u00a2\u0006\u0002\u0010rJ\u000e\u0010t\u001a\u00020sH\u0086@\u00a2\u0006\u0002\u0010rJ\u000e\u0010u\u001a\u00020sH\u0086@\u00a2\u0006\u0002\u0010rJ:\u0010v\u001a\u00020s2\u0006\u0010w\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u00142\u0006\u0010y\u001a\u00020\u00142\b\b\u0002\u0010z\u001a\u00020\u00052\b\b\u0002\u0010{\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010|J,\u0010}\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u00142\t\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u00012\u000b\b\u0002\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0003\u0010\u0082\u0001JX\u0010\u0083\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u001a\b\u0002\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00012\t\b\u0002\u0010\u008b\u0001\u001a\u00020\u00052\t\b\u0002\u0010\u008c\u0001\u001a\u00020\u0005JD\u0010\u008d\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u001a\b\u0002\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u0001H\u0002J\u0015\u0010\u008e\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002JD\u0010\u008f\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u001a\b\u0002\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u0001H\u0002JT\u0010\u0090\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u0018\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00012\u0007\u0010\u0091\u0001\u001a\u00020\u00052\u0007\u0010\u008c\u0001\u001a\u00020\u0005H\u0002JT\u0010\u0092\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u0018\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00012\u0007\u0010\u0091\u0001\u001a\u00020\u00052\u0007\u0010\u008c\u0001\u001a\u00020\u0005H\u0002JT\u0010\u0093\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u0018\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00012\u0007\u0010\u0091\u0001\u001a\u00020\u00052\u0007\u0010\u008c\u0001\u001a\u00020\u0005H\u0002JB\u0010\u0094\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u0018\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u0001H\u0002J\\\u0010\u0095\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u00012\u001a\b\u0002\u0010\u0088\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u0089\u00012\u0016\u0010\u0096\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u0001H\u0002J\u0015\u0010\u0099\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J%\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00142\b\u0010\u009b\u0001\u001a\u00030\u0085\u00012\b\u0010\u009c\u0001\u001a\u00030\u0085\u0001H\u0002\u00a2\u0006\u0003\u0010\u009d\u0001J\u0015\u0010\u009e\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J&\u0010\u009f\u0001\u001a\u00020\u00052\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0011\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0085\u00010\u0087\u0001J\u001d\u0010\u00a0\u0001\u001a\u00020e2\b\u0010\u00a1\u0001\u001a\u00030\u00a2\u00012\b\u0010\u00a3\u0001\u001a\u00030\u00a2\u0001H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0016R\u001b\u0010\"\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0016R\u001b\u0010%\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0016R\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u00101\u001a\u0004\b/\u0010\u0007R\u001b\u00102\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u00101\u001a\u0004\b3\u0010\u0007R\u001b\u00105\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b7\u0010\u0018\u001a\u0004\b6\u0010\u0016R\u001b\u00108\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b:\u00101\u001a\u0004\b9\u0010\u0007R\u001b\u0010;\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b=\u0010\u0018\u001a\u0004\b<\u0010\u0016R\u001b\u0010>\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u0010\u0018\u001a\u0004\b?\u0010\u0016R\u001b\u0010A\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bC\u00101\u001a\u0004\bB\u0010\u0007R\u001b\u0010D\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bF\u00101\u001a\u0004\bE\u0010\u0007R\u001b\u0010G\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u00101\u001a\u0004\bH\u0010\u0007R\u001b\u0010J\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bL\u00101\u001a\u0004\bK\u0010\u0007R\u001b\u0010M\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u0010\t\u001a\u0004\bN\u0010\u0007R\u001b\u0010P\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bR\u0010\t\u001a\u0004\bQ\u0010\u0007R\u001b\u0010S\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bU\u0010\t\u001a\u0004\bT\u0010\u0007R\u001b\u0010V\u001a\u00020W8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bZ\u0010\t\u001a\u0004\bX\u0010YR\u001b\u0010[\u001a\u00020\u00148FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b]\u0010\t\u001a\u0004\b\\\u0010\u0016R\u001b\u0010^\u001a\u00020W8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b`\u0010\t\u001a\u0004\b_\u0010YR\u001b\u0010a\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\bc\u0010\t\u001a\u0004\bb\u0010\u0007R\u000e\u0010d\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010n\u001a\b\u0012\u0004\u0012\u00020e0oX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010p\u00a8\u0006\u00a5\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/InventoryCleaner;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "drop", "", "getDrop", "()Z", "drop$delegate", "Lnet/ccbluex/avocado/config/Value;", "sort", "getSort", "sort$delegate", "delay", "Lkotlin/ranges/IntRange;", "getDelay", "()Lkotlin/ranges/IntRange;", "delay$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "minItemAge", "", "getMinItemAge", "()I", "minItemAge$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "limitStackCounts", "getLimitStackCounts", "limitStackCounts$delegate", "maxBlockStacks", "getMaxBlockStacks", "maxBlockStacks$delegate", "maxFoodStacks", "getMaxFoodStacks", "maxFoodStacks$delegate", "maxThrowableStacks", "getMaxThrowableStacks", "maxThrowableStacks$delegate", "maxFishingRodStacks", "getMaxFishingRodStacks", "maxFishingRodStacks$delegate", "mergeStacks", "getMergeStacks", "mergeStacks$delegate", "repairEquipment", "getRepairEquipment", "repairEquipment$delegate", "invOpen", "getInvOpen", "invOpen$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "simulateInventory", "getSimulateInventory", "simulateInventory$delegate", "postInventoryCloseDelay", "getPostInventoryCloseDelay", "postInventoryCloseDelay$delegate", "autoClose", "getAutoClose", "autoClose$delegate", "startDelay", "getStartDelay", "startDelay$delegate", "closeDelay", "getCloseDelay", "closeDelay$delegate", "noMove", "getNoMove", "noMove$delegate", "noMoveAir", "getNoMoveAir", "noMoveAir$delegate", "noMoveGround", "getNoMoveGround", "noMoveGround$delegate", "randomSlot", "getRandomSlot", "randomSlot$delegate", "ignoreVehicles", "getIgnoreVehicles", "ignoreVehicles$delegate", "onlyGoodPotions", "getOnlyGoodPotions", "onlyGoodPotions$delegate", "highlightSlot", "getHighlightSlot", "highlightSlot$delegate", "backgroundColor", "Ljava/awt/Color;", "getBackgroundColor", "()Ljava/awt/Color;", "backgroundColor$delegate", "borderStrength", "getBorderStrength", "borderStrength$delegate", "borderColor", "getBorderColor", "borderColor$delegate", "highlightUseful", "getHighlightUseful", "highlightUseful$delegate", "slot1Value", "Lnet/ccbluex/avocado/config/ListValue;", "slot2Value", "slot3Value", "slot4Value", "slot5Value", "slot6Value", "slot7Value", "slot8Value", "slot9Value", "SORTING_VALUES", "", "[Lnet/ccbluex/avocado/config/ListValue;", "shouldOperate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sortHotbar", "dropGarbage", "click", "slot", "button", "mode", "allowDuplicates", "coerceTo", "(IIIZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canBeSortedTo", "index", "item", "Lnet/minecraft/item/Item;", "stacksSize", "(ILnet/minecraft/item/Item;Ljava/lang/Integer;)Z", "isStackUseful", "stack", "Lnet/minecraft/item/ItemStack;", "stacks", "", "entityStacksMap", "", "Lnet/minecraft/entity/item/EntityItem;", "noLimits", "strictlyBest", "isUsefulEquipment", "isUsefulPotion", "isUsefulLighter", "isUsefulFood", "ignoreLimits", "isUsefulBlock", "isUsefulThrowable", "isUsefulBucket", "hasBestParameters", "parameters", "Lkotlin/Function1;", "", "isSuitableBlock", "getCombinedDurabilityIfBeneficial", "stack1", "stack2", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Ljava/lang/Integer;", "shouldBeRepaired", "canBeRepairedWithOther", "sortChoice", "name", "", "value", "RepairTriple", "Avocado"})
@SourceDebugExtension(value={"SMAP\nInventoryCleaner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InventoryCleaner.kt\nnet/ccbluex/avocado/features/module/modules/player/InventoryCleaner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 TickedActions.kt\nnet/ccbluex/avocado/utils/timing/TickedActions\n*L\n1#1,1026:1\n1485#2:1027\n1510#2,3:1028\n1513#2,3:1038\n774#2:1051\n865#2,2:1052\n1062#2:1054\n1062#2:1055\n295#2:1056\n1755#2,3:1057\n296#2:1060\n774#2:1064\n865#2,2:1065\n1485#2:1067\n1510#2,3:1068\n1513#2,3:1078\n774#2:1081\n865#2:1082\n1755#2,3:1083\n866#2:1086\n1611#2,9:1087\n1863#2:1096\n1368#2:1097\n1454#2,2:1098\n1557#2:1100\n1628#2,3:1101\n1456#2,3:1104\n1611#2,9:1107\n1863#2:1116\n1864#2:1118\n1620#2:1119\n1971#2,14:1120\n1864#2:1136\n1620#2:1137\n1782#2,4:1146\n1755#2,3:1150\n2632#2,3:1153\n1782#2,4:1156\n1782#2,4:1160\n1782#2,4:1164\n2632#2,3:1168\n1872#2,3:1171\n1755#2,3:1174\n381#3,7:1031\n381#3,7:1071\n136#4,9:1041\n216#4:1050\n217#4:1062\n145#4:1063\n1#5:1061\n1#5:1117\n1#5:1134\n1#5:1135\n1#5:1177\n61#6,8:1138\n*S KotlinDebug\n*F\n+ 1 InventoryCleaner.kt\nnet/ccbluex/avocado/features/module/modules/player/InventoryCleaner\n*L\n145#1:1027\n145#1:1028,3\n145#1:1038,3\n151#1:1051\n151#1:1052,2\n160#1:1054\n162#1:1055\n165#1:1056\n166#1:1057,3\n165#1:1060\n215#1:1064\n215#1:1065,2\n219#1:1067\n219#1:1068,3\n219#1:1078,3\n220#1:1081\n220#1:1082\n223#1:1083,3\n220#1:1086\n225#1:1087,9\n225#1:1096\n227#1:1097\n227#1:1098,2\n228#1:1100\n228#1:1101,3\n227#1:1104,3\n229#1:1107,9\n229#1:1116\n229#1:1118\n229#1:1119\n237#1:1120,14\n225#1:1136\n225#1:1137\n515#1:1146,4\n549#1:1150,3\n578#1:1153,3\n633#1:1156,4\n701#1:1160,4\n764#1:1164,4\n826#1:1168,3\n870#1:1171,3\n965#1:1174,3\n145#1:1031,7\n219#1:1071,7\n146#1:1041,9\n146#1:1050\n146#1:1062\n146#1:1063\n146#1:1061\n229#1:1117\n225#1:1135\n440#1:1138,8\n*E\n"})
public final class InventoryCleaner
extends Module {
    @NotNull
    public static final InventoryCleaner INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final Value drop$delegate;
    @NotNull
    private static final Value sort$delegate;
    @NotNull
    private static final IntRangeValue delay$delegate;
    @NotNull
    private static final IntValue minItemAge$delegate;
    @NotNull
    private static final Value limitStackCounts$delegate;
    @NotNull
    private static final Value maxBlockStacks$delegate;
    @NotNull
    private static final Value maxFoodStacks$delegate;
    @NotNull
    private static final Value maxThrowableStacks$delegate;
    @NotNull
    private static final Value maxFishingRodStacks$delegate;
    @NotNull
    private static final Value mergeStacks$delegate;
    @NotNull
    private static final Value repairEquipment$delegate;
    @NotNull
    private static final BoolValue invOpen$delegate;
    @NotNull
    private static final BoolValue simulateInventory$delegate;
    @NotNull
    private static final IntValue postInventoryCloseDelay$delegate;
    @NotNull
    private static final BoolValue autoClose$delegate;
    @NotNull
    private static final IntValue startDelay$delegate;
    @NotNull
    private static final IntValue closeDelay$delegate;
    @NotNull
    private static final BoolValue noMove$delegate;
    @NotNull
    private static final BoolValue noMoveAir$delegate;
    @NotNull
    private static final BoolValue noMoveGround$delegate;
    @NotNull
    private static final BoolValue randomSlot$delegate;
    @NotNull
    private static final Value ignoreVehicles$delegate;
    @NotNull
    private static final Value onlyGoodPotions$delegate;
    @NotNull
    private static final Value highlightSlot$delegate;
    @NotNull
    private static final Value backgroundColor$delegate;
    @NotNull
    private static final Value borderStrength$delegate;
    @NotNull
    private static final Value borderColor$delegate;
    @NotNull
    private static final Value highlightUseful$delegate;
    @NotNull
    private static final ListValue slot1Value;
    @NotNull
    private static final ListValue slot2Value;
    @NotNull
    private static final ListValue slot3Value;
    @NotNull
    private static final ListValue slot4Value;
    @NotNull
    private static final ListValue slot5Value;
    @NotNull
    private static final ListValue slot6Value;
    @NotNull
    private static final ListValue slot7Value;
    @NotNull
    private static final ListValue slot8Value;
    @NotNull
    private static final ListValue slot9Value;
    @NotNull
    private static final ListValue[] SORTING_VALUES;

    private InventoryCleaner() {
        super("InventoryCleaner", Category.PLAYER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getDrop() {
        return (Boolean)drop$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final boolean getSort() {
        return (Boolean)sort$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final IntRange getDelay() {
        return (IntRange)delay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final int getMinItemAge() {
        return ((Number)minItemAge$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).intValue();
    }

    private final boolean getLimitStackCounts() {
        return (Boolean)limitStackCounts$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final int getMaxBlockStacks() {
        return ((Number)maxBlockStacks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final int getMaxFoodStacks() {
        return ((Number)maxFoodStacks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final int getMaxThrowableStacks() {
        return ((Number)maxThrowableStacks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final int getMaxFishingRodStacks() {
        return ((Number)maxFishingRodStacks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final boolean getMergeStacks() {
        return (Boolean)mergeStacks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9]);
    }

    private final boolean getRepairEquipment() {
        return (Boolean)repairEquipment$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10]);
    }

    private final boolean getInvOpen() {
        return (Boolean)invOpen$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getSimulateInventory() {
        return (Boolean)simulateInventory$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final int getPostInventoryCloseDelay() {
        return ((Number)postInventoryCloseDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13])).intValue();
    }

    private final boolean getAutoClose() {
        return (Boolean)autoClose$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final int getStartDelay() {
        return ((Number)startDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    private final int getCloseDelay() {
        return ((Number)closeDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[16])).intValue();
    }

    private final boolean getNoMove() {
        return (Boolean)noMove$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final boolean getNoMoveAir() {
        return (Boolean)noMoveAir$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final boolean getNoMoveGround() {
        return (Boolean)noMoveGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final boolean getRandomSlot() {
        return (Boolean)randomSlot$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getIgnoreVehicles() {
        return (Boolean)ignoreVehicles$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[21]);
    }

    private final boolean getOnlyGoodPotions() {
        return (Boolean)onlyGoodPotions$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[22]);
    }

    public final boolean getHighlightSlot() {
        return (Boolean)highlightSlot$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[23]);
    }

    @NotNull
    public final Color getBackgroundColor() {
        return (Color)backgroundColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[24]);
    }

    public final int getBorderStrength() {
        return ((Number)borderStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25])).intValue();
    }

    @NotNull
    public final Color getBorderColor() {
        return (Color)borderColor$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[26]);
    }

    public final boolean getHighlightUseful() {
        return (Boolean)highlightUseful$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[27]);
    }

    /*
     * Unable to fully structure code
     */
    private final Object shouldOperate(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof shouldOperate.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ InventoryCleaner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InventoryCleaner.access$shouldOperate(this.this$0, this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
lbl13:
                // 2 sources

                while (true) {
                    if (!this.handleEvents()) {
                        return Boxing.boxBoolean(false);
                    }
                    if (!InventoryManager.INSTANCE.getPassedPostInventoryCloseDelay()) {
                        return Boxing.boxBoolean(false);
                    }
                    v0 = this.getMc().playerController;
                    if (!(v0 != null && (v0 = v0.getCurrentGameType()) != null ? v0.isSurvivalOrAdventure() : false)) {
                        return Boxing.boxBoolean(false);
                    }
                    v1 = this.getMc().thePlayer;
                    if (!(v1 != null && (v1 = v1.openContainer) != null ? v1.windowId == 0 : false)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (this.getInvOpen() && !(this.getMc().currentScreen instanceof GuiInventory)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (InventoryManager.INSTANCE.canClickInventory(true)) {
                        return Boxing.boxBoolean(true);
                    }
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v2 = DelayKt.delay(50L, $continuation);
                    if (v2 != var4_4) continue;
                    return var4_4;
                }
            }
            case 1: {
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v2 = $result;
                ** continue;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object mergeStacks(@NotNull Continuation<? super Unit> $completion) {
        block35: {
            if (!($completion instanceof mergeStacks.3)) ** GOTO lbl-1000
            var39_2 = $completion;
            if ((var39_2.label & -2147483648) != 0) {
                var39_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int I$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ InventoryCleaner this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.mergeStacks(this);
                    }
                };
            }
            $result = $continuation.result;
            var40_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    if (!this.getMergeStacks()) ** GOTO lbl24
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.shouldOperate($continuation);
                    if (v0 == var40_4) {
                        return var40_4;
                    }
                    ** GOTO lbl23
                }
                case 1: {
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl23:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) ** GOTO lbl25
lbl24:
                    // 2 sources

                    return Unit.INSTANCE;
lbl25:
                    // 1 sources

                    v1 = this.getMc().thePlayer;
                    if (v1 == null) {
                        return Unit.INSTANCE;
                    }
                    thePlayer = v1;
lbl30:
                    // 2 sources

                    while (true) {
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.label = 2;
                        v2 = this.shouldOperate($continuation);
                        if (v2 == var40_4) {
                            return var40_4;
                        }
                        ** GOTO lbl43
                        break;
                    }
                }
                case 2: {
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v2 = $result;
lbl43:
                    // 2 sources

                    if (!((Boolean)v2).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    stacks = thePlayer.openContainer.getInventory();
                    Intrinsics.checkNotNull(stacks);
                    $this$groupBy$iv = CollectionsKt.withIndex((Iterable)stacks);
                    $i$f$groupBy = false;
                    var7_10 = $this$groupBy$iv;
                    destination$iv$iv = new LinkedHashMap<K, V>();
                    $i$f$groupByTo = false;
                    var10_13 = $this$groupByTo$iv$iv.iterator();
                    while (var10_13.hasNext()) {
                        element$iv$iv = var10_13.next();
                        it = (IndexedValue)element$iv$iv;
                        $i$a$-groupBy-InventoryCleaner$mergeStacks$indicesToDoubleClick$1 = false;
                        v3 = (ItemStack)it.getValue();
                        key$iv$iv = v3 != null ? v3.getItem() : null;
                        $this$getOrPut$iv$iv$iv = destination$iv$iv;
                        $i$f$getOrPut = false;
                        value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                        if (value$iv$iv$iv == null) {
                            $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                            answer$iv$iv$iv = new ArrayList<E>();
                            $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                            v4 /* !! */  = answer$iv$iv$iv;
                        } else {
                            v4 /* !! */  = value$iv$iv$iv;
                        }
                        list$iv$iv = (List)v4 /* !! */ ;
                        list$iv$iv.add(element$iv$iv);
                    }
                    $this$mapNotNull$iv = destination$iv$iv;
                    $i$f$mapNotNull = false;
                    $this$groupByTo$iv$iv = $this$mapNotNull$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$mapNotNullTo = false;
                    $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                    $i$f$forEach = false;
                    var12_16 = $this$forEach$iv$iv$iv.entrySet().iterator();
                    while (var12_16.hasNext()) {
                        element$iv$iv = element$iv$iv$iv = var12_16.next();
                        $i$a$-forEach-MapsKt___MapsKt$mapNotNullTo$1$iv$iv = false;
                        var16_23 = element$iv$iv;
                        $i$a$-mapNotNull-InventoryCleaner$mergeStacks$indicesToDoubleClick$2 = false;
                        item = (Item)var16_23.getKey();
                        groupedStacks = (List)var16_23.getValue();
                        if (item != null) ** GOTO lbl93
                        v5 = null;
                        ** GOTO lbl137
lbl93:
                        // 1 sources

                        $this$filter$iv = groupedStacks;
                        $i$f$filter = false;
                        var22_33 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            it = (IndexedValue)element$iv$iv;
                            $i$a$-filter-InventoryCleaner$mergeStacks$indicesToDoubleClick$2$sortedStacks$1 = false;
                            v6 = ItemUtilsKt.hasItemAgePassed((ItemStack)it.getValue(), InventoryCleaner.INSTANCE.getMinItemAge()) && ((ItemStack)it.getValue()).stackSize != ((ItemStack)it.getValue()).getMaxStackSize() && InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, (ItemStack)it.getValue(), stacks, null, true, false, 20, null);
                            if (!v6) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$sortedByDescending$iv = (List)destination$iv$iv;
                        $i$f$sortedByDescending = false;
                        $this$sortedByDescending$iv = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator(){

                            public final int compare(T a2, T b2) {
                                IndexedValue it = (IndexedValue)b2;
                                boolean bl = false;
                                Comparable comparable = Integer.valueOf(it.getIndex());
                                it = (IndexedValue)a2;
                                Comparable comparable2 = comparable;
                                bl = false;
                                return ComparisonsKt.compareValues(comparable2, it.getIndex());
                            }
                        });
                        $i$f$sortedByDescending = false;
                        sortedStacks = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator(stacks){
                            final /* synthetic */ List $stacks$inlined;
                            {
                                this.$stacks$inlined = list;
                            }

                            public final int compare(T a2, T b2) {
                                IndexedValue it = (IndexedValue)b2;
                                boolean bl = false;
                                int n = it.getIndex();
                                ItemStack itemStack = (ItemStack)it.getValue();
                                it = (IndexedValue)a2;
                                Comparable comparable = Boolean.valueOf(InventoryCleaner.INSTANCE.canBeSortedTo(n, itemStack != null ? itemStack.getItem() : null, this.$stacks$inlined.size()));
                                bl = false;
                                ItemStack itemStack2 = (ItemStack)it.getValue();
                                return ComparisonsKt.compareValues(comparable, InventoryCleaner.INSTANCE.canBeSortedTo(it.getIndex(), itemStack2 != null ? itemStack2.getItem() : null, this.$stacks$inlined.size()));
                            }
                        });
                        $this$firstOrNull$iv = sortedStacks;
                        $i$f$firstOrNull = false;
                        for (T element$iv : $this$firstOrNull$iv) {
                            var25_37 = (IndexedValue)element$iv;
                            $i$a$-firstOrNull-InventoryCleaner$mergeStacks$indicesToDoubleClick$2$1 = false;
                            clickedStack = (ItemStack)var25_37.component2();
                            $this$any$iv = sortedStacks;
                            $i$f$any = false;
                            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl122
                            v7 = false;
                            ** GOTO lbl131
lbl122:
                            // 2 sources

                            for (T element$iv : $this$any$iv) {
                                var33_47 = (IndexedValue)element$iv;
                                $i$a$-any-InventoryCleaner$mergeStacks$indicesToDoubleClick$2$1$1 = false;
                                stackToMerge = (ItemStack)var33_47.component2();
                                if (!(Intrinsics.areEqual(clickedStack, stackToMerge) == false && clickedStack.stackSize + stackToMerge.stackSize <= clickedStack.getMaxStackSize() && clickedStack.isItemEqual(stackToMerge) != false && ItemStack.areItemStackTagsEqual(clickedStack, stackToMerge) != false)) continue;
                                v7 = true;
                                ** GOTO lbl131
                            }
                            v7 = false;
lbl131:
                            // 3 sources

                            if (!v7) continue;
                            v8 = element$iv;
                            ** GOTO lbl135
                        }
                        v8 = null;
lbl135:
                        // 2 sources

                        var20_29 = v8;
                        v5 = var20_29 != null ? Boxing.boxInt(var20_29.getIndex()) : null;
lbl137:
                        // 2 sources

                        if (v5 == null) continue;
                        it$iv$iv = v5;
                        $i$a$-let-MapsKt___MapsKt$mapNotNullTo$1$1$iv$iv = false;
                        destination$iv$iv.add(it$iv$iv);
                    }
                    indicesToDoubleClick = (List)destination$iv$iv;
                    var5_8 = indicesToDoubleClick.iterator();
lbl145:
                    // 4 sources

                    while (var5_8.hasNext()) {
                        index = ((Number)var5_8.next()).intValue();
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.L$2 = indicesToDoubleClick;
                        $continuation.L$3 = var5_8;
                        $continuation.I$0 = index;
                        $continuation.label = 3;
                        v9 = this.shouldOperate($continuation);
                        if (v9 == var40_4) {
                            return var40_4;
                        }
                        ** GOTO lbl166
                    }
                    break;
                }
                case 3: {
                    index = $continuation.I$0;
                    var5_8 = (Iterator)$continuation.L$3;
                    indicesToDoubleClick = (List)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v9 = $result;
lbl166:
                    // 2 sources

                    if (!((Boolean)v9).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    if (TickedActions.INSTANCE.isTicked(this, index)) ** GOTO lbl145
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = indicesToDoubleClick;
                    $continuation.L$3 = var5_8;
                    $continuation.I$0 = index;
                    $continuation.label = 4;
                    v10 = InventoryCleaner.click$default(this, index, 0, 0, false, 100, $continuation, 8, null);
                    if (v10 == var40_4) {
                        return var40_4;
                    }
                    ** GOTO lbl187
                }
                case 4: {
                    index = $continuation.I$0;
                    var5_8 = (Iterator)$continuation.L$3;
                    indicesToDoubleClick = (List)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v10 = $result;
lbl187:
                    // 2 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = indicesToDoubleClick;
                    $continuation.L$3 = var5_8;
                    $continuation.I$0 = index;
                    $continuation.label = 5;
                    v11 = this.click(index, 0, 6, true, 100, $continuation);
                    if (v11 == var40_4) {
                        return var40_4;
                    }
                    ** GOTO lbl205
                }
                case 5: {
                    index = $continuation.I$0;
                    var5_8 = (Iterator)$continuation.L$3;
                    indicesToDoubleClick = (List)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v11 = $result;
lbl205:
                    // 2 sources

                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = indicesToDoubleClick;
                    $continuation.L$3 = var5_8;
                    $continuation.label = 6;
                    v12 = this.click(index, 0, 0, true, 100, $continuation);
                    if (v12 != var40_4) ** GOTO lbl145
                    return var40_4;
                }
                case 6: {
                    var5_8 = (Iterator<E>)$continuation.L$3;
                    indicesToDoubleClick = (List)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v12 = $result;
                    ** GOTO lbl145
                }
            }
            if (indicesToDoubleClick.isEmpty()) break block35;
            $continuation.L$0 = this;
            $continuation.L$1 = thePlayer;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 7;
            v13 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
            if (v13 == var40_4) {
                return var40_4;
            }
            ** GOTO lbl236
            {
                case 7: {
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v13 = $result;
lbl236:
                    // 2 sources

                    ** continue;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object repairEquipment(@NotNull Continuation<? super Unit> $completion) {
        block72: {
            block71: {
                block67: {
                    block70: {
                        block68: {
                            block69: {
                                if (!($completion instanceof repairEquipment.3)) ** GOTO lbl-1000
                                var45_2 = $completion;
                                if ((var45_2.label & -2147483648) != 0) {
                                    var45_2.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        Object L$3;
                                        Object L$4;
                                        Object L$5;
                                        int I$0;
                                        int I$1;
                                        /* synthetic */ Object result;
                                        final /* synthetic */ InventoryCleaner this$0;
                                        int label;
                                        {
                                            this.this$0 = this$0;
                                            super($completion);
                                        }

                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object $result) {
                                            this.result = $result;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.repairEquipment(this);
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var46_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure($result);
                                        if (!this.getRepairEquipment()) ** GOTO lbl24
                                        $continuation.L$0 = this;
                                        $continuation.label = 1;
                                        v0 = this.shouldOperate($continuation);
                                        if (v0 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl23
                                    }
                                    case 1: {
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v0 = $result;
lbl23:
                                        // 2 sources

                                        if (((Boolean)v0).booleanValue()) ** GOTO lbl25
lbl24:
                                        // 2 sources

                                        return Unit.INSTANCE;
lbl25:
                                        // 1 sources

                                        v1 = this.getMc().thePlayer;
                                        if (v1 == null) {
                                            return Unit.INSTANCE;
                                        }
                                        thePlayer = v1;
lbl30:
                                        // 2 sources

                                        while (true) {
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = thePlayer;
                                            $continuation.label = 2;
                                            v2 = this.shouldOperate($continuation);
                                            if (v2 == var46_4) {
                                                return var46_4;
                                            }
                                            ** GOTO lbl43
                                            break;
                                        }
                                    }
                                    case 2: {
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v2 = $result;
lbl43:
                                        // 2 sources

                                        if (!((Boolean)v2).booleanValue()) {
                                            return Unit.INSTANCE;
                                        }
                                        stacks = thePlayer.openContainer.getInventory();
                                        Intrinsics.checkNotNull(stacks);
                                        $this$filter$iv = CollectionsKt.withIndex(stacks);
                                        $i$f$filter = false;
                                        var7_11 = $this$filter$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$filterTo = false;
                                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                                            var12_20 = (IndexedValue)element$iv$iv;
                                            $i$a$-filter-InventoryCleaner$repairEquipment$pairsToRepair$1 = false;
                                            stack = (ItemStack)var12_20.component2();
                                            if (!(ItemUtilsKt.hasItemAgePassed(stack, InventoryCleaner.INSTANCE.getMinItemAge()) != false && InventoryCleaner.INSTANCE.shouldBeRepaired(stack) != false)) continue;
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        $this$groupBy$iv = (List)destination$iv$iv;
                                        $i$f$groupBy = false;
                                        $this$filterTo$iv$iv = $this$groupBy$iv;
                                        destination$iv$iv = new LinkedHashMap<K, V>();
                                        $i$f$groupByTo = false;
                                        for (T element$iv$iv : $this$groupByTo$iv$iv) {
                                            it = (IndexedValue)element$iv$iv;
                                            $i$a$-groupBy-InventoryCleaner$repairEquipment$pairsToRepair$2 = false;
                                            key$iv$iv = ((ItemStack)it.getValue()).getItem();
                                            $this$getOrPut$iv$iv$iv = destination$iv$iv;
                                            $i$f$getOrPut = false;
                                            value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                                            if (value$iv$iv$iv == null) {
                                                $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                                                answer$iv$iv$iv = new ArrayList<E>();
                                                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                                                v3 /* !! */  = answer$iv$iv$iv;
                                            } else {
                                                v3 /* !! */  = value$iv$iv$iv;
                                            }
                                            list$iv$iv = (List)v3 /* !! */ ;
                                            list$iv$iv.add(element$iv$iv);
                                        }
                                        $this$filter$iv = destination$iv$iv.values();
                                        $i$f$filter = false;
                                        $this$groupByTo$iv$iv = $this$filter$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$filterTo = false;
                                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                                            stackGroup = (List)element$iv$iv;
                                            $i$a$-filter-InventoryCleaner$repairEquipment$pairsToRepair$3 = false;
                                            $this$any$iv = (Iterable)stackGroup;
                                            $i$f$any = false;
                                            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl98
                                            v4 = false;
                                            ** GOTO lbl106
lbl98:
                                            // 2 sources

                                            for (T element$iv : $this$any$iv) {
                                                it = (IndexedValue)element$iv;
                                                $i$a$-any-InventoryCleaner$repairEquipment$pairsToRepair$3$1 = false;
                                                if (!(InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, (ItemStack)it.getValue(), stacks, null, true, false, 20, null) != false && ((ItemStack)it.getValue()).isItemDamaged() != false)) continue;
                                                v4 = true;
                                                ** GOTO lbl106
                                            }
                                            v4 = false;
lbl106:
                                            // 3 sources

                                            if (!v4) continue;
                                            destination$iv$iv.add(element$iv$iv);
                                        }
                                        $this$mapNotNull$iv = (List)destination$iv$iv;
                                        $i$f$mapNotNull = false;
                                        $this$filterTo$iv$iv = $this$mapNotNull$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        $i$f$mapNotNullTo = false;
                                        $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                        $i$f$forEach = false;
                                        stackGroup = $this$forEach$iv$iv$iv.iterator();
                                        while (stackGroup.hasNext()) {
                                            element$iv$iv = element$iv$iv$iv = stackGroup.next();
                                            $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                            groupStacks = (List)element$iv$iv;
                                            $i$a$-mapNotNull-InventoryCleaner$repairEquipment$pairsToRepair$4 = false;
                                            $this$flatMap$iv = CollectionsKt.withIndex(groupStacks);
                                            $i$f$flatMap = false;
                                            var20_39 = $this$flatMap$iv;
                                            destination$iv$iv = new ArrayList<E>();
                                            $i$f$flatMapTo = false;
                                            for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                                                var25_51 = (IndexedValue)element$iv$iv;
                                                $i$a$-flatMap-InventoryCleaner$repairEquipment$pairsToRepair$4$1 = false;
                                                index = var25_51.component1();
                                                indexedStack = (IndexedValue)var25_51.component2();
                                                $this$map$iv = CollectionsKt.drop(groupStacks, index + 1);
                                                $i$f$map = false;
                                                var31_65 = $this$map$iv;
                                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                $i$f$mapTo = false;
                                                for (T item$iv$iv : $this$mapTo$iv$iv) {
                                                    var36_73 = (IndexedValue)item$iv$iv;
                                                    var37_74 = destination$iv$iv;
                                                    $i$a$-map-InventoryCleaner$repairEquipment$pairsToRepair$4$1$1 = false;
                                                    var37_74.add(TuplesKt.to(indexedStack, it));
                                                }
                                                list$iv$iv = (List)destination$iv$iv;
                                                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                                            }
                                            $this$mapNotNull$iv = (List)destination$iv$iv;
                                            $i$f$mapNotNull = false;
                                            $this$flatMapTo$iv$iv = $this$mapNotNull$iv;
                                            destination$iv$iv = new ArrayList<E>();
                                            $i$f$mapNotNullTo = false;
                                            $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                                            $i$f$forEach = false;
                                            list$iv$iv = $this$forEach$iv$iv$iv.iterator();
                                            while (list$iv$iv.hasNext()) {
                                                element$iv$iv = element$iv$iv$iv = list$iv$iv.next();
                                                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                                                it = (Pair)element$iv$iv;
                                                $i$a$-mapNotNull-InventoryCleaner$repairEquipment$pairsToRepair$4$2 = false;
                                                var31_65 = (IndexedValue)it.getFirst();
                                                index1 = var31_65.component1();
                                                stack1 = (ItemStack)var31_65.component2();
                                                var34_70 = (IndexedValue)it.getSecond();
                                                index2 = var34_70.component1();
                                                stack2 = (ItemStack)var34_70.component2();
                                                Intrinsics.checkNotNull(stack1);
                                                Intrinsics.checkNotNull(stack2);
                                                v5 = InventoryCleaner.INSTANCE.getCombinedDurabilityIfBeneficial(stack1, stack2);
                                                if (v5 != null) {
                                                    durability = ((Number)v5).intValue();
                                                    $i$a$-let-InventoryCleaner$repairEquipment$pairsToRepair$4$2$1 = false;
                                                    v6 = new RepairTriple(index1, index2, durability);
                                                } else {
                                                    v6 = null;
                                                }
                                                if (v6 == null) continue;
                                                it$iv$iv = v6;
                                                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                                                destination$iv$iv.add(it$iv$iv);
                                            }
                                            $this$maxByOrNull$iv = (List)destination$iv$iv;
                                            $i$f$maxByOrNull = false;
                                            iterator$iv = $this$maxByOrNull$iv.iterator();
                                            if (!iterator$iv.hasNext()) {
                                                v7 = null;
                                            } else {
                                                maxElem$iv = iterator$iv.next();
                                                if (!iterator$iv.hasNext()) {
                                                    v7 = maxElem$iv;
                                                } else {
                                                    it = (RepairTriple)maxElem$iv;
                                                    $i$a$-maxByOrNull-InventoryCleaner$repairEquipment$pairsToRepair$4$3 = false;
                                                    maxValue$iv = it.getDurability();
                                                    do {
                                                        e$iv = iterator$iv.next();
                                                        it = (RepairTriple)e$iv;
                                                        $i$a$-maxByOrNull-InventoryCleaner$repairEquipment$pairsToRepair$4$3 = false;
                                                        v$iv = it.getDurability();
                                                        if (maxValue$iv >= v$iv) continue;
                                                        maxElem$iv = e$iv;
                                                        maxValue$iv = v$iv;
                                                    } while (iterator$iv.hasNext());
                                                    v7 = maxElem$iv;
                                                }
                                            }
                                            var41_79 = v7;
                                            if (var41_79 != null) {
                                                bestCombination = var18_34 = var41_79;
                                                $i$a$-takeIf-InventoryCleaner$repairEquipment$pairsToRepair$4$4 = false;
                                                var21_41 = groupStacks;
                                                var22_42 = bestCombination.getDurability();
                                                var23_44 = var21_41.iterator();
                                                if (!var23_44.hasNext()) {
                                                    throw new NoSuchElementException();
                                                }
                                                it = (IndexedValue)var23_44.next();
                                                $i$a$-maxOf-InventoryCleaner$repairEquipment$pairsToRepair$4$4$1 = false;
                                                v8 = it.getValue();
                                                Intrinsics.checkNotNullExpressionValue(v8, "<get-value>(...)");
                                                var24_47 = ItemUtilsKt.getTotalDurability((ItemStack)v8);
                                                while (var23_44.hasNext()) {
                                                    it = (IndexedValue)var23_44.next();
                                                    $i$a$-maxOf-InventoryCleaner$repairEquipment$pairsToRepair$4$4$1 = false;
                                                    v9 = it.getValue();
                                                    Intrinsics.checkNotNullExpressionValue(v9, "<get-value>(...)");
                                                    var25_53 = ItemUtilsKt.getTotalDurability((ItemStack)v9);
                                                    if (var24_47 >= var25_53) continue;
                                                    var24_47 = var25_53;
                                                }
                                                var27_60 = var24_47;
                                                v10 = var22_42 >= var27_60 ? var18_34 : null;
                                            } else {
                                                v10 = null;
                                            }
                                            if (v10 == null) continue;
                                            it$iv$iv = v10;
                                            $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                                            destination$iv$iv.add(it$iv$iv);
                                        }
                                        pairsToRepair = (List)destination$iv$iv;
                                        var5_8 = pairsToRepair.iterator();
lbl243:
                                        // 10 sources

                                        while (var5_8.hasNext()) {
                                            var6_10 = (RepairTriple)var5_8.next();
                                            index1 = var6_10.component1();
                                            index2 = var6_10.component2();
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = thePlayer;
                                            $continuation.L$2 = stacks;
                                            $continuation.L$3 = pairsToRepair;
                                            $continuation.L$4 = var5_8;
                                            $continuation.I$0 = index1;
                                            $continuation.I$1 = index2;
                                            $continuation.label = 3;
                                            v11 = this.shouldOperate($continuation);
                                            if (v11 == var46_4) {
                                                return var46_4;
                                            }
                                            ** GOTO lbl270
                                        }
                                        break;
                                    }
                                    case 3: {
                                        index2 = $continuation.I$1;
                                        index1 = $continuation.I$0;
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v11 = $result;
lbl270:
                                        // 2 sources

                                        if (!((Boolean)v11).booleanValue()) {
                                            return Unit.INSTANCE;
                                        }
                                        if (TickedActions.INSTANCE.isTicked(this, index1) || TickedActions.INSTANCE.isTicked(this, index2)) ** GOTO lbl243
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.I$0 = index2;
                                        $continuation.label = 4;
                                        v12 = InventoryCleaner.click$default(this, index1, 0, 0, false, 0, $continuation, 24, null);
                                        if (v12 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl293
                                    }
                                    case 4: {
                                        index2 = $continuation.I$0;
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v12 = $result;
lbl293:
                                        // 2 sources

                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.I$0 = index2;
                                        $continuation.label = 5;
                                        v13 = InventoryCleaner.click$default(this, 1, 0, 0, false, 0, $continuation, 24, null);
                                        if (v13 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl313
                                    }
                                    case 5: {
                                        index2 = $continuation.I$0;
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v13 = $result;
lbl313:
                                        // 2 sources

                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.label = 6;
                                        v14 = InventoryCleaner.click$default(this, index2, 0, 0, false, 0, $continuation, 24, null);
                                        if (v14 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl331
                                    }
                                    case 6: {
                                        var5_8 = (Iterator<E>)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v14 = $result;
lbl331:
                                        // 2 sources

                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.label = 7;
                                        v15 = InventoryCleaner.click$default(this, 2, 0, 0, false, 0, $continuation, 24, null);
                                        if (v15 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl349
                                    }
                                    case 7: {
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v15 = $result;
lbl349:
                                        // 2 sources

                                        if (!((repairedItem = (repairedStack = thePlayer.openContainer.getSlot(0).getStack()).getItem()) instanceof ItemArmor)) break;
                                        armorSlot = ((ItemArmor)repairedItem).armorType + 5;
                                        equipAfterCrafting = 1;
                                        if (!thePlayer.openContainer.getSlot(armorSlot).getHasStack()) break block68;
                                        if (!AutoArmor.INSTANCE.handleEvents() || !AutoArmor.INSTANCE.getSmartSwap()) break;
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.I$0 = armorSlot;
                                        $continuation.label = 8;
                                        v16 = InventoryCleaner.click$default(this, 0, 0, 0, false, 0, $continuation, 24, null);
                                        if (v16 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl375
                                    }
                                    case 8: {
                                        armorSlot = $continuation.I$0;
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v16 = $result;
lbl375:
                                        // 2 sources

                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.label = 9;
                                        v17 = InventoryCleaner.click$default(this, armorSlot, 0, 0, false, 0, $continuation, 24, null);
                                        if (v17 == var46_4) {
                                            return var46_4;
                                        }
                                        ** GOTO lbl393
                                    }
                                    case 9: {
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v17 = $result;
lbl393:
                                        // 2 sources

                                        $continuation.L$0 = this;
                                        $continuation.L$1 = thePlayer;
                                        $continuation.L$2 = stacks;
                                        $continuation.L$3 = pairsToRepair;
                                        $continuation.L$4 = var5_8;
                                        $continuation.label = 10;
                                        v18 = InventoryCleaner.click$default(this, -999, 0, 0, false, 0, $continuation, 24, null);
                                        if (v18 != var46_4) ** GOTO lbl243
                                        return var46_4;
                                    }
                                    case 10: {
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v18 = $result;
                                        ** GOTO lbl243
                                    }
                                }
                                if (!this.getDrop() && !AutoArmor.INSTANCE.handleEvents()) break block69;
                                $continuation.L$0 = this;
                                $continuation.L$1 = thePlayer;
                                $continuation.L$2 = stacks;
                                $continuation.L$3 = pairsToRepair;
                                $continuation.L$4 = var5_8;
                                $continuation.L$5 = repairedItem;
                                $continuation.I$0 = equipAfterCrafting;
                                $continuation.label = 11;
                                v19 = InventoryCleaner.click$default(this, armorSlot, 0, 4, false, 0, $continuation, 24, null);
                                if (v19 == var46_4) {
                                    return var46_4;
                                }
                                break block68;
                                {
                                    case 11: {
                                        equipAfterCrafting = $continuation.I$0;
                                        repairedItem = (Item)$continuation.L$5;
                                        var5_8 = (Iterator)$continuation.L$4;
                                        pairsToRepair = (List)$continuation.L$3;
                                        stacks = (List)$continuation.L$2;
                                        thePlayer = (EntityPlayerSP)$continuation.L$1;
                                        this = (InventoryCleaner)$continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v19 = $result;
                                        break block68;
                                    }
                                }
                            }
                            equipAfterCrafting = 0;
                        }
                        if (equipAfterCrafting == 0) break block70;
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.L$2 = stacks;
                        $continuation.L$3 = pairsToRepair;
                        $continuation.L$4 = var5_8;
                        $continuation.L$5 = repairedItem;
                        $continuation.label = 12;
                        v20 = InventoryCleaner.click$default(this, 0, 0, 0, false, 0, $continuation, 24, null);
                        if (v20 == var46_4) {
                            return var46_4;
                        }
                        ** GOTO lbl459
                        {
                            case 12: {
                                repairedItem = (Item)$continuation.L$5;
                                var5_8 = (Iterator)$continuation.L$4;
                                pairsToRepair = (List)$continuation.L$3;
                                stacks = (List)$continuation.L$2;
                                thePlayer = (EntityPlayerSP)$continuation.L$1;
                                this = (InventoryCleaner)$continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v20 = $result;
lbl459:
                                // 2 sources

                                $continuation.L$0 = this;
                                $continuation.L$1 = thePlayer;
                                $continuation.L$2 = stacks;
                                $continuation.L$3 = pairsToRepair;
                                $continuation.L$4 = var5_8;
                                $continuation.L$5 = null;
                                $continuation.label = 13;
                                v21 = InventoryCleaner.click$default(this, ((ItemArmor)repairedItem).armorType + 5, 0, 0, false, 0, $continuation, 24, null);
                                if (v21 != var46_4) ** GOTO lbl243
                                return var46_4;
                            }
                            case 13: {
                                var5_8 = (Iterator)$continuation.L$4;
                                pairsToRepair = (List)$continuation.L$3;
                                stacks = (List)$continuation.L$2;
                                thePlayer = (EntityPlayerSP)$continuation.L$1;
                                this = (InventoryCleaner)$continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v21 = $result;
                                ** GOTO lbl243
                            }
                        }
                    }
                    if (!this.getSort()) break block71;
                    hotbarIndex = 0;
lbl481:
                    // 2 sources

                    while (hotbarIndex < 9) {
                        if (!InventoryCleaner.canBeSortedTo$default(this, hotbarIndex, repairedItem, null, 4, null)) break block67;
                        Intrinsics.checkNotNull(stacks);
                        v22 = hotbarStack = (ItemStack)CollectionsKt.getOrNull(stacks, stacks.size() - 9 + hotbarIndex);
                        if (InventoryCleaner.canBeSortedTo$default(this, hotbarIndex, v22 != null ? v22.getItem() : null, null, 4, null) && InventoryCleaner.isStackUseful$default(this, hotbarStack, stacks, null, false, true, 12, null)) break block67;
                        $continuation.L$0 = this;
                        $continuation.L$1 = thePlayer;
                        $continuation.L$2 = stacks;
                        $continuation.L$3 = pairsToRepair;
                        $continuation.L$4 = var5_8;
                        $continuation.L$5 = null;
                        $continuation.label = 14;
                        v23 = InventoryCleaner.click$default(this, 0, hotbarIndex, 2, false, 0, $continuation, 24, null);
                        if (v23 == var46_4) {
                            return var46_4;
                        }
                        ** GOTO lbl243
                    }
                    {
                        break block71;
                        case 14: {
                            var5_8 = (Iterator)$continuation.L$4;
                            pairsToRepair = (List)$continuation.L$3;
                            stacks = (List)$continuation.L$2;
                            thePlayer = (EntityPlayerSP)$continuation.L$1;
                            this = (InventoryCleaner)$continuation.L$0;
                            ResultKt.throwOnFailure($result);
                            v23 = $result;
                            ** GOTO lbl243
                        }
                    }
                }
                ++hotbarIndex;
                ** GOTO lbl481
            }
            $continuation.L$0 = this;
            $continuation.L$1 = thePlayer;
            $continuation.L$2 = stacks;
            $continuation.L$3 = pairsToRepair;
            $continuation.L$4 = var5_8;
            $continuation.L$5 = null;
            $continuation.label = 15;
            v24 = InventoryCleaner.click$default(this, 0, 0, 1, false, 0, $continuation, 24, null);
            if (v24 != var46_4) ** GOTO lbl243
            return var46_4;
            {
                case 15: {
                    var5_8 = (Iterator)$continuation.L$4;
                    pairsToRepair = (List)$continuation.L$3;
                    stacks = (List)$continuation.L$2;
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v24 = $result;
                    ** GOTO lbl243
                }
            }
            if (pairsToRepair.isEmpty()) break block72;
            $continuation.L$0 = this;
            $continuation.L$1 = thePlayer;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.label = 16;
            v25 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
            if (v25 == var46_4) {
                return var46_4;
            }
            ** GOTO lbl546
            {
                case 16: {
                    thePlayer = (EntityPlayerSP)$continuation.L$1;
                    this = (InventoryCleaner)$continuation.L$0;
                    ResultKt.throwOnFailure($result);
                    v25 = $result;
lbl546:
                    // 2 sources

                    ** continue;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object sortHotbar(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof sortHotbar.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ InventoryCleaner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.sortHotbar(this);
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                if (!this.getSort()) ** GOTO lbl24
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.shouldOperate($continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl23:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl25
lbl24:
                // 2 sources

                return Unit.INSTANCE;
lbl25:
                // 1 sources

                v1 = this.getMc().thePlayer;
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                thePlayer = v1;
                var3_6 = MathExtensionsKt.shuffled(ArraysKt.withIndex(InventoryCleaner.SORTING_VALUES), this.getRandomSlot()).iterator();
lbl30:
                // 5 sources

                while (var3_6.hasNext()) {
                    var4_7 = (IndexedValue)var3_6.next();
                    hotbarIndex = var4_7.component1();
                    value = (ListValue)var4_7.component2();
                    if ((Function1)InventoryCleanerKt.access$getSORTING_TARGETS$p().get(value.get()) == null) continue;
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = var3_6;
                    $continuation.L$3 = isRightType;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.I$0 = hotbarIndex;
                    $continuation.label = 2;
                    v2 = this.shouldOperate($continuation);
                    if (v2 == var14_4) {
                        return var14_4;
                    }
                    ** GOTO lbl57
                }
                break;
            }
            case 2: {
                hotbarIndex = $continuation.I$0;
                isRightType = (Function1)$continuation.L$3;
                var3_6 = (Iterator)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v2 = $result;
lbl57:
                // 2 sources

                if (!((Boolean)v2).booleanValue()) {
                    return Unit.INSTANCE;
                }
                stacks = thePlayer.openContainer.getInventory();
                index = hotbarIndex + 36;
                Intrinsics.checkNotNull(stacks);
                v3 = stack = CollectionsKt.getOrNull(stacks, index);
                item = v3 != null ? v3.getItem() : null;
                $continuation.L$0 = this;
                $continuation.L$1 = thePlayer;
                $continuation.L$2 = var3_6;
                $continuation.L$3 = isRightType;
                $continuation.L$4 = stacks;
                $continuation.L$5 = stack;
                $continuation.L$6 = item;
                $continuation.I$0 = hotbarIndex;
                $continuation.label = 3;
                v4 = InventoryCleaner.sortHotbar$searchAndSort(isRightType, item, stack, stacks, hotbarIndex, true, $continuation);
                if (v4 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl88
            }
            case 3: {
                hotbarIndex = $continuation.I$0;
                item = (Item)$continuation.L$6;
                stack = (ItemStack)$continuation.L$5;
                stacks = (List<ItemStack>)$continuation.L$4;
                isRightType = (Function1)$continuation.L$3;
                var3_6 = (Iterator)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v4 = $result;
lbl88:
                // 2 sources

                if (((Boolean)v4).booleanValue()) ** GOTO lbl30
                $continuation.L$0 = this;
                $continuation.L$1 = thePlayer;
                $continuation.L$2 = var3_6;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 4;
                v5 = InventoryCleaner.sortHotbar$searchAndSort$default(isRightType, item, stack, stacks, hotbarIndex, false, $continuation, 32, null);
                if (v5 != var14_4) ** GOTO lbl30
                return var14_4;
            }
            case 4: {
                var3_6 = (Iterator)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v5 = $result;
                ** GOTO lbl30
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.label = 5;
        v6 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
        if (v6 == var14_4) {
            return var14_4;
        }
        ** GOTO lbl122
        {
            case 5: {
                ResultKt.throwOnFailure($result);
                v6 = $result;
lbl122:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object dropGarbage(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof dropGarbage.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ InventoryCleaner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.dropGarbage(this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                if (!this.getDrop()) ** GOTO lbl24
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.shouldOperate($continuation);
                if (v0 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl23:
                // 2 sources

                if (((Boolean)v0).booleanValue()) ** GOTO lbl25
lbl24:
                // 2 sources

                return Unit.INSTANCE;
lbl25:
                // 1 sources

                v1 = this.getMc().thePlayer;
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                thePlayer = v1;
                v2 = thePlayer.openContainer.inventorySlots;
                Intrinsics.checkNotNullExpressionValue(v2, "inventorySlots");
                var3_6 = MathExtensionsKt.shuffled(CollectionsKt.getIndices((Collection)v2), this.getRandomSlot()).iterator();
lbl32:
                // 5 sources

                while (var3_6.hasNext()) {
                    index = ((Number)var3_6.next()).intValue();
                    $continuation.L$0 = this;
                    $continuation.L$1 = thePlayer;
                    $continuation.L$2 = var3_6;
                    $continuation.I$0 = index;
                    $continuation.label = 2;
                    v3 = this.shouldOperate($continuation);
                    if (v3 == var9_4) {
                        return var9_4;
                    }
                    ** GOTO lbl51
                }
                break;
            }
            case 2: {
                index = $continuation.I$0;
                var3_6 = (Iterator)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v3 = $result;
lbl51:
                // 2 sources

                if (!((Boolean)v3).booleanValue()) {
                    return Unit.INSTANCE;
                }
                if (TickedActions.INSTANCE.isTicked(this, index)) ** GOTO lbl32
                stacks = thePlayer.openContainer.getInventory();
                Intrinsics.checkNotNull(stacks);
                if (CollectionsKt.getOrNull(stacks, index) == null || !ItemUtilsKt.hasItemAgePassed(stack, this.getMinItemAge()) || InventoryCleaner.isStackUseful$default(this, stack, stacks, null, false, false, 28, null)) ** GOTO lbl32
                $continuation.L$0 = this;
                $continuation.L$1 = thePlayer;
                $continuation.L$2 = var3_6;
                $continuation.label = 3;
                v4 = InventoryCleaner.click$default(this, index, 1, 4, false, 0, $continuation, 24, null);
                if (v4 != var9_4) ** GOTO lbl32
                return var9_4;
            }
            case 3: {
                var3_6 = (Iterator<T>)$continuation.L$2;
                thePlayer = (EntityPlayerSP)$continuation.L$1;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v4 = $result;
                ** GOTO lbl32
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.label = 4;
        v5 = TickedActions.INSTANCE.awaitTicked(this, $continuation);
        if (v5 == var9_4) {
            return var9_4;
        }
        ** GOTO lbl82
        {
            case 4: {
                ResultKt.throwOnFailure($result);
                v5 = $result;
lbl82:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object click(int var1_1, int var2_2, int var3_3, boolean var4_4, int var5_5, Continuation<? super Unit> $completion) {
        if (!($completion instanceof click.1)) ** GOTO lbl-1000
        var11_7 = $completion;
        if ((var11_7.label & -2147483648) != 0) {
            var11_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ InventoryCleaner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InventoryCleaner.access$click(this.this$0, 0, 0, 0, false, 0, this);
                }
            };
        }
        $result = $continuation.result;
        var12_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $continuation.L$0 = this;
                $continuation.I$0 = slot;
                $continuation.I$1 = button;
                $continuation.I$2 = mode;
                $continuation.Z$0 = allowDuplicates;
                $continuation.I$3 = coerceTo;
                $continuation.label = 1;
                v0 = this.shouldOperate($continuation);
                if (v0 == var12_9) {
                    return var12_9;
                }
                ** GOTO lbl32
            }
            case 1: {
                coerceTo = $continuation.I$3;
                allowDuplicates = $continuation.Z$0;
                mode = $continuation.I$2;
                button = $continuation.I$1;
                slot = $continuation.I$0;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl32:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    InventoryManager.INSTANCE.setInvCleanerCurrentSlot(-1);
                    InventoryManager.INSTANCE.setInvCleanerLastSlot(-1);
                    return Unit.INSTANCE;
                }
                InventoryManager.INSTANCE.setInvCleanerCurrentSlot(slot);
                if (this.getSimulateInventory() || this.getInvOpen()) {
                    InventoryUtils.INSTANCE.setServerOpenInventory(true);
                }
                if (InventoryUtils.INSTANCE.isFirstInventoryClick()) {
                    InventoryUtils.INSTANCE.setFirstInventoryClick(false);
                    $continuation.L$0 = this;
                    $continuation.I$0 = slot;
                    $continuation.I$1 = button;
                    $continuation.I$2 = mode;
                    $continuation.Z$0 = allowDuplicates;
                    $continuation.I$3 = coerceTo;
                    $continuation.label = 2;
                    v1 = DelayKt.delay(this.getStartDelay(), $continuation);
                    if (v1 == var12_9) {
                        return var12_9;
                    }
                }
                ** GOTO lbl61
            }
            case 2: {
                coerceTo = $continuation.I$3;
                allowDuplicates = $continuation.Z$0;
                mode = $continuation.I$2;
                button = $continuation.I$1;
                slot = $continuation.I$0;
                this = (InventoryCleaner)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v1 = $result;
lbl61:
                // 2 sources

                $this$iv = TickedActions.INSTANCE;
                windowId$iv = ((Module)this).getMc().thePlayer.openContainer.windowId;
                $i$f$clickNextTick = false;
                $this$iv.nextTick(this, slot, allowDuplicates != false, new Runnable(this, windowId$iv, slot, button, mode){
                    final /* synthetic */ Module $this_clickNextTick;
                    final /* synthetic */ int $windowId;
                    final /* synthetic */ int $slot;
                    final /* synthetic */ int $button;
                    final /* synthetic */ int $mode;
                    {
                        this.$this_clickNextTick = $receiver;
                        this.$windowId = $windowId;
                        this.$slot = $slot;
                        this.$button = $button;
                        this.$mode = $mode;
                    }

                    public final void run() {
                        ItemStack newStack;
                        PlayerControllerMP playerControllerMP = this.$this_clickNextTick.getMc().playerController;
                        ItemStack itemStack = newStack = playerControllerMP != null ? playerControllerMP.windowClick(this.$windowId, this.$slot, this.$button, this.$mode, this.$this_clickNextTick.getMc().thePlayer) : null;
                        boolean bl = false;
                    }
                });
                InventoryManager.INSTANCE.setHasScheduledInLastLoop(true);
                $continuation.L$0 = null;
                $continuation.label = 3;
                v2 = DelayKt.delay(RangesKt.coerceAtMost(RangesKt.random(this.getDelay(), (Random)Random.Default), coerceTo), $continuation);
                if (v2 == var12_9) {
                    return var12_9;
                }
                ** GOTO lbl77
            }
            case 3: {
                ResultKt.throwOnFailure($result);
                v2 = $result;
lbl77:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object click$default(InventoryCleaner inventoryCleaner, int n, int n2, int n3, boolean bl, int n4, Continuation continuation, int n5, Object object) {
        if ((n5 & 8) != 0) {
            bl = false;
        }
        if ((n5 & 0x10) != 0) {
            n4 = Integer.MAX_VALUE;
        }
        return inventoryCleaner.click(n, n2, n3, bl, n4, continuation);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean canBeSortedTo(int index, @Nullable Item item, @Nullable Integer stacksSize) {
        int n;
        if (!this.getSort()) {
            return false;
        }
        if (stacksSize != null) {
            Integer n2 = InventoryUtils.INSTANCE.toHotbarIndex(index, stacksSize);
            if (n2 == null) return false;
            n = n2;
        } else {
            n = index;
        }
        int index2 = n;
        Map map2 = InventoryCleanerKt.access$getSORTING_TARGETS$p();
        ListValue listValue = ArraysKt.getOrNull(SORTING_VALUES, index2);
        Function1 function1 = (Function1)map2.get(listValue != null ? (String)listValue.get() : null);
        if (function1 == null) return false;
        if ((Boolean)function1.invoke(item) != true) return false;
        return true;
    }

    public static /* synthetic */ boolean canBeSortedTo$default(InventoryCleaner inventoryCleaner, int n, Item item, Integer n2, int n3, Object object) {
        if ((n3 & 4) != 0) {
            n2 = null;
        }
        return inventoryCleaner.canBeSortedTo(n, item, n2);
    }

    public final boolean isStackUseful(@Nullable ItemStack stack, @NotNull List<ItemStack> stacks2, @Nullable Map<ItemStack, ? extends EntityItem> entityStacksMap, boolean noLimits, boolean strictlyBest) {
        Object item;
        Intrinsics.checkNotNullParameter(stacks2, "stacks");
        Object object = stack;
        if (object == null || (object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object object2 = item = object;
        return ArraysKt.contains(InventoryCleanerKt.access$getITEMS_WHITELIST$p(), object2) ? true : (object2 instanceof ItemEnderPearl || object2 instanceof ItemEnchantedBook || object2 instanceof ItemBed ? true : (object2 instanceof ItemFood ? this.isUsefulFood(stack, stacks2, entityStacksMap, noLimits, strictlyBest) : (object2 instanceof ItemBlock ? this.isUsefulBlock(stack, stacks2, entityStacksMap, noLimits, strictlyBest) : (object2 instanceof ItemArmor || object2 instanceof ItemTool || object2 instanceof ItemSword || object2 instanceof ItemBow || object2 instanceof ItemFishingRod || object2 instanceof ItemShears ? this.isUsefulEquipment(stack, stacks2, entityStacksMap) : (object2 instanceof ItemBoat || object2 instanceof ItemMinecart ? !this.getIgnoreVehicles() : (object2 instanceof ItemPotion ? this.isUsefulPotion(stack) : (object2 instanceof ItemBucket ? this.isUsefulBucket(stack, stacks2, entityStacksMap) : (object2 instanceof ItemFlintAndSteel ? this.isUsefulLighter(stack, stacks2, entityStacksMap) : (ArraysKt.contains(InventoryCleanerKt.access$getTHROWABLE_ITEMS$p(), object2) ? this.isUsefulThrowable(stack, stacks2, entityStacksMap, noLimits, strictlyBest) : false)))))))));
    }

    public static /* synthetic */ boolean isStackUseful$default(InventoryCleaner inventoryCleaner, ItemStack itemStack, List list, Map map2, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 4) != 0) {
            map2 = null;
        }
        if ((n & 8) != 0) {
            bl = false;
        }
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        return inventoryCleaner.isStackUseful(itemStack, list, map2, bl, bl2);
    }

    private final boolean isUsefulEquipment(ItemStack stack, List<ItemStack> stacks2, Map<ItemStack, ? extends EntityItem> entityStacksMap) {
        boolean bl;
        Object object = stack;
        if (object == null || (object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object item = object;
        Object object2 = item;
        if (object2 instanceof ItemArmor) {
            bl = ArmorComparatorKt.contains(ArmorComparator.INSTANCE.getBestArmorSet(stacks2, entityStacksMap), stack);
        } else {
            if (object2 instanceof ItemTool) {
                ItemTool itemTool = (ItemTool)item;
                Block blockType = itemTool instanceof ItemAxe ? Blocks.log : (itemTool instanceof ItemPickaxe ? Blocks.stone : Blocks.dirt);
                return this.hasBestParameters(stack, stacks2, entityStacksMap, arg_0 -> InventoryCleaner.isUsefulEquipment$lambda$22(blockType, arg_0));
            }
            if (object2 instanceof ItemFishingRod) {
                int fishingRod;
                Iterable $this$count$iv = stacks2;
                boolean $i$f$count = false;
                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                    v2 = 0;
                } else {
                    int count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        ItemStack it = (ItemStack)element$iv;
                        boolean bl2 = false;
                        ItemStack itemStack = it;
                        if (!((itemStack != null ? itemStack.getItem() : null) instanceof ItemFishingRod) || ++count$iv >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    v2 = fishingRod = count$iv;
                }
                if (fishingRod <= this.getMaxFishingRodStacks()) {
                    return true;
                }
                bl = this.hasBestParameters(stack, stacks2, entityStacksMap, InventoryCleaner::isUsefulEquipment$lambda$24);
            } else {
                bl = object2 instanceof ItemShears ? this.hasBestParameters(stack, stacks2, entityStacksMap, InventoryCleaner::isUsefulEquipment$lambda$25) : (object2 instanceof ItemSword ? this.hasBestParameters(stack, stacks2, entityStacksMap, InventoryCleaner::isUsefulEquipment$lambda$26) : (object2 instanceof ItemBow ? this.hasBestParameters(stack, stacks2, entityStacksMap, InventoryCleaner::isUsefulEquipment$lambda$27) : false));
            }
        }
        return bl;
    }

    static /* synthetic */ boolean isUsefulEquipment$default(InventoryCleaner inventoryCleaner, ItemStack itemStack, List list, Map map2, int n, Object object) {
        if ((n & 4) != 0) {
            map2 = null;
        }
        return inventoryCleaner.isUsefulEquipment(itemStack, list, map2);
    }

    private final boolean isUsefulPotion(ItemStack stack) {
        boolean bl;
        boolean isSplash;
        block7: {
            Object object = stack;
            if (object == null || (object = ((ItemStack)object).getItem()) == null) {
                return false;
            }
            Object item = object;
            if (!(item instanceof ItemPotion)) {
                return false;
            }
            isSplash = ItemUtilsKt.isSplashPotion(stack);
            List<PotionEffect> list = ((ItemPotion)item).getEffects(stack);
            if (list != null) {
                Iterable $this$any$iv = list;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        PotionEffect it = (PotionEffect)element$iv;
                        boolean bl2 = false;
                        if (!ArraysKt.contains(InventoryCleanerKt.getNEGATIVE_EFFECT_IDS(), it.getPotionID())) continue;
                        bl = true;
                        break block7;
                    }
                    bl = false;
                }
            } else {
                return false;
            }
        }
        boolean isHarmful = bl;
        return !isHarmful || !this.getOnlyGoodPotions() && isSplash;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isUsefulLighter(ItemStack stack, List<ItemStack> stacks2, Map<ItemStack, ? extends EntityItem> entityStacksMap) {
        boolean bl;
        ItemStack itemStack = stack;
        Object object = itemStack;
        if (itemStack == null) return false;
        if ((object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object item = object;
        if (!(item instanceof ItemFlintAndSteel)) {
            return false;
        }
        int index = stacks2.indexOf(stack);
        boolean isSorted = this.canBeSortedTo(index, (Item)item, stacks2.size());
        if (isSorted) {
            return true;
        }
        List stacksToIterate = CollectionsKt.toMutableList((Collection)stacks2);
        double distanceSqToItem = 0.0;
        Map<ItemStack, ? extends EntityItem> map2 = entityStacksMap;
        if (!(map2 == null || map2.isEmpty())) {
            EntityItem entityItem = entityStacksMap.get(stack);
            if (entityItem == null) {
                return false;
            }
            distanceSqToItem = this.getMc().thePlayer.getDistanceSqToEntity(entityItem);
            CollectionsKt.addAll((Collection)stacksToIterate, (Iterable)entityStacksMap.keySet());
        }
        Iterable $this$none$iv = CollectionsKt.withIndex(stacksToIterate);
        boolean $i$f$none = false;
        if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
            return true;
        }
        Iterator iterator2 = $this$none$iv.iterator();
        do {
            int otherIndex;
            IndexedValue element$iv;
            if (!iterator2.hasNext()) return true;
            IndexedValue indexedValue = element$iv = iterator2.next();
            boolean bl2 = false;
            int otherIndex2 = indexedValue.component1();
            ItemStack otherStack = (ItemStack)indexedValue.component2();
            if (Intrinsics.areEqual(otherStack, stack)) {
                bl = false;
                continue;
            }
            Object object2 = otherStack;
            if (object2 == null || (object2 = ((ItemStack)object2).getItem()) == null) {
                bl = false;
                continue;
            }
            Object otherItem = object2;
            if (!(otherItem instanceof ItemFlintAndSteel)) {
                bl = false;
                continue;
            }
            int n = otherIndex = otherIndex2 > CollectionsKt.getLastIndex(stacks2) ? -1 : otherIndex2;
            if (index == otherIndex) {
                Map<ItemStack, ? extends EntityItem> map3 = entityStacksMap;
                if (map3 == null || (map3 = map3.get(otherStack)) == null) {
                    bl = false;
                    continue;
                }
                Map<ItemStack, ? extends EntityItem> otherEntityItem = map3;
                if (!(distanceSqToItem > InventoryCleaner.INSTANCE.getMc().thePlayer.getDistanceSqToEntity((Entity)((Object)otherEntityItem)))) return false;
                return true;
            }
            if (INSTANCE.canBeSortedTo(otherIndex, (Item)otherItem, stacks2.size())) return false;
            if (ItemUtilsKt.getTotalDurability(otherStack) > ItemUtilsKt.getTotalDurability(stack)) return false;
            if (otherIndex > index) {
                return false;
            }
            bl = false;
        } while (!bl);
        return false;
    }

    static /* synthetic */ boolean isUsefulLighter$default(InventoryCleaner inventoryCleaner, ItemStack itemStack, List list, Map map2, int n, Object object) {
        if ((n & 4) != 0) {
            map2 = null;
        }
        return inventoryCleaner.isUsefulLighter(itemStack, list, map2);
    }

    private final boolean isUsefulFood(ItemStack stack, List<ItemStack> stacks2, Map<ItemStack, ? extends EntityItem> entityStacksMap, boolean ignoreLimits, boolean strictlyBest) {
        int betterCount;
        Object object = stack;
        if (object == null || (object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object item = object;
        if (!(item instanceof ItemFood)) {
            return false;
        }
        if (ignoreLimits || !this.getLimitStackCounts()) {
            if (!strictlyBest) {
                return true;
            }
        } else if (this.getMaxFoodStacks() == 0) {
            return false;
        }
        float stackSaturation = ((ItemFood)item).getSaturationModifier(stack) * (float)stack.stackSize;
        int index = stacks2.indexOf(stack);
        boolean isSorted = this.canBeSortedTo(index, (Item)item, stacks2.size());
        List stacksToIterate = CollectionsKt.toMutableList((Collection)stacks2);
        double distanceSqToItem = 0.0;
        Map<ItemStack, ? extends EntityItem> map2 = entityStacksMap;
        if (!(map2 == null || map2.isEmpty())) {
            EntityItem entityItem = entityStacksMap.get(stack);
            if (entityItem == null) {
                return false;
            }
            distanceSqToItem = this.getMc().thePlayer.getDistanceSqToEntity(entityItem);
            CollectionsKt.addAll((Collection)stacksToIterate, (Iterable)entityStacksMap.keySet());
        }
        Iterable $this$count$iv = CollectionsKt.withIndex(stacksToIterate);
        boolean $i$f$count = false;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            v2 = 0;
        } else {
            int count$iv = 0;
            Iterator iterator2 = $this$count$iv.iterator();
            while (iterator2.hasNext()) {
                boolean bl;
                IndexedValue element$iv;
                IndexedValue indexedValue = element$iv = iterator2.next();
                boolean bl2 = false;
                int otherIndex = indexedValue.component1();
                ItemStack otherStack = (ItemStack)indexedValue.component2();
                if (Intrinsics.areEqual(stack, otherStack)) {
                    bl = false;
                } else {
                    Object object2 = otherStack;
                    if (object2 == null || (object2 = ((ItemStack)object2).getItem()) == null) {
                        bl = false;
                    } else {
                        Object otherItem = object2;
                        if (!(otherItem instanceof ItemFood)) {
                            bl = false;
                        } else {
                            int otherIndex2 = otherIndex > CollectionsKt.getLastIndex(stacks2) ? -1 : otherIndex;
                            float otherStackSaturation = ((ItemFood)otherItem).getSaturationModifier(otherStack) * (float)otherStack.stackSize;
                            switch (Float.compare(otherStackSaturation, stackSaturation)) {
                                case 1: {
                                    bl = true;
                                    break;
                                }
                                case 0: {
                                    if (index == otherIndex2) {
                                        Map<ItemStack, ? extends EntityItem> map3 = entityStacksMap;
                                        if (map3 == null || (map3 = map3.get(otherStack)) == null) {
                                            bl = false;
                                            break;
                                        }
                                        Map<ItemStack, ? extends EntityItem> otherEntityItem = map3;
                                        if (distanceSqToItem > InventoryCleaner.INSTANCE.getMc().thePlayer.getDistanceSqToEntity((Entity)((Object)otherEntityItem))) {
                                            bl = true;
                                            break;
                                        }
                                        bl = false;
                                        break;
                                    }
                                    boolean isOtherSorted = INSTANCE.canBeSortedTo(otherIndex2, (Item)otherItem, stacks2.size());
                                    if (!isSorted && (isOtherSorted || otherIndex2 > index)) {
                                        bl = true;
                                        break;
                                    }
                                    bl = false;
                                    break;
                                }
                                default: {
                                    bl = false;
                                }
                            }
                        }
                    }
                }
                if (!bl || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            v2 = betterCount = count$iv;
        }
        return strictlyBest ? betterCount == 0 : betterCount < this.getMaxFoodStacks();
    }

    private final boolean isUsefulBlock(ItemStack stack, List<ItemStack> stacks2, Map<ItemStack, ? extends EntityItem> entityStacksMap, boolean ignoreLimits, boolean strictlyBest) {
        int betterCount;
        if (!this.isSuitableBlock(stack)) {
            return false;
        }
        if (ignoreLimits || !this.getLimitStackCounts()) {
            if (!strictlyBest) {
                return true;
            }
        } else if (this.getMaxBlockStacks() == 0) {
            return false;
        }
        int index = stacks2.indexOf(stack);
        ItemStack itemStack = stack;
        Intrinsics.checkNotNull(itemStack);
        boolean isSorted = this.canBeSortedTo(index, itemStack.getItem(), stacks2.size());
        List stacksToIterate = CollectionsKt.toMutableList((Collection)stacks2);
        double distanceSqToItem = 0.0;
        Map<ItemStack, ? extends EntityItem> map2 = entityStacksMap;
        if (!(map2 == null || map2.isEmpty())) {
            EntityItem entityItem = entityStacksMap.get(stack);
            if (entityItem == null) {
                return false;
            }
            distanceSqToItem = this.getMc().thePlayer.getDistanceSqToEntity(entityItem);
            CollectionsKt.addAll((Collection)stacksToIterate, (Iterable)entityStacksMap.keySet());
        }
        Iterable $this$count$iv = CollectionsKt.withIndex(stacksToIterate);
        boolean $i$f$count = false;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            v2 = 0;
        } else {
            int count$iv = 0;
            Iterator iterator2 = $this$count$iv.iterator();
            while (iterator2.hasNext()) {
                boolean bl;
                IndexedValue element$iv;
                IndexedValue indexedValue = element$iv = iterator2.next();
                boolean bl2 = false;
                int otherIndex = indexedValue.component1();
                ItemStack otherStack = (ItemStack)indexedValue.component2();
                if (Intrinsics.areEqual(otherStack, stack) || !INSTANCE.isSuitableBlock(otherStack)) {
                    bl = false;
                } else {
                    int otherIndex2 = otherIndex > CollectionsKt.getLastIndex(stacks2) ? -1 : otherIndex;
                    ItemStack itemStack2 = otherStack;
                    Intrinsics.checkNotNull(itemStack2);
                    switch (Intrinsics.compare(itemStack2.stackSize, stack.stackSize)) {
                        case 1: {
                            bl = true;
                            break;
                        }
                        case 0: {
                            if (index == otherIndex2) {
                                Map<ItemStack, ? extends EntityItem> map3 = entityStacksMap;
                                if (map3 == null || (map3 = map3.get(otherStack)) == null) {
                                    bl = false;
                                    break;
                                }
                                Map<ItemStack, ? extends EntityItem> otherEntityItem = map3;
                                if (distanceSqToItem > InventoryCleaner.INSTANCE.getMc().thePlayer.getDistanceSqToEntity((Entity)((Object)otherEntityItem))) {
                                    bl = true;
                                    break;
                                }
                                bl = false;
                                break;
                            }
                            boolean isOtherSorted = INSTANCE.canBeSortedTo(otherIndex2, otherStack.getItem(), stacks2.size());
                            if (!isSorted && (isOtherSorted || otherIndex2 > index)) {
                                bl = true;
                                break;
                            }
                            bl = false;
                            break;
                        }
                        default: {
                            bl = false;
                        }
                    }
                }
                if (!bl || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            v2 = betterCount = count$iv;
        }
        return strictlyBest ? betterCount == 0 : betterCount < this.getMaxBlockStacks();
    }

    private final boolean isUsefulThrowable(ItemStack stack, List<ItemStack> stacks2, Map<ItemStack, ? extends EntityItem> entityStacksMap, boolean ignoreLimits, boolean strictlyBest) {
        int betterCount;
        Object object = stack;
        if (object == null || (object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object item = object;
        if (!ArraysKt.contains(InventoryCleanerKt.access$getTHROWABLE_ITEMS$p(), item)) {
            return false;
        }
        if (ignoreLimits || !this.getLimitStackCounts()) {
            if (!strictlyBest) {
                return true;
            }
        } else if (this.getMaxBlockStacks() == 0) {
            return false;
        }
        int index = stacks2.indexOf(stack);
        boolean isSorted = this.canBeSortedTo(index, (Item)item, stacks2.size());
        List stacksToIterate = CollectionsKt.toMutableList((Collection)stacks2);
        double distanceSqToItem = 0.0;
        Map<ItemStack, ? extends EntityItem> map2 = entityStacksMap;
        if (!(map2 == null || map2.isEmpty())) {
            EntityItem entityItem = entityStacksMap.get(stack);
            if (entityItem == null) {
                return false;
            }
            distanceSqToItem = this.getMc().thePlayer.getDistanceSqToEntity(entityItem);
            CollectionsKt.addAll((Collection)stacksToIterate, (Iterable)entityStacksMap.keySet());
        }
        Iterable $this$count$iv = CollectionsKt.withIndex(stacksToIterate);
        boolean $i$f$count = false;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            v2 = 0;
        } else {
            int count$iv = 0;
            Iterator iterator2 = $this$count$iv.iterator();
            while (iterator2.hasNext()) {
                boolean bl;
                IndexedValue element$iv;
                IndexedValue indexedValue = element$iv = iterator2.next();
                boolean bl2 = false;
                int otherIndex = indexedValue.component1();
                ItemStack otherStack = (ItemStack)indexedValue.component2();
                if (Intrinsics.areEqual(otherStack, stack)) {
                    bl = false;
                } else {
                    Object object2 = otherStack;
                    if (object2 == null || (object2 = ((ItemStack)object2).getItem()) == null) {
                        bl = false;
                    } else {
                        Object otherItem = object2;
                        if (!ArraysKt.contains(InventoryCleanerKt.access$getTHROWABLE_ITEMS$p(), otherItem)) {
                            bl = false;
                        } else {
                            int otherIndex2 = otherIndex > CollectionsKt.getLastIndex(stacks2) ? -1 : otherIndex;
                            switch (Intrinsics.compare(otherStack.stackSize, stack.stackSize)) {
                                case 1: {
                                    bl = true;
                                    break;
                                }
                                case 0: {
                                    if (index == otherIndex2) {
                                        Map<ItemStack, ? extends EntityItem> map3 = entityStacksMap;
                                        if (map3 == null || (map3 = map3.get(otherStack)) == null) {
                                            bl = false;
                                            break;
                                        }
                                        Map<ItemStack, ? extends EntityItem> otherEntityItem = map3;
                                        if (distanceSqToItem > InventoryCleaner.INSTANCE.getMc().thePlayer.getDistanceSqToEntity((Entity)((Object)otherEntityItem))) {
                                            bl = true;
                                            break;
                                        }
                                        bl = false;
                                        break;
                                    }
                                    boolean isOtherSorted = INSTANCE.canBeSortedTo(otherIndex2, otherStack.getItem(), stacks2.size());
                                    if (!isSorted && (isOtherSorted || otherIndex2 > index)) {
                                        bl = true;
                                        break;
                                    }
                                    bl = false;
                                    break;
                                }
                                default: {
                                    bl = false;
                                }
                            }
                        }
                    }
                }
                if (!bl || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            v2 = betterCount = count$iv;
        }
        return strictlyBest ? betterCount == 0 : betterCount < this.getMaxThrowableStacks();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isUsefulBucket(ItemStack stack, List<ItemStack> stacks2, Map<ItemStack, ? extends EntityItem> entityStacksMap) {
        boolean bl;
        ItemStack itemStack = stack;
        Object object = itemStack;
        if (itemStack == null) return false;
        if ((object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object item = object;
        if (!(item instanceof ItemBucket)) {
            return false;
        }
        int index = stacks2.indexOf(stack);
        boolean isSorted = this.canBeSortedTo(index, (Item)item, stacks2.size());
        if (isSorted) {
            return true;
        }
        List stacksToIterate = CollectionsKt.toMutableList((Collection)stacks2);
        double distanceSqToItem = 0.0;
        Map<ItemStack, ? extends EntityItem> map2 = entityStacksMap;
        if (!(map2 == null || map2.isEmpty())) {
            EntityItem entityItem = entityStacksMap.get(stack);
            if (entityItem == null) {
                return false;
            }
            distanceSqToItem = this.getMc().thePlayer.getDistanceSqToEntity(entityItem);
            CollectionsKt.addAll((Collection)stacksToIterate, (Iterable)entityStacksMap.keySet());
        }
        Iterable $this$none$iv = CollectionsKt.withIndex(stacksToIterate);
        boolean $i$f$none = false;
        if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
            return true;
        }
        Iterator iterator2 = $this$none$iv.iterator();
        do {
            int otherIndex;
            IndexedValue element$iv;
            if (!iterator2.hasNext()) return true;
            IndexedValue indexedValue = element$iv = iterator2.next();
            boolean bl2 = false;
            int otherIndex2 = indexedValue.component1();
            ItemStack otherStack = (ItemStack)indexedValue.component2();
            if (Intrinsics.areEqual(otherStack, stack)) {
                bl = false;
                continue;
            }
            Object object2 = otherStack;
            if (object2 == null || (object2 = ((ItemStack)object2).getItem()) == null) {
                bl = false;
                continue;
            }
            Object otherItem = object2;
            if (!Intrinsics.areEqual(otherItem, item)) {
                bl = false;
                continue;
            }
            int n = otherIndex = otherIndex2 > CollectionsKt.getLastIndex(stacks2) ? -1 : otherIndex2;
            if (index == otherIndex) {
                Map<ItemStack, ? extends EntityItem> map3 = entityStacksMap;
                if (map3 == null || (map3 = map3.get(otherStack)) == null) {
                    bl = false;
                    continue;
                }
                Map<ItemStack, ? extends EntityItem> otherEntityItem = map3;
                if (!(distanceSqToItem > InventoryCleaner.INSTANCE.getMc().thePlayer.getDistanceSqToEntity((Entity)((Object)otherEntityItem)))) return false;
                return true;
            }
            if (INSTANCE.canBeSortedTo(otherIndex, (Item)otherItem, stacks2.size())) return false;
            if (otherIndex > index) {
                return false;
            }
            bl = false;
        } while (!bl);
        return false;
    }

    /*
     * Unable to fully structure code
     */
    private final boolean hasBestParameters(ItemStack stack, List<ItemStack> stacks, Map<ItemStack, ? extends EntityItem> entityStacksMap, Function1<? super ItemStack, Float> parameters) {
        v0 = stack;
        if (v0 == null || (v0 = v0.getItem()) == null) {
            return false;
        }
        item = v0;
        index = stacks.indexOf(stack);
        currentStats = ((Number)parameters.invoke(stack)).floatValue();
        isSorted = this.canBeSortedTo(index, (Item)item, stacks.size());
        stacksToIterate = CollectionsKt.toMutableList((Collection)stacks);
        distanceSqToItem = 0.0;
        var10_11 = entityStacksMap;
        if (!(var10_11 == null || var10_11.isEmpty() != false)) {
            v1 = entityStacksMap.get(stack);
            if (v1 == null) {
                return false;
            }
            distanceSqToItem = this.getMc().thePlayer.getDistanceSqToEntity(v1);
            CollectionsKt.addAll((Collection)stacksToIterate, (Iterable)entityStacksMap.keySet());
        }
        $this$forEachIndexed$iv = stacksToIterate;
        $i$f$forEachIndexed = false;
        index$iv = 0;
        for (T item$iv : $this$forEachIndexed$iv) {
            if ((var15_16 = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            var16_17 = (ItemStack)item$iv;
            otherIndex = var15_16;
            $i$a$-forEachIndexed-InventoryCleaner$hasBestParameters$1 = false;
            v2 = otherStack;
            if (v2 == null || (v2 = v2.getItem()) == null) continue;
            otherItem = v2;
            if (Intrinsics.areEqual(stack, otherStack) || !Intrinsics.areEqual(item.getClass(), otherItem.getClass())) continue;
            otherIndex = otherIndex > CollectionsKt.getLastIndex(stacks) ? -1 : otherIndex;
            otherStats = ((Number)parameters.invoke((ItemStack)otherStack)).floatValue();
            isOtherSorted = InventoryCleaner.INSTANCE.canBeSortedTo(otherIndex, otherItem, stacks.size());
            block0 : switch (Float.compare(otherStats, currentStats)) {
                case 1: {
                    return false;
                }
                case 0: {
                    switch (Intrinsics.compare(ItemUtilsKt.getEnchantmentSum((ItemStack)otherStack), ItemUtilsKt.getEnchantmentSum(stack))) {
                        case 1: {
                            return false;
                        }
                        case 0: {
                            switch (Intrinsics.compare(ItemUtilsKt.getTotalDurability((ItemStack)otherStack), ItemUtilsKt.getTotalDurability(stack))) {
                                case 1: {
                                    return false;
                                }
                                case 0: {
                                    if (index == otherIndex) {
                                        v3 = entityStacksMap;
                                        if (v3 == null || (v3 = v3.get(otherStack)) == null) break block0;
                                        otherEntityItem = v3;
                                        switch (Double.compare(distanceSqToItem, InventoryCleaner.INSTANCE.getMc().thePlayer.getDistanceSqToEntity((Entity)otherEntityItem))) {
                                            case 1: {
                                                return false;
                                            }
                                            case 0: {
                                                return true;
                                            }
                                        }
                                        break block0;
                                    }
                                    if (!isSorted && (isOtherSorted || otherIndex > index)) {
                                        return false;
                                    } else {
                                        ** GOTO lbl58
                                    }
                                }
                            }
                        }
                    }
                }
lbl58:
                // 5 sources

            }
        }
        return true;
    }

    static /* synthetic */ boolean hasBestParameters$default(InventoryCleaner inventoryCleaner, ItemStack itemStack, List list, Map map2, Function1 function1, int n, Object object) {
        if ((n & 4) != 0) {
            map2 = null;
        }
        return inventoryCleaner.hasBestParameters(itemStack, list, map2, function1);
    }

    private final boolean isSuitableBlock(ItemStack stack) {
        Object object = stack;
        if (object == null || (object = ((ItemStack)object).getItem()) == null) {
            return false;
        }
        Object item = object;
        if (item instanceof ItemBlock) {
            Block block = ((ItemBlock)item).getBlock();
            Intrinsics.checkNotNull(block);
            return BlockUtils.INSTANCE.isFullBlock(block) && !block.hasTileEntity() && !(block instanceof BlockWorkbench) && !(block instanceof BlockContainer) && !(block instanceof BlockFalling);
        }
        return false;
    }

    private final Integer getCombinedDurabilityIfBeneficial(ItemStack stack1, ItemStack stack2) {
        int combinedDurability = RangesKt.coerceAtMost(ItemUtilsKt.getDurability(stack1) + ItemUtilsKt.getDurability(stack2) + stack1.getMaxDamage() * 5 / 100, stack1.getMaxDamage());
        return ItemUtilsKt.getTotalDurability(stack1) >= combinedDurability || ItemUtilsKt.getTotalDurability(stack2) >= combinedDurability ? null : Integer.valueOf(combinedDurability);
    }

    private final boolean shouldBeRepaired(ItemStack stack) {
        return stack != null && !ItemUtilsKt.isEmpty(stack) && stack.isItemStackDamageable() && (!stack.isItemEnchanted() || ItemUtilsKt.getEnchantmentCount(stack) == 1 && ItemUtilsKt.getEnchantments(stack).containsKey(Enchantment.unbreaking));
    }

    public final boolean canBeRepairedWithOther(@Nullable ItemStack stack, @NotNull List<ItemStack> stacks2) {
        boolean bl;
        block6: {
            Intrinsics.checkNotNullParameter(stacks2, "stacks");
            if (!this.handleEvents() || !this.getRepairEquipment()) {
                return false;
            }
            Object object = stack;
            if (object == null || (object = ((ItemStack)object).getItem()) == null) {
                return false;
            }
            Object item = object;
            if (!this.shouldBeRepaired(stack)) {
                return false;
            }
            Iterable $this$any$iv = stacks2;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    ItemStack otherStack = (ItemStack)element$iv;
                    boolean bl2 = false;
                    if (!(ItemUtilsKt.isEmpty(otherStack) || Intrinsics.areEqual(otherStack, stack) ? false : (!Intrinsics.areEqual(otherStack.getItem(), item) ? false : INSTANCE.getCombinedDurabilityIfBeneficial(stack, otherStack) != null))) continue;
                    bl = true;
                    break block6;
                }
                bl = false;
            }
        }
        return bl;
    }

    private final ListValue sortChoice(String name, String value) {
        Value<String> value2 = this.choices(name, InventoryCleanerKt.access$getSORTING_KEYS$p(), value, InventoryCleaner::sortChoice$lambda$36).onChange(InventoryCleaner::sortChoice$lambda$39).subjective();
        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type net.ccbluex.avocado.config.ListValue");
        return (ListValue)value2;
    }

    private static final boolean maxBlockStacks_delegate$lambda$0() {
        return INSTANCE.getLimitStackCounts();
    }

    private static final boolean maxFoodStacks_delegate$lambda$1() {
        return INSTANCE.getLimitStackCounts();
    }

    private static final boolean maxThrowableStacks_delegate$lambda$2() {
        return INSTANCE.getLimitStackCounts();
    }

    /*
     * Unable to fully structure code
     */
    private static final Object sortHotbar$searchAndSort(Function1<? super Item, Boolean> var0, Item var1_1, ItemStack var2_2, List<ItemStack> var3_3, int var4_4, boolean var5_5, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof sortHotbar.searchAndSort.1)) ** GOTO lbl-1000
        var13_7 = $completion;
        if ((var13_7.label & -2147483648) != 0) {
            var13_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl((Continuation<? super sortHotbar.searchAndSort.1>)$completion){
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InventoryCleaner.access$sortHotbar$searchAndSort(null, null, null, null, 0, false, this);
                }
            };
        }
        $result = $continuation.result;
        var14_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                if (isRightType.invoke((Item)item).booleanValue()) {
                    Intrinsics.checkNotNull(stacks);
                    if (InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, (ItemStack)stack, (List)stacks, null, false, strictlyBest != false, 12, null)) {
                        return Boxing.boxBoolean(true);
                    }
                }
                var7_10 = ((Iterable)stacks).iterator();
                var8_11 = 0;
                while (var7_10.hasNext()) {
                    otherIndex = var8_11++;
                    otherStack = (ItemStack)var7_10.next();
                    if (TickedActions.INSTANCE.isTicked(InventoryCleaner.INSTANCE, otherIndex)) continue;
                    v0 = otherStack;
                    otherItem = v0 != null ? v0.getItem() : null;
                    if (!isRightType.invoke(otherItem).booleanValue()) continue;
                    Intrinsics.checkNotNull(stacks);
                    if (!InventoryCleaner.isStackUseful$default(InventoryCleaner.INSTANCE, otherStack, (List)stacks, null, false, strictlyBest != false, 12, null) || InventoryCleaner.INSTANCE.canBeSortedTo(otherIndex, otherItem, Boxing.boxInt(stacks.size()))) continue;
                    if (ItemUtilsKt.hasItemAgePassed(otherStack, InventoryCleaner.INSTANCE.getMinItemAge())) {
                        $continuation.label = 1;
                        v1 = InventoryCleaner.click$default(InventoryCleaner.INSTANCE, otherIndex, (int)hotbarIndex, 2, false, 0, $continuation, 24, null);
                        if (v1 == var14_9) {
                            return var14_9;
                        }
                    }
                    ** GOTO lbl37
                }
                break;
            }
            case 1: {
                ResultKt.throwOnFailure($result);
                v1 = $result;
lbl37:
                // 2 sources

                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object sortHotbar$searchAndSort$default(Function1 function1, Item item, ItemStack itemStack, List list, int n, boolean bl, Continuation continuation, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            bl = false;
        }
        return InventoryCleaner.sortHotbar$searchAndSort(function1, item, itemStack, list, n, bl, continuation);
    }

    private static final float isUsefulEquipment$lambda$22(Block $blockType, ItemStack it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getItem().getStrVsBlock(it, $blockType) * (float)ItemUtilsKt.getDurability(it);
    }

    private static final float isUsefulEquipment$lambda$24(ItemStack it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ItemUtilsKt.getDurability(it);
    }

    private static final float isUsefulEquipment$lambda$25(ItemStack it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float f = ItemUtilsKt.getDurability(it);
        Enchantment enchantment = Enchantment.efficiency;
        Intrinsics.checkNotNullExpressionValue(enchantment, "efficiency");
        return f * (float)ItemUtilsKt.getEnchantmentLevel(it, enchantment);
    }

    private static final float isUsefulEquipment$lambda$26(ItemStack it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (float)ItemUtilsKt.getAttackDamage(it);
    }

    private static final float isUsefulEquipment$lambda$27(ItemStack it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Enchantment enchantment = Enchantment.power;
        Intrinsics.checkNotNullExpressionValue(enchantment, "power");
        return ItemUtilsKt.getEnchantmentLevel(it, enchantment);
    }

    private static final boolean sortChoice$lambda$36() {
        return INSTANCE.getSort();
    }

    private static final String sortChoice$lambda$39(String old, String string) {
        block3: {
            ListValue listValue;
            block2: {
                Intrinsics.checkNotNullParameter(old, "old");
                Intrinsics.checkNotNullParameter(string, "new");
                if (!ArraysKt.contains(InventoryCleanerKt.access$getSINGLE_KEYS$p(), string)) break block3;
                ListValue[] listValueArray = SORTING_VALUES;
                int n = listValueArray.length;
                for (int j = 0; j < n; ++j) {
                    ListValue listValue2;
                    ListValue it = listValue2 = listValueArray[j];
                    boolean bl = false;
                    if (!Intrinsics.areEqual(it.get(), string)) continue;
                    listValue = listValue2;
                    break block2;
                }
                listValue = null;
            }
            if (listValue != null) {
                ListValue another = listValue;
                boolean bl = false;
                Value.set$default(another, old, false, 2, null);
                another.setOpenList(true);
                ClientUtilsKt.chat("\u00a78[\u00a79\u00a7lInventoryCleaner\u00a78] \u00a73Value \u00a7a" + another.getName() + "\u00a73 was changed to \u00a7a" + old + "\u00a73 to prevent conflicts.");
            }
        }
        return string;
    }

    public static final /* synthetic */ Object access$shouldOperate(InventoryCleaner $this, Continuation $completion) {
        return $this.shouldOperate($completion);
    }

    public static final /* synthetic */ Object access$click(InventoryCleaner $this, int slot, int button, int mode, boolean allowDuplicates, int coerceTo, Continuation $completion) {
        return $this.click(slot, button, mode, allowDuplicates, coerceTo, $completion);
    }

    public static final /* synthetic */ Object access$sortHotbar$searchAndSort(Function1 isRightType, Item item, ItemStack stack, List stacks2, int hotbarIndex, boolean strictlyBest, Continuation $completion) {
        return InventoryCleaner.sortHotbar$searchAndSort(isRightType, item, stack, stacks2, hotbarIndex, strictlyBest, $completion);
    }

    static {
        Object[] objectArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "drop", "getDrop()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "sort", "getSort()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "delay", "getDelay()Lkotlin/ranges/IntRange;", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "minItemAge", "getMinItemAge()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "limitStackCounts", "getLimitStackCounts()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "maxBlockStacks", "getMaxBlockStacks()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "maxFoodStacks", "getMaxFoodStacks()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "maxThrowableStacks", "getMaxThrowableStacks()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "maxFishingRodStacks", "getMaxFishingRodStacks()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "mergeStacks", "getMergeStacks()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "repairEquipment", "getRepairEquipment()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "invOpen", "getInvOpen()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "simulateInventory", "getSimulateInventory()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "postInventoryCloseDelay", "getPostInventoryCloseDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "autoClose", "getAutoClose()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "startDelay", "getStartDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "closeDelay", "getCloseDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "noMove", "getNoMove()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "noMoveAir", "getNoMoveAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "noMoveGround", "getNoMoveGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "randomSlot", "getRandomSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "ignoreVehicles", "getIgnoreVehicles()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "onlyGoodPotions", "getOnlyGoodPotions()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "highlightSlot", "getHighlightSlot()Z", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "backgroundColor", "getBackgroundColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "borderStrength", "getBorderStrength()I", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "borderColor", "getBorderColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(InventoryCleaner.class, "highlightUseful", "getHighlightUseful()Z", 0))};
        $$delegatedProperties = objectArray;
        INSTANCE = new InventoryCleaner();
        drop$delegate = Configurable.boolean$default(INSTANCE, "Drop", true, null, 4, null).subjective();
        sort$delegate = Configurable.boolean$default(INSTANCE, "Sort", true, null, 4, null).subjective();
        delay$delegate = Configurable.intRange$default(INSTANCE, "Delay", new IntRange(50, 50), new IntRange(0, 1000), null, null, 24, null);
        minItemAge$delegate = Configurable.int$default(INSTANCE, "MinItemAge", 0, new IntRange(0, 2000), null, null, 24, null);
        limitStackCounts$delegate = Configurable.boolean$default(INSTANCE, "LimitStackCounts", true, null, 4, null).subjective();
        maxBlockStacks$delegate = Configurable.int$default(INSTANCE, "MaxBlockStacks", 5, new IntRange(0, 36), null, InventoryCleaner::maxBlockStacks_delegate$lambda$0, 8, null).subjective();
        maxFoodStacks$delegate = Configurable.int$default(INSTANCE, "MaxFoodStacks", 5, new IntRange(0, 36), null, InventoryCleaner::maxFoodStacks_delegate$lambda$1, 8, null).subjective();
        maxThrowableStacks$delegate = Configurable.int$default(INSTANCE, "MaxThrowableStacks", 5, new IntRange(0, 36), null, InventoryCleaner::maxThrowableStacks_delegate$lambda$2, 8, null).subjective();
        maxFishingRodStacks$delegate = Configurable.int$default(INSTANCE, "MaxFishingRodStacks", 1, new IntRange(1, 10), null, null, 24, null).subjective();
        mergeStacks$delegate = Configurable.boolean$default(INSTANCE, "MergeStacks", true, null, 4, null).subjective();
        repairEquipment$delegate = Configurable.boolean$default(INSTANCE, "RepairEquipment", true, null, 4, null).subjective();
        invOpen$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getInvOpenValue());
        simulateInventory$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getSimulateInventoryValue());
        postInventoryCloseDelay$delegate = (IntValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getPostInventoryCloseDelayValue());
        autoClose$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getAutoCloseValue());
        startDelay$delegate = (IntValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getStartDelayValue());
        closeDelay$delegate = (IntValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getCloseDelayValue());
        noMove$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveValue());
        noMoveAir$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveAirValue());
        noMoveGround$delegate = (BoolValue)INSTANCE.unaryPlus((Value)InventoryManager.INSTANCE.getNoMoveGroundValue());
        randomSlot$delegate = Configurable.boolean$default(INSTANCE, "RandomSlot", false, null, 4, null);
        ignoreVehicles$delegate = Configurable.boolean$default(INSTANCE, "IgnoreVehicles", false, null, 4, null).subjective();
        onlyGoodPotions$delegate = Configurable.boolean$default(INSTANCE, "OnlyGoodPotions", false, null, 4, null).subjective();
        highlightSlot$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getHighlightSlotValue());
        backgroundColor$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getBorderColor());
        borderStrength$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getBorderStrength());
        borderColor$delegate = INSTANCE.unaryPlus(InventoryManager.INSTANCE.getBorderColor());
        highlightUseful$delegate = Configurable.boolean$default(INSTANCE, "HighlightUseful", true, null, 4, null).subjective();
        slot1Value = INSTANCE.sortChoice("Slot1", "Sword");
        slot2Value = INSTANCE.sortChoice("Slot2", "Bow");
        slot3Value = INSTANCE.sortChoice("Slot3", "Pickaxe");
        slot4Value = INSTANCE.sortChoice("Slot4", "Axe");
        slot5Value = INSTANCE.sortChoice("Slot5", "Shovel");
        slot6Value = INSTANCE.sortChoice("Slot6", "Food");
        slot7Value = INSTANCE.sortChoice("Slot7", "Throwable");
        slot8Value = INSTANCE.sortChoice("Slot8", "FishingRod");
        slot9Value = INSTANCE.sortChoice("Slot9", "Block");
        objectArray = new ListValue[]{slot1Value, slot2Value, slot3Value, slot4Value, slot5Value, slot6Value, slot7Value, slot8Value, slot9Value};
        SORTING_VALUES = objectArray;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/features/module/modules/player/InventoryCleaner$RepairTriple;", "", "index1", "", "index2", "durability", "<init>", "(III)V", "getIndex1", "()I", "getIndex2", "getDurability", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    private static final class RepairTriple {
        private final int index1;
        private final int index2;
        private final int durability;

        public RepairTriple(int index1, int index2, int durability) {
            this.index1 = index1;
            this.index2 = index2;
            this.durability = durability;
        }

        public final int getIndex1() {
            return this.index1;
        }

        public final int getIndex2() {
            return this.index2;
        }

        public final int getDurability() {
            return this.durability;
        }

        public final int component1() {
            return this.index1;
        }

        public final int component2() {
            return this.index2;
        }

        public final int component3() {
            return this.durability;
        }

        @NotNull
        public final RepairTriple copy(int index1, int index2, int durability) {
            return new RepairTriple(index1, index2, durability);
        }

        public static /* synthetic */ RepairTriple copy$default(RepairTriple repairTriple, int n, int n2, int n3, int n4, Object object) {
            if ((n4 & 1) != 0) {
                n = repairTriple.index1;
            }
            if ((n4 & 2) != 0) {
                n2 = repairTriple.index2;
            }
            if ((n4 & 4) != 0) {
                n3 = repairTriple.durability;
            }
            return repairTriple.copy(n, n2, n3);
        }

        @NotNull
        public String toString() {
            return "RepairTriple(index1=" + this.index1 + ", index2=" + this.index2 + ", durability=" + this.durability + ")";
        }

        public int hashCode() {
            int result2 = Integer.hashCode(this.index1);
            result2 = result2 * 31 + Integer.hashCode(this.index2);
            result2 = result2 * 31 + Integer.hashCode(this.durability);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RepairTriple)) {
                return false;
            }
            RepairTriple repairTriple = (RepairTriple)other;
            if (this.index1 != repairTriple.index1) {
                return false;
            }
            if (this.index2 != repairTriple.index2) {
                return false;
            }
            return this.durability == repairTriple.durability;
        }
    }
}

