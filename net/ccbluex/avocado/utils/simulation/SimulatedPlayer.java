/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.simulation;

import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.features.module.modules.movement.NoJumpDelay;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.simulation.SimulatedPlayerJavaExtensions;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockSoulSand;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.ServersideAttributeMap;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.FoodStats;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u00d8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00d8\u00012\u00020\u0001:\u0002\u00d8\u0001B\u00cd\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u000f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020\u000f\u0012\b\u0010%\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\u0006\u0010(\u001a\u00020\u000f\u0012\u0006\u0010)\u001a\u00020\u0013\u0012\u0006\u0010*\u001a\u00020\u0013\u0012\u0006\u0010+\u001a\u00020\u000f\u0012\u0006\u0010,\u001a\u00020\t\u0012\u0006\u0010-\u001a\u00020\u0013\u0012\u0006\u0010.\u001a\u00020\u0013\u0012\u0006\u0010/\u001a\u00020\t\u0012\u0006\u00100\u001a\u00020\u0013\u0012\u0006\u00101\u001a\u00020\u0013\u0012\u0006\u00102\u001a\u00020\t\u0012\u0006\u00103\u001a\u00020\u000f\u0012\u0006\u00104\u001a\u00020\u000f\u0012\u0006\u00105\u001a\u00020\u000f\u0012\u0006\u00106\u001a\u000207\u00a2\u0006\u0004\b8\u00109J\u0006\u0010j\u001a\u00020kJ\b\u0010l\u001a\u00020kH\u0002J\u0010\u0010m\u001a\u00020k2\u0006\u0010n\u001a\u00020\u000fH\u0002J\b\u0010o\u001a\u00020kH\u0002J\b\u0010p\u001a\u00020\u000fH\u0002J\b\u0010q\u001a\u00020kH\u0002J \u0010r\u001a\u00020k2\u0006\u0010s\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020\u000bH\u0002J\u0010\u0010v\u001a\u00020k2\u0006\u0010w\u001a\u00020\u000fH\u0002J \u0010x\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020\u000bH\u0002J\u0018\u0010y\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020z2\u0006\u00100\u001a\u00020\tH\u0002J\u0010\u0010{\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020zH\u0002J\u0018\u0010|\u001a\u00020k2\u0006\u0010e\u001a\u00020\u00132\u0006\u0010d\u001a\u00020\u0013H\u0002J\u0018\u0010}\u001a\u00020k2\u0006\u0010~\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020\u0013H\u0002J$\u0010\u0080\u0001\u001a\u00020k2\u0007\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0082\u0001\u001a\u00020\u000b2\u0007\u0010\u0083\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u0084\u0001\u001a\u00020\u0005H\u0002J\u0011\u0010\u0085\u0001\u001a\u00020k2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\t\u0010\u0086\u0001\u001a\u00020kH\u0002J\u0012\u0010\u0087\u0001\u001a\u00020k2\u0007\u0010\u0088\u0001\u001a\u00020\tH\u0002J\t\u0010\u0089\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u008a\u0001\u001a\u00020kH\u0002J\u0019\u0010\u008b\u0001\u001a\u00020k2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\t\u0010\u008c\u0001\u001a\u00020\u000fH\u0002J\u001c\u0010\u008d\u0001\u001a\u00020\u000f2\u0007\u0010\u008e\u0001\u001a\u00020\u00052\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0002JH\u0010\u0091\u0001\u001a\u00020\u000f2\u0007\u0010\u0092\u0001\u001a\u00020\t2\u0007\u0010\u0093\u0001\u001a\u00020\t2\u0007\u0010\u0094\u0001\u001a\u00020\t2\u0007\u0010\u0095\u0001\u001a\u00020\t2\u0007\u0010\u0096\u0001\u001a\u00020\t2\u0007\u0010\u0097\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020\u000fH\u0002J\u0013\u0010\u0099\u0001\u001a\u00020k2\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0002J\t\u0010\u009c\u0001\u001a\u00020\u000fH\u0002J\u0007\u0010\u009d\u0001\u001a\u00020\u000fJ$\u0010\u009e\u0001\u001a\u00020k2\u0007\u0010\u009f\u0001\u001a\u00020\u00132\u0007\u0010\u00a0\u0001\u001a\u00020\u00132\u0007\u0010\u00a1\u0001\u001a\u00020\u0013H\u0002J\t\u0010\u00a2\u0001\u001a\u00020kH\u0002J\b\u00105\u001a\u00020\u000fH\u0002J\u0011\u0010\u00a3\u0001\u001a\u00020\u000f2\b\u0010\u00a4\u0001\u001a\u00030\u00a5\u0001J\u0012\u0010\u00a6\u0001\u001a\u00030\u00a7\u00012\b\u0010\u00a4\u0001\u001a\u00030\u00a5\u0001J\t\u0010\u00a8\u0001\u001a\u00020\u0013H\u0002J\t\u0010\u00a9\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u00aa\u0001\u001a\u00020kH\u0002J\t\u0010\u00ab\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u00ac\u0001\u001a\u00020\u000fH\u0002J\u0007\u0010\u00ad\u0001\u001a\u00020\u000fJ\t\u0010\u00ae\u0001\u001a\u00020kH\u0002J!\u0010\u00af\u0001\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020\u000b2\u0006\u0010t\u001a\u00020\u000b2\u0006\u0010u\u001a\u00020\u000bH\u0002J\u0011\u0010\u00b0\u0001\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0016\u0010\u00b1\u0001\u001a\t\u0012\u0004\u0012\u00020\u00050\u00b2\u00012\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u00b3\u0001\u001a\u0005\u0018\u00010\u00b4\u00012\u0007\u0010\u00b5\u0001\u001a\u00020zJ\u0013\u0010\u00b6\u0001\u001a\u00030\u00b7\u00012\u0007\u0010\u00b5\u0001\u001a\u00020zH\u0002J\u001a\u0010\u00b8\u0001\u001a\u00030\u00b7\u00012\u0006\u0010s\u001a\u00020\t2\u0006\u0010u\u001a\u00020\tH\u0002J\u0011\u0010\u00b9\u0001\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020zH\u0002J\t\u0010\u00ba\u0001\u001a\u00020!H\u0002J\u001b\u0010\u00bb\u0001\u001a\u00020\u000f2\u0007\u0010\u00bc\u0001\u001a\u00020!2\u0007\u0010\u00bd\u0001\u001a\u00020\u000fH\u0002J\u0011\u0010\u00be\u0001\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020zH\u0002J\u001a\u0010\u00be\u0001\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020z2\u0007\u0010\u00bf\u0001\u001a\u00020\u000fH\u0002J\"\u0010\u00c0\u0001\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020\t2\u0006\u0010u\u001a\u00020\t2\u0007\u0010\u00c1\u0001\u001a\u00020\u000fH\u0002J!\u0010\u00c2\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u00b2\u00012\u0007\u0010\u00c3\u0001\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J8\u0010\u00c4\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u00b2\u00012\u0007\u0010\u00c3\u0001\u001a\u00020\u001a2\u0007\u0010\u00c5\u0001\u001a\u00020\u00052\u0014\u0010\u00c6\u0001\u001a\u000f\u0012\b\b\u0000\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u00c7\u0001H\u0002J\u001c\u0010\u00c8\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u001a2\u0007\u0010\u00c3\u0001\u001a\u00020\u001aH\u0002J\t\u0010\u00c9\u0001\u001a\u00020\u0013H\u0002J\u0016\u0010\u00ca\u0001\u001a\u00030\u00cb\u00012\n\u0010\u00cc\u0001\u001a\u0005\u0018\u00010\u00cd\u0001H\u0002J\t\u0010\u00ce\u0001\u001a\u00020'H\u0002J2\u0010\u00cf\u0001\u001a\u00020\u000f2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u00012\u0007\u0010\u00d0\u0001\u001a\u00020\u001d2\b\u0010`\u001a\u0004\u0018\u00010z2\b\u0010\u00c3\u0001\u001a\u00030\u00d1\u0001H\u0002J\t\u0010\u00d2\u0001\u001a\u00020kH\u0002J\u0013\u0010\u00d3\u0001\u001a\u00020k2\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0002J\u0007\u0010\u00d4\u0001\u001a\u00020\u000fJ\u0011\u0010\u00d5\u0001\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020zH\u0002J\u0011\u0010\u00d6\u0001\u001a\u00020\u000f2\u0006\u0010`\u001a\u00020zH\u0002J\t\u0010\u00d7\u0001\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bN\u0010K\"\u0004\bO\u0010MR\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010\u0014\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bT\u0010C\"\u0004\bU\u0010ER\u001a\u0010\u0015\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bV\u0010C\"\u0004\bW\u0010ER\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bX\u0010C\"\u0004\bY\u0010ER\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010K\"\u0004\bZ\u0010MR\u001a\u0010\u001f\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010K\"\u0004\b[\u0010MR\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010Q\"\u0004\b]\u0010SR\u000e\u0010*\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010K\"\u0004\b^\u0010MR\u000e\u0010,\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00103\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u0010K\"\u0004\b_\u0010MR\u000e\u00104\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010`\u001a\u00020a8F\u00a2\u0006\u0006\u001a\u0004\bb\u0010cR\u000e\u0010d\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010g\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bh\u0010K\"\u0004\bi\u0010M\u00a8\u0006\u00d9\u0001"}, d2={"Lnet/ccbluex/avocado/utils/simulation/SimulatedPlayer;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "box", "Lnet/minecraft/util/AxisAlignedBB;", "movementInput", "Lnet/minecraft/util/MovementInput;", "jumpTicks", "", "motionZ", "", "motionY", "motionX", "inWater", "", "onGround", "isAirBorne", "rotationYaw", "", "posX", "posY", "posZ", "capabilities", "Lnet/minecraft/entity/player/PlayerCapabilities;", "ridingEntity", "Lnet/minecraft/entity/Entity;", "jumpMovementFactor", "worldObj", "Lnet/minecraft/world/World;", "isCollidedHorizontally", "isCollidedVertically", "worldBorder", "Lnet/minecraft/world/border/WorldBorder;", "chunkProvider", "Lnet/minecraft/world/chunk/IChunkProvider;", "isOutsideBorder", "riddenByEntity", "attributeMap", "Lnet/minecraft/entity/ai/attributes/BaseAttributeMap;", "isSpectator", "fallDistance", "stepHeight", "isCollided", "fire", "distanceWalkedModified", "distanceWalkedOnStepModified", "nextStepDistance", "height", "width", "fireResistance", "isInWeb", "noClip", "isSprinting", "foodStats", "Lnet/minecraft/util/FoodStats;", "<init>", "(Lnet/minecraft/client/entity/EntityPlayerSP;Lnet/minecraft/util/AxisAlignedBB;Lnet/minecraft/util/MovementInput;IDDDZZZFDDDLnet/minecraft/entity/player/PlayerCapabilities;Lnet/minecraft/entity/Entity;FLnet/minecraft/world/World;ZZLnet/minecraft/world/border/WorldBorder;Lnet/minecraft/world/chunk/IChunkProvider;ZLnet/minecraft/entity/Entity;Lnet/minecraft/entity/ai/attributes/BaseAttributeMap;ZFFZIFFIFFIZZZLnet/minecraft/util/FoodStats;)V", "getBox", "()Lnet/minecraft/util/AxisAlignedBB;", "setBox", "(Lnet/minecraft/util/AxisAlignedBB;)V", "getMovementInput", "()Lnet/minecraft/util/MovementInput;", "setMovementInput", "(Lnet/minecraft/util/MovementInput;)V", "getMotionZ", "()D", "setMotionZ", "(D)V", "getMotionY", "setMotionY", "getMotionX", "setMotionX", "getInWater", "()Z", "setInWater", "(Z)V", "getOnGround", "setOnGround", "getRotationYaw", "()F", "setRotationYaw", "(F)V", "getPosX", "setPosX", "getPosY", "setPosY", "getPosZ", "setPosZ", "setCollidedHorizontally", "setCollidedVertically", "getFallDistance", "setFallDistance", "setCollided", "setInWeb", "pos", "Lnet/minecraft/util/Vec3;", "getPos", "()Lnet/minecraft/util/Vec3;", "moveForward", "moveStrafing", "isJumping", "safeWalk", "getSafeWalk", "setSafeWalk", "tick", "", "clientPlayerLivingUpdate", "playerUpdate", "post", "livingEntityUpdate", "onEntityUpdate", "clampPositionFromEntityPlayer", "setPosition", "x", "y", "z", "setSprinting", "state", "pushOutOfBlocks", "isHeadspaceFree", "Lnet/minecraft/util/BlockPos;", "isOpenBlockSpace", "playerSideMoveEntityWithHeading", "livingEntitySideMoveEntityWithHeading", "strafing", "forwards", "moveEntity", "xMotion", "yMotion", "zMotion", "getEntityBoundingBox", "setEntityBoundingBox", "setOnFireFromLava", "setFire", "seconds", "isWet", "doBlockCollisions", "updateFallState", "handleWaterMovement", "handleMaterialAcceleration", "boundingBox", "material", "Lnet/minecraft/block/material/Material;", "isAreaLoaded", "minX", "minY", "minZ", "maxX", "maxY", "maxZ", "idfk", "onEntityCollidedWithBlock", "block", "Lnet/minecraft/block/Block;", "canTriggerWalking", "isOnLadder", "moveFlying", "strafe", "forward", "friction", "jump", "isPotionActive", "potion", "Lnet/minecraft/potion/Potion;", "getActivePotionEffect", "Lnet/minecraft/potion/PotionEffect;", "getJumpUpwardsMotion", "isInWater", "updateLivingEntityInput", "isServerWorld", "isMovementBlocked", "isInLava", "updateAITick", "isOffsetPositionInLiquid", "isLiquidPresentInAABB", "getCollidingBoundingBoxes", "", "getBlockState", "Lnet/minecraft/block/state/IBlockState;", "blockPos", "getChunkFromBlockCoords", "Lnet/minecraft/world/chunk/Chunk;", "getChunkFromChunkCoords", "isValid", "getWorldBorder", "isInsideBorder", "border", "insideBorder", "isBlockLoaded", "check2", "isChunkLoaded", "flag", "getEntitiesWithinAABBExcludingEntity", "entity", "getEntitiesInAABBexcluding", "bb", "predicate", "Lcom/google/common/base/Predicate;", "getCollisionBox", "getAIMoveSpeed", "getEntityAttribute", "Lnet/minecraft/entity/ai/attributes/IAttributeInstance;", "iAttribute", "Lnet/minecraft/entity/ai/attributes/IAttribute;", "getAttributeMap", "isLivingOnLadder", "world", "Lnet/minecraft/entity/EntityLivingBase;", "resetPositionToBB", "onLanded", "isSneaking", "isRainingAt", "canSeeSky", "isPushedByWater", "Companion", "Avocado"})
public final class SimulatedPlayer
implements MinecraftInstance {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final EntityPlayerSP player;
    @NotNull
    private AxisAlignedBB box;
    @NotNull
    private MovementInput movementInput;
    private int jumpTicks;
    private double motionZ;
    private double motionY;
    private double motionX;
    private boolean inWater;
    private boolean onGround;
    private boolean isAirBorne;
    private float rotationYaw;
    private double posX;
    private double posY;
    private double posZ;
    @NotNull
    private final PlayerCapabilities capabilities;
    @Nullable
    private final Entity ridingEntity;
    private float jumpMovementFactor;
    @NotNull
    private final World worldObj;
    private boolean isCollidedHorizontally;
    private boolean isCollidedVertically;
    @NotNull
    private final WorldBorder worldBorder;
    @NotNull
    private final IChunkProvider chunkProvider;
    private boolean isOutsideBorder;
    @Nullable
    private Entity riddenByEntity;
    @Nullable
    private BaseAttributeMap attributeMap;
    private final boolean isSpectator;
    private float fallDistance;
    private final float stepHeight;
    private boolean isCollided;
    private int fire;
    private float distanceWalkedModified;
    private float distanceWalkedOnStepModified;
    private int nextStepDistance;
    private final float height;
    private final float width;
    private final int fireResistance;
    private boolean isInWeb;
    private boolean noClip;
    private boolean isSprinting;
    @NotNull
    private final FoodStats foodStats;
    private float moveForward;
    private float moveStrafing;
    private boolean isJumping;
    private boolean safeWalk;
    private static final float SPEED_IN_AIR = 0.02f;

    public SimulatedPlayer(@NotNull EntityPlayerSP player, @NotNull AxisAlignedBB box, @NotNull MovementInput movementInput, int jumpTicks, double motionZ, double motionY, double motionX, boolean inWater, boolean onGround, boolean isAirBorne, float rotationYaw, double posX, double posY, double posZ, @NotNull PlayerCapabilities capabilities, @Nullable Entity ridingEntity, float jumpMovementFactor, @NotNull World worldObj, boolean isCollidedHorizontally, boolean isCollidedVertically, @NotNull WorldBorder worldBorder, @NotNull IChunkProvider chunkProvider, boolean isOutsideBorder, @Nullable Entity riddenByEntity, @Nullable BaseAttributeMap attributeMap, boolean isSpectator, float fallDistance, float stepHeight, boolean isCollided, int fire, float distanceWalkedModified, float distanceWalkedOnStepModified, int nextStepDistance, float height, float width, int fireResistance, boolean isInWeb, boolean noClip, boolean isSprinting, @NotNull FoodStats foodStats) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(box, "box");
        Intrinsics.checkNotNullParameter(movementInput, "movementInput");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(worldObj, "worldObj");
        Intrinsics.checkNotNullParameter(worldBorder, "worldBorder");
        Intrinsics.checkNotNullParameter(chunkProvider, "chunkProvider");
        Intrinsics.checkNotNullParameter(foodStats, "foodStats");
        this.player = player;
        this.box = box;
        this.movementInput = movementInput;
        this.jumpTicks = jumpTicks;
        this.motionZ = motionZ;
        this.motionY = motionY;
        this.motionX = motionX;
        this.inWater = inWater;
        this.onGround = onGround;
        this.isAirBorne = isAirBorne;
        this.rotationYaw = rotationYaw;
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
        this.capabilities = capabilities;
        this.ridingEntity = ridingEntity;
        this.jumpMovementFactor = jumpMovementFactor;
        this.worldObj = worldObj;
        this.isCollidedHorizontally = isCollidedHorizontally;
        this.isCollidedVertically = isCollidedVertically;
        this.worldBorder = worldBorder;
        this.chunkProvider = chunkProvider;
        this.isOutsideBorder = isOutsideBorder;
        this.riddenByEntity = riddenByEntity;
        this.attributeMap = attributeMap;
        this.isSpectator = isSpectator;
        this.fallDistance = fallDistance;
        this.stepHeight = stepHeight;
        this.isCollided = isCollided;
        this.fire = fire;
        this.distanceWalkedModified = distanceWalkedModified;
        this.distanceWalkedOnStepModified = distanceWalkedOnStepModified;
        this.nextStepDistance = nextStepDistance;
        this.height = height;
        this.width = width;
        this.fireResistance = fireResistance;
        this.isInWeb = isInWeb;
        this.noClip = noClip;
        this.isSprinting = isSprinting;
        this.foodStats = foodStats;
    }

    @NotNull
    public final AxisAlignedBB getBox() {
        return this.box;
    }

    public final void setBox(@NotNull AxisAlignedBB axisAlignedBB) {
        Intrinsics.checkNotNullParameter(axisAlignedBB, "<set-?>");
        this.box = axisAlignedBB;
    }

    @NotNull
    public final MovementInput getMovementInput() {
        return this.movementInput;
    }

    public final void setMovementInput(@NotNull MovementInput movementInput) {
        Intrinsics.checkNotNullParameter(movementInput, "<set-?>");
        this.movementInput = movementInput;
    }

    public final double getMotionZ() {
        return this.motionZ;
    }

    public final void setMotionZ(double d2) {
        this.motionZ = d2;
    }

    public final double getMotionY() {
        return this.motionY;
    }

    public final void setMotionY(double d2) {
        this.motionY = d2;
    }

    public final double getMotionX() {
        return this.motionX;
    }

    public final void setMotionX(double d2) {
        this.motionX = d2;
    }

    public final boolean getInWater() {
        return this.inWater;
    }

    public final void setInWater(boolean bl) {
        this.inWater = bl;
    }

    public final boolean getOnGround() {
        return this.onGround;
    }

    public final void setOnGround(boolean bl) {
        this.onGround = bl;
    }

    public final float getRotationYaw() {
        return this.rotationYaw;
    }

    public final void setRotationYaw(float f) {
        this.rotationYaw = f;
    }

    public final double getPosX() {
        return this.posX;
    }

    public final void setPosX(double d2) {
        this.posX = d2;
    }

    public final double getPosY() {
        return this.posY;
    }

    public final void setPosY(double d2) {
        this.posY = d2;
    }

    public final double getPosZ() {
        return this.posZ;
    }

    public final void setPosZ(double d2) {
        this.posZ = d2;
    }

    public final boolean isCollidedHorizontally() {
        return this.isCollidedHorizontally;
    }

    public final void setCollidedHorizontally(boolean bl) {
        this.isCollidedHorizontally = bl;
    }

    public final boolean isCollidedVertically() {
        return this.isCollidedVertically;
    }

    public final void setCollidedVertically(boolean bl) {
        this.isCollidedVertically = bl;
    }

    public final float getFallDistance() {
        return this.fallDistance;
    }

    public final void setFallDistance(float f) {
        this.fallDistance = f;
    }

    public final boolean isCollided() {
        return this.isCollided;
    }

    public final void setCollided(boolean bl) {
        this.isCollided = bl;
    }

    public final boolean isInWeb() {
        return this.isInWeb;
    }

    public final void setInWeb(boolean bl) {
        this.isInWeb = bl;
    }

    @NotNull
    public final Vec3 getPos() {
        return new Vec3(this.posX, this.posY, this.posZ);
    }

    public final boolean getSafeWalk() {
        return this.safeWalk;
    }

    public final void setSafeWalk(boolean bl) {
        this.safeWalk = bl;
    }

    public final void tick() {
        if (!this.onEntityUpdate() || this.player.isRiding()) {
            return;
        }
        this.playerUpdate(false);
        this.clientPlayerLivingUpdate();
        this.playerUpdate(true);
    }

    private final void clientPlayerLivingUpdate() {
        this.pushOutOfBlocks(this.posX - (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + (double)this.width * 0.35);
        this.pushOutOfBlocks(this.posX - (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - (double)this.width * 0.35);
        this.pushOutOfBlocks(this.posX + (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ - (double)this.width * 0.35);
        this.pushOutOfBlocks(this.posX + (double)this.width * 0.35, this.getEntityBoundingBox().minY + 0.5, this.posZ + (double)this.width * 0.35);
        boolean flag3 = (float)this.foodStats.getFoodLevel() > 6.0f || this.capabilities.allowFlying;
        double f = 0.8;
        boolean shouldSprint = this.player.isSprinting();
        if (this.onGround && (double)this.movementInput.moveForward >= f && !this.isSprinting() && flag3 && !this.player.isUsingItem()) {
            Potion potion = Potion.blindness;
            Intrinsics.checkNotNullExpressionValue(potion, "blindness");
            if (!this.isPotionActive(potion) && shouldSprint) {
                this.setSprinting(true);
            }
        }
        if (!this.isSprinting() && (double)this.movementInput.moveForward >= f && flag3 && !this.player.isUsingItem()) {
            Potion potion = Potion.blindness;
            Intrinsics.checkNotNullExpressionValue(potion, "blindness");
            if (!this.isPotionActive(potion) && shouldSprint) {
                this.setSprinting(true);
            }
        }
        if (this.movementInput.sneak) {
            this.setSprinting(false);
        }
        if (this.isSprinting() && ((double)this.movementInput.moveForward < 0.8 || this.isCollidedHorizontally || !flag3)) {
            this.setSprinting(false);
        }
        if (this.capabilities.allowFlying && this.getMc().playerController.isSpectatorMode() && !this.capabilities.isFlying) {
            this.capabilities.isFlying = true;
        }
        if (this.capabilities.isFlying) {
            if (this.movementInput.sneak) {
                this.motionY -= (double)(this.capabilities.getFlySpeed() * 3.0f);
            }
            if (this.movementInput.jump) {
                this.motionY += (double)(this.capabilities.getFlySpeed() * 3.0f);
            }
        }
        this.livingEntityUpdate();
    }

    private final void playerUpdate(boolean post2) {
        if (!post2) {
            this.noClip = this.isSpectator;
            if (this.isSpectator) {
                this.onGround = false;
            }
        } else {
            this.clampPositionFromEntityPlayer();
        }
    }

    private final void livingEntityUpdate() {
        if (this.jumpTicks > 0) {
            this.jumpTicks += -1;
        }
        if (Math.abs(this.motionX) < 0.005) {
            this.motionX = 0.0;
        }
        if (Math.abs(this.motionY) < 0.005) {
            this.motionY = 0.0;
        }
        if (Math.abs(this.motionZ) < 0.005) {
            this.motionZ = 0.0;
        }
        if (this.isMovementBlocked()) {
            this.isJumping = false;
            this.moveStrafing = 0.0f;
            this.moveForward = 0.0f;
        } else if (this.isServerWorld()) {
            this.updateLivingEntityInput();
        }
        if (this.isJumping) {
            if (this.isInWater() || this.isInLava()) {
                this.updateAITick();
            } else if (this.onGround && this.jumpTicks == 0) {
                this.jump();
                if (NoJumpDelay.INSTANCE.handleEvents()) {
                    this.jumpTicks = 10;
                }
            }
        } else {
            this.jumpTicks = 0;
        }
        this.moveStrafing *= 0.98f;
        this.moveForward *= 0.98f;
        this.playerSideMoveEntityWithHeading(this.moveStrafing, this.moveForward);
        this.jumpMovementFactor = 0.02f;
        if (this.isSprinting()) {
            this.jumpMovementFactor = (float)((double)this.jumpMovementFactor + 0.005999999865889549);
        }
        if (this.onGround && this.capabilities.isFlying && !this.isSpectator) {
            this.capabilities.isFlying = false;
        }
    }

    private final boolean onEntityUpdate() {
        this.handleWaterMovement();
        if (this.worldObj.isRemote) {
            this.fire = 0;
        } else if (this.fire > 0) {
            this.fire += -1;
        }
        if (this.isInLava()) {
            this.setOnFireFromLava();
            this.fallDistance *= 0.5f;
        }
        return !(this.posY < -64.0);
    }

    private final void clampPositionFromEntityPlayer() {
        double d3 = MathHelper.clamp_double(this.posX, -2.9999999E7, 2.9999999E7);
        double d4 = MathHelper.clamp_double(this.posZ, -2.9999999E7, 2.9999999E7);
        if (!(d3 == this.posX) || !(d4 == this.posZ)) {
            this.setPosition(d3, this.posY, d4);
        }
    }

    private final void setPosition(double x, double y, double z) {
        this.posX = x;
        this.posY = y;
        this.posZ = z;
        float f = this.width / 2.0f;
        float f1 = this.height;
        this.setEntityBoundingBox(new AxisAlignedBB(x - (double)f, y, z - (double)f, x + (double)f, y + (double)f1, z + (double)f));
    }

    private final void setSprinting(boolean state) {
        this.isSprinting = state;
    }

    private final boolean pushOutOfBlocks(double x, double y, double z) {
        boolean bl;
        if (this.noClip) {
            bl = false;
        } else {
            boolean inTranslucentBlock;
            BlockPos blockPos = new BlockPos(x, y, z);
            double d0 = x - (double)blockPos.getX();
            double d1 = z - (double)blockPos.getZ();
            int entHeight = RangesKt.coerceAtLeast((int)Math.ceil(this.height), 1);
            boolean bl2 = inTranslucentBlock = !this.isHeadspaceFree(blockPos, entHeight);
            if (inTranslucentBlock) {
                int i2 = -1;
                double d2 = 9999.0;
                BlockPos blockPos2 = blockPos.west();
                Intrinsics.checkNotNullExpressionValue(blockPos2, "west(...)");
                if (this.isHeadspaceFree(blockPos2, entHeight) && d0 < d2) {
                    d2 = d0;
                    i2 = 0;
                }
                BlockPos blockPos3 = blockPos.east();
                Intrinsics.checkNotNullExpressionValue(blockPos3, "east(...)");
                if (this.isHeadspaceFree(blockPos3, entHeight) && 1.0 - d0 < d2) {
                    d2 = 1.0 - d0;
                    i2 = 1;
                }
                BlockPos blockPos4 = blockPos.north();
                Intrinsics.checkNotNullExpressionValue(blockPos4, "north(...)");
                if (this.isHeadspaceFree(blockPos4, entHeight) && d1 < d2) {
                    d2 = d1;
                    i2 = 4;
                }
                BlockPos blockPos5 = blockPos.south();
                Intrinsics.checkNotNullExpressionValue(blockPos5, "south(...)");
                if (this.isHeadspaceFree(blockPos5, entHeight) && 1.0 - d1 < d2) {
                    i2 = 5;
                }
                float f = 0.1f;
                if (i2 == 0) {
                    this.motionX = -f;
                }
                if (i2 == 1) {
                    this.motionX = f;
                }
                if (i2 == 4) {
                    this.motionZ = -f;
                }
                if (i2 == 5) {
                    this.motionZ = f;
                }
            }
            bl = false;
        }
        return bl;
    }

    private final boolean isHeadspaceFree(BlockPos pos, int height) {
        for (int y = 0; y < height; ++y) {
            BlockPos blockPos = pos.add(0, y, 0);
            Intrinsics.checkNotNullExpressionValue(blockPos, "add(...)");
            if (this.isOpenBlockSpace(blockPos)) continue;
            return false;
        }
        return true;
    }

    private final boolean isOpenBlockSpace(BlockPos pos) {
        Object object = this.getBlockState(pos);
        return object != null && (object = object.getBlock()) != null ? !((Block)object).isNormalCube() : false;
    }

    private final void playerSideMoveEntityWithHeading(float moveStrafing, float moveForward) {
        if (this.capabilities.isFlying && this.ridingEntity == null) {
            double d3 = this.motionY;
            float f = this.jumpMovementFactor;
            this.jumpMovementFactor = this.capabilities.getFlySpeed() * (float)(this.isSprinting() ? 2 : 1);
            this.livingEntitySideMoveEntityWithHeading(moveStrafing, moveForward);
            this.motionY = d3 * 0.6;
            this.jumpMovementFactor = f;
        } else {
            this.livingEntitySideMoveEntityWithHeading(moveStrafing, moveForward);
        }
    }

    private final void livingEntitySideMoveEntityWithHeading(float strafing, float forwards) {
        double d0 = 0.0;
        float f3 = 0.0f;
        if (this.isServerWorld()) {
            float f5 = 0.0f;
            float f6 = 0.0f;
            if (!this.isInWater() || this.capabilities.isFlying) {
                if (this.isInLava() && !this.capabilities.isFlying) {
                    d0 = this.posY;
                    this.moveFlying(strafing, forwards, 0.02f);
                    this.moveEntity(this.motionX, this.motionY, this.motionZ);
                    this.motionX *= 0.5;
                    this.motionY *= 0.5;
                    this.motionZ *= 0.5;
                    this.motionY -= 0.02;
                    if (this.isCollidedHorizontally && this.isOffsetPositionInLiquid(this.motionX, this.motionY + (double)0.6f - this.posY + d0, this.motionZ)) {
                        this.motionY = 0.3f;
                    }
                } else {
                    float f4 = 0.91f;
                    if (this.onGround) {
                        f4 = this.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)this.posX), (int)(MathHelper.floor_double((double)this.getEntityBoundingBox().minY) - 1), (int)MathHelper.floor_double((double)this.posZ))).getBlock().slipperiness * 0.91f;
                    }
                    float f = 0.16277136f / (f4 * f4 * f4);
                    f5 = this.onGround ? this.getAIMoveSpeed() * f : this.jumpMovementFactor;
                    this.moveFlying(strafing, forwards, f5);
                    f4 = 0.91f;
                    if (this.onGround) {
                        f4 = this.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)this.posX), (int)(MathHelper.floor_double((double)this.getEntityBoundingBox().minY) - 1), (int)MathHelper.floor_double((double)this.posZ))).getBlock().slipperiness * 0.91f;
                    }
                    if (this.isOnLadder()) {
                        boolean flag;
                        f6 = 0.15f;
                        this.motionX = MathHelper.clamp_double(this.motionX, -f6, f6);
                        this.motionZ = MathHelper.clamp_double(this.motionZ, -f6, f6);
                        this.fallDistance = 0.0f;
                        if (this.motionY < -0.15) {
                            this.motionY = -0.15;
                        }
                        if ((flag = this.isSneaking()) && this.motionY < 0.0) {
                            this.motionY = 0.0;
                        }
                    }
                    this.moveEntity(this.motionX, this.motionY, this.motionZ);
                    if (this.isCollidedHorizontally && this.isOnLadder()) {
                        this.motionY = 0.2;
                    }
                    this.motionY = !(!this.worldObj.isRemote || this.worldObj.isBlockLoaded(new BlockPos((int)this.posX, 0, (int)this.posZ)) && this.worldObj.getChunkFromBlockCoords(new BlockPos((int)this.posX, 0, (int)this.posZ)).isLoaded()) ? (this.posY > 0.0 ? -0.1 : 0.0) : (this.motionY -= 0.08);
                    this.motionY *= (double)0.98f;
                    this.motionX *= (double)f4;
                    this.motionZ *= (double)f4;
                }
            } else {
                d0 = this.posY;
                f5 = 0.8f;
                f6 = 0.02f;
                f3 = EnchantmentHelper.getDepthStriderModifier(this.player);
                if (f3 > 3.0f) {
                    f3 = 3.0f;
                }
                if (!this.onGround) {
                    f3 *= 0.5f;
                }
                if (f3 > 0.0f) {
                    f5 += (0.54600006f - f5) * f3 / 3.0f;
                    f6 += (this.getAIMoveSpeed() * 1.0f - f6) * f3 / 3.0f;
                }
                this.moveFlying(strafing, forwards, f6);
                this.moveEntity(this.motionX, this.motionY, this.motionZ);
                this.motionX *= (double)f5;
                this.motionY *= (double)0.8f;
                this.motionZ *= (double)f5;
                this.motionY -= 0.02;
                if (this.isCollidedHorizontally && this.isOffsetPositionInLiquid(this.motionX, this.motionY + (double)0.6f - this.posY + d0, this.motionZ)) {
                    this.motionY = 0.3f;
                }
            }
        }
    }

    private final void moveEntity(double xMotion, double yMotion, double zMotion) {
        double velocityX = xMotion;
        double velocityY = yMotion;
        double velocityZ = zMotion;
        if (this.noClip) {
            AxisAlignedBB axisAlignedBB = this.getEntityBoundingBox().offset(velocityX, velocityY, velocityZ);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "offset(...)");
            this.setEntityBoundingBox(axisAlignedBB);
            this.resetPositionToBB();
        } else {
            Block block;
            boolean flag;
            double d0 = this.posX;
            double d1 = this.posY;
            double d2 = this.posZ;
            if (this.isInWeb) {
                this.isInWeb = false;
                velocityX *= 0.25;
                velocityY *= (double)0.05f;
                velocityZ *= 0.25;
                this.motionX = 0.0;
                this.motionY = 0.0;
                this.motionZ = 0.0;
            }
            double d3 = 0.0;
            d3 = velocityX;
            double d4 = velocityY;
            double d5 = 0.0;
            d5 = velocityZ;
            boolean bl = flag = this.onGround && (this.isSneaking() || this.safeWalk);
            if (flag) {
                Pair<Double, Double> pair;
                Pair<Double, Double> $this$moveEntity_u24lambda_u240 = pair = new SimulatedPlayerJavaExtensions().checkForCollision(this, velocityX, velocityZ);
                boolean bl2 = false;
                d3 = ((Number)$this$moveEntity_u24lambda_u240.getLeft()).doubleValue();
                d5 = ((Number)$this$moveEntity_u24lambda_u240.getRight()).doubleValue();
            }
            List<AxisAlignedBB> list1 = this.worldObj.getCollidingBoundingBoxes(this.player, this.getEntityBoundingBox().addCoord(velocityX, velocityY, velocityZ));
            AxisAlignedBB axisalignedbb = this.getEntityBoundingBox();
            for (AxisAlignedBB axisAlignedBB : list1) {
                velocityY = axisAlignedBB.calculateYOffset(this.getEntityBoundingBox(), velocityY);
            }
            AxisAlignedBB axisAlignedBB = this.getEntityBoundingBox().offset(0.0, velocityY, 0.0);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "offset(...)");
            this.setEntityBoundingBox(axisAlignedBB);
            boolean flag1 = this.onGround || !(d4 == velocityY) && d4 < 0.0;
            for (AxisAlignedBB axisalignedbb2 : list1) {
                velocityX = axisalignedbb2.calculateXOffset(this.getEntityBoundingBox(), velocityX);
            }
            AxisAlignedBB axisAlignedBB2 = this.getEntityBoundingBox().offset(velocityX, 0.0, 0.0);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB2, "offset(...)");
            this.setEntityBoundingBox(axisAlignedBB2);
            for (AxisAlignedBB axisalignedbb13 : list1) {
                velocityZ = axisalignedbb13.calculateZOffset(this.getEntityBoundingBox(), velocityZ);
            }
            AxisAlignedBB axisAlignedBB3 = this.getEntityBoundingBox().offset(0.0, 0.0, velocityZ);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB3, "offset(...)");
            this.setEntityBoundingBox(axisAlignedBB3);
            if (this.stepHeight > 0.0f && flag1 && (!(d3 == velocityX) || !(d5 == velocityZ))) {
                double d6 = velocityX;
                double d7 = velocityY;
                double d8 = velocityZ;
                AxisAlignedBB axisalignedbb3 = this.getEntityBoundingBox();
                this.setEntityBoundingBox(axisalignedbb);
                velocityY = this.stepHeight;
                List<AxisAlignedBB> list = this.worldObj.getCollidingBoundingBoxes(this.player, this.getEntityBoundingBox().addCoord(d3, velocityY, d5));
                AxisAlignedBB axisalignedbb4 = this.getEntityBoundingBox();
                AxisAlignedBB axisalignedbb5 = axisalignedbb4.addCoord(d3, 0.0, d5);
                double d9 = velocityY;
                for (AxisAlignedBB axisalignedbb6 : list) {
                    d9 = axisalignedbb6.calculateYOffset(axisalignedbb5, d9);
                }
                axisalignedbb4 = axisalignedbb4.offset(0.0, d9, 0.0);
                double d15 = d3;
                for (AxisAlignedBB axisalignedbb7 : list) {
                    d15 = axisalignedbb7.calculateXOffset(axisalignedbb4, d15);
                }
                axisalignedbb4 = axisalignedbb4.offset(d15, 0.0, 0.0);
                double d16 = d5;
                for (AxisAlignedBB axisalignedbb8 : list) {
                    d16 = axisalignedbb8.calculateZOffset(axisalignedbb4, d16);
                }
                axisalignedbb4 = axisalignedbb4.offset(0.0, 0.0, d16);
                AxisAlignedBB axisalignedbb14 = this.getEntityBoundingBox();
                double d17 = velocityY;
                for (AxisAlignedBB axisalignedbb9 : list) {
                    d17 = axisalignedbb9.calculateYOffset(axisalignedbb14, d17);
                }
                axisalignedbb14 = axisalignedbb14.offset(0.0, d17, 0.0);
                double d18 = d3;
                for (AxisAlignedBB axisalignedbb10 : list) {
                    d18 = axisalignedbb10.calculateXOffset(axisalignedbb14, d18);
                }
                axisalignedbb14 = axisalignedbb14.offset(d18, 0.0, 0.0);
                double d19 = d5;
                for (AxisAlignedBB axisalignedbb11 : list) {
                    d19 = axisalignedbb11.calculateZOffset(axisalignedbb14, d19);
                }
                axisalignedbb14 = axisalignedbb14.offset(0.0, 0.0, d19);
                double d20 = d15 * d15 + d16 * d16;
                double d10 = d18 * d18 + d19 * d19;
                if (d20 > d10) {
                    velocityX = d15;
                    velocityZ = d16;
                    velocityY = -d9;
                    this.setEntityBoundingBox(axisalignedbb4);
                } else {
                    velocityX = d18;
                    velocityZ = d19;
                    velocityY = -d17;
                    this.setEntityBoundingBox(axisalignedbb14);
                }
                for (AxisAlignedBB axisalignedbb12 : list) {
                    velocityY = axisalignedbb12.calculateYOffset(this.getEntityBoundingBox(), velocityY);
                }
                AxisAlignedBB axisAlignedBB4 = this.getEntityBoundingBox().offset(0.0, velocityY, 0.0);
                Intrinsics.checkNotNullExpressionValue(axisAlignedBB4, "offset(...)");
                this.setEntityBoundingBox(axisAlignedBB4);
                if (d6 * d6 + d8 * d8 >= velocityX * velocityX + velocityZ * velocityZ) {
                    velocityX = d6;
                    velocityY = d7;
                    velocityZ = d8;
                    this.setEntityBoundingBox(axisalignedbb3);
                }
            }
            this.resetPositionToBB();
            this.isCollidedHorizontally = !(d3 == velocityX) || !(d5 == velocityZ);
            this.isCollidedVertically = !(d4 == velocityY);
            this.onGround = this.isCollidedVertically && d4 < 0.0;
            this.isCollided = this.isCollidedHorizontally || this.isCollidedVertically;
            int n = MathHelper.floor_double(this.posX);
            int j = MathHelper.floor_double(this.posY - (double)0.2f);
            int k = MathHelper.floor_double(this.posZ);
            BlockPos blockPos = new BlockPos(n, j, k);
            Block block1 = this.worldObj.getBlockState(blockPos).getBlock();
            if (block1.getMaterial() == Material.air && ((block = this.worldObj.getBlockState(blockPos.down()).getBlock()) instanceof BlockFence || block instanceof BlockWall || block instanceof BlockFenceGate)) {
                block1 = block;
            }
            this.updateFallState(velocityY, this.onGround);
            if (!(d3 == velocityX)) {
                this.motionX = 0.0;
            }
            if (!(d5 == velocityZ)) {
                this.motionZ = 0.0;
            }
            if (!(d4 == velocityY)) {
                block = block1;
                Intrinsics.checkNotNull(block);
                this.onLanded(block);
            }
            if (this.canTriggerWalking() && !flag && this.ridingEntity == null) {
                double d12 = this.posX - d0;
                double d13 = this.posY - d1;
                double d14 = this.posZ - d2;
                if (block1 != Blocks.ladder) {
                    d13 = 0.0;
                }
                if (block1 != null && this.onGround) {
                    this.onEntityCollidedWithBlock(block1);
                }
                this.distanceWalkedModified = (float)((double)this.distanceWalkedModified + (double)MathHelper.sqrt_double(d12 * d12 + d14 * d14) * 0.6);
                this.distanceWalkedOnStepModified = (float)((double)this.distanceWalkedOnStepModified + (double)MathHelper.sqrt_double(d12 * d12 + d13 * d13 + d14 * d14) * 0.6);
                if (this.distanceWalkedOnStepModified > (float)this.nextStepDistance && block1.getMaterial() != Material.air) {
                    this.nextStepDistance = (int)this.distanceWalkedOnStepModified + 1;
                }
            }
            try {
                this.doBlockCollisions();
            }
            catch (Throwable var52) {
                var52.printStackTrace();
            }
            boolean flag2 = this.isWet();
            if (this.worldObj.isFlammableWithin(this.getEntityBoundingBox().contract(0.001, 0.001, 0.001))) {
                if (!flag2) {
                    ++this.fire;
                    if (this.fire == 0) {
                        this.setFire(8);
                    }
                }
            } else if (this.fire <= 0) {
                this.fire = -this.fireResistance;
            }
            if (flag2 && this.fire > 0) {
                this.fire = -this.fireResistance;
            }
        }
    }

    private final AxisAlignedBB getEntityBoundingBox() {
        return this.box;
    }

    private final void setEntityBoundingBox(AxisAlignedBB box) {
        this.box = box;
    }

    private final void setOnFireFromLava() {
        this.setFire(15);
    }

    private final void setFire(int seconds) {
        int i2 = seconds * 20;
        if (this.fire < (i2 = EnchantmentProtection.getFireTimeForEntity(this.player, i2))) {
            this.fire = i2;
        }
    }

    private final boolean isWet() {
        return this.inWater || this.isRainingAt(new BlockPos(this.posX, this.posY, this.posZ)) || this.isRainingAt(new BlockPos(this.posX, this.posY + (double)this.height, this.posZ));
    }

    private final void doBlockCollisions() {
        int n;
        int i2;
        BlockPos blockpos = new BlockPos(this.getEntityBoundingBox().minX + 0.001, this.getEntityBoundingBox().minY + 0.001, this.getEntityBoundingBox().minZ + 0.001);
        BlockPos blockpos1 = new BlockPos(this.getEntityBoundingBox().maxX - 0.001, this.getEntityBoundingBox().maxY - 0.001, this.getEntityBoundingBox().maxZ - 0.001);
        if (this.isAreaLoaded(blockpos.getX(), blockpos.getY(), blockpos.getZ(), blockpos1.getX(), blockpos.getY(), blockpos.getZ(), true) && (i2 = blockpos.getX()) <= (n = blockpos1.getX())) {
            while (true) {
                int n2;
                int j;
                if ((j = blockpos.getY()) <= (n2 = blockpos1.getY())) {
                    while (true) {
                        int n3;
                        int k;
                        if ((k = blockpos.getZ()) <= (n3 = blockpos1.getZ())) {
                            while (true) {
                                BlockPos pos = new BlockPos(i2, j, k);
                                IBlockState state = this.worldObj.getBlockState(pos);
                                try {
                                    Block block = state.getBlock();
                                    if (block instanceof BlockWeb) {
                                        this.isInWeb = true;
                                    } else if (block instanceof BlockSoulSand) {
                                        this.motionX *= 0.4;
                                        this.motionZ *= 0.4;
                                    }
                                }
                                catch (Throwable var11) {
                                    var11.printStackTrace();
                                }
                                if (k == n3) break;
                                ++k;
                            }
                        }
                        if (j == n2) break;
                        ++j;
                    }
                }
                if (i2 == n) break;
                ++i2;
            }
        }
    }

    private final void updateFallState(double motionY, boolean onGround) {
        if (!this.isInWater()) {
            this.handleWaterMovement();
        }
        if (onGround) {
            if (this.fallDistance > 0.0f) {
                this.fallDistance = 0.0f;
            }
        } else if (motionY < 0.0) {
            this.fallDistance = (float)((double)this.fallDistance - motionY);
        }
    }

    private final boolean handleWaterMovement() {
        AxisAlignedBB axisAlignedBB = this.getEntityBoundingBox().expand(0.0, -0.4f, 0.0).contract(0.001, 0.001, 0.001);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "contract(...)");
        Material material = Material.water;
        Intrinsics.checkNotNullExpressionValue(material, "water");
        if (this.handleMaterialAcceleration(axisAlignedBB, material)) {
            this.fallDistance = 0.0f;
            this.inWater = true;
            this.fire = 0;
        } else {
            this.inWater = false;
        }
        return this.inWater;
    }

    private final boolean handleMaterialAcceleration(AxisAlignedBB boundingBox, Material material) {
        boolean bl;
        int j1;
        int i2 = MathHelper.floor_double(boundingBox.minX);
        int j = MathHelper.floor_double(boundingBox.maxX + 1.0);
        int k = MathHelper.floor_double(boundingBox.minY);
        int l = MathHelper.floor_double(boundingBox.maxY + 1.0);
        int i1 = MathHelper.floor_double(boundingBox.minZ);
        if (!this.isAreaLoaded(i2, k, i1, j, l, j1 = MathHelper.floor_double(boundingBox.maxZ + 1.0), true)) {
            bl = false;
        } else {
            boolean flag = false;
            Vec3 vec3 = new Vec3(0.0, 0.0, 0.0);
            BlockPos.MutableBlockPos blockPos = new BlockPos.MutableBlockPos();
            for (int k1 = i2; k1 < j; ++k1) {
                for (int l1 = k; l1 < l; ++l1) {
                    for (int i22 = i1; i22 < j1; ++i22) {
                        Block block;
                        IBlockState state;
                        blockPos.set(k1, l1, i22);
                        if (this.getBlockState(blockPos) == null || state.getBlock() == null || block.getMaterial() != material) continue;
                        float f = l1 + 1;
                        Object t = state.getValue(BlockLiquid.LEVEL);
                        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Int");
                        double d0 = f - BlockLiquid.getLiquidHeightPercent((Integer)t);
                        if (!((double)l >= d0)) continue;
                        flag = true;
                        vec3 = block.modifyAcceleration(this.worldObj, blockPos, this.player, vec3);
                    }
                }
            }
            if (vec3.lengthVector() > 0.0 && this.isPushedByWater()) {
                vec3 = vec3.normalize();
                double d1 = 0.014;
                this.motionX += vec3.xCoord * d1;
                this.motionY += vec3.yCoord * d1;
                this.motionZ += vec3.zCoord * d1;
            }
            bl = flag;
        }
        return bl;
    }

    private final boolean isAreaLoaded(int minX, int minY, int minZ, int maxX, int maxY, int maxZ, boolean idfk) {
        boolean bl;
        int minX1 = minX;
        int minZ1 = minZ;
        int maxX1 = maxX;
        int maxZ1 = maxZ;
        if (maxY >= 0 && minY < 256) {
            minZ1 >>= 4;
            maxZ1 >>= 4;
            int i2 = minX1 >>= 4;
            int n = maxX1 >>= 4;
            if (i2 <= n) {
                while (true) {
                    int n2;
                    int j;
                    if ((j = minZ1) <= (n2 = maxZ1)) {
                        while (true) {
                            if (!this.isChunkLoaded(i2, j, idfk)) {
                                return false;
                            }
                            if (j == n2) break;
                            ++j;
                        }
                    }
                    if (i2 == n) break;
                    ++i2;
                }
            }
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    private final void onEntityCollidedWithBlock(Block block) {
        if (block instanceof BlockSlime && Math.abs(this.motionY) < 0.1 && !this.isSneaking()) {
            double motion = 0.4 + Math.abs(this.motionY) * 0.2;
            this.motionX *= motion;
            this.motionZ *= motion;
        }
    }

    private final boolean canTriggerWalking() {
        return !this.capabilities.isFlying;
    }

    public final boolean isOnLadder() {
        int i2 = MathHelper.floor_double(this.posX);
        int j = MathHelper.floor_double(this.box.minY);
        int k = MathHelper.floor_double(this.posZ);
        Block block = this.worldObj.getBlockState(new BlockPos(i2, j, k)).getBlock();
        return this.isLivingOnLadder(block, this.worldObj, new BlockPos(i2, j, k), this.player);
    }

    private final void moveFlying(float strafe, float forward, float friction) {
        float newStrafe = strafe;
        float newForward = forward;
        float f = newStrafe * newStrafe + newForward * newForward;
        if (f >= 1.0E-4f) {
            if ((f = MathHelper.sqrt_float(f)) < 1.0f) {
                f = 1.0f;
            }
            f = friction / f;
            float f1 = MathHelper.sin(this.rotationYaw * (float)Math.PI / 180.0f);
            float f2 = MathHelper.cos(this.rotationYaw * (float)Math.PI / 180.0f);
            this.motionX += (double)((newStrafe *= f) * f2 - (newForward *= f) * f1);
            this.motionZ += (double)(newForward * f2 + newStrafe * f1);
        }
    }

    private final void jump() {
        this.motionY = this.getJumpUpwardsMotion();
        Potion potion = Potion.jump;
        Intrinsics.checkNotNullExpressionValue(potion, "jump");
        if (this.isPotionActive(potion)) {
            Potion potion2 = Potion.jump;
            Intrinsics.checkNotNullExpressionValue(potion2, "jump");
            this.motionY += (double)((float)(this.getActivePotionEffect(potion2).getAmplifier() + 1) * 0.1f);
        }
        if (this.isSprinting()) {
            float f = this.rotationYaw * ((float)Math.PI / 180);
            this.motionX -= (double)(MathHelper.sin(f) * 0.2f);
            this.motionZ += (double)(MathHelper.cos(f) * 0.2f);
        }
        this.isAirBorne = true;
    }

    private final boolean isSprinting() {
        return this.isSprinting;
    }

    public final boolean isPotionActive(@NotNull Potion potion) {
        Intrinsics.checkNotNullParameter(potion, "potion");
        return this.player.getActivePotionEffect(potion) != null;
    }

    @NotNull
    public final PotionEffect getActivePotionEffect(@NotNull Potion potion) {
        Intrinsics.checkNotNullParameter(potion, "potion");
        PotionEffect potionEffect = this.player.getActivePotionEffect(potion);
        Intrinsics.checkNotNullExpressionValue(potionEffect, "getActivePotionEffect(...)");
        return potionEffect;
    }

    private final float getJumpUpwardsMotion() {
        return 0.42f;
    }

    private final boolean isInWater() {
        return this.inWater;
    }

    private final void updateLivingEntityInput() {
        this.moveForward = this.movementInput.moveForward;
        this.moveStrafing = this.movementInput.moveStrafe;
        this.isJumping = this.movementInput.jump;
    }

    private final boolean isServerWorld() {
        return true;
    }

    private final boolean isMovementBlocked() {
        return this.player.getHealth() <= 0.0f || this.player.sleeping;
    }

    public final boolean isInLava() {
        return this.worldObj.isMaterialInBB(this.getEntityBoundingBox().expand(-0.1f, -0.4f, -0.1f), Material.lava);
    }

    private final void updateAITick() {
        this.motionY += (double)0.04f;
    }

    private final boolean isOffsetPositionInLiquid(double x, double y, double z) {
        AxisAlignedBB box = this.getEntityBoundingBox().offset(x, y, z);
        Intrinsics.checkNotNull(box);
        return this.isLiquidPresentInAABB(box);
    }

    private final boolean isLiquidPresentInAABB(AxisAlignedBB box) {
        return this.worldObj.getCollidingBoundingBoxes(this.player, box).isEmpty() && !this.worldObj.isAnyLiquid(box);
    }

    @NotNull
    public final List<AxisAlignedBB> getCollidingBoundingBoxes(@NotNull AxisAlignedBB box) {
        Intrinsics.checkNotNullParameter(box, "box");
        ArrayList arrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayList, "newArrayList(...)");
        List list = arrayList;
        int i2 = MathHelper.floor_double(box.minX);
        int j = MathHelper.floor_double(box.maxX + 1.0);
        int k = MathHelper.floor_double(box.minY);
        int l = MathHelper.floor_double(box.maxY + 1.0);
        int i1 = MathHelper.floor_double(box.minZ);
        int j1 = MathHelper.floor_double(box.maxZ + 1.0);
        WorldBorder worldborder = this.getWorldBorder();
        boolean flag = this.isOutsideBorder;
        boolean flag1 = this.isInsideBorder(worldborder, flag);
        IBlockState iblockstate = Blocks.stone.getDefaultState();
        BlockPos.MutableBlockPos blockPos = new BlockPos.MutableBlockPos();
        for (int k1 = i2; k1 < j; ++k1) {
            for (int l1 = i1; l1 < j1; ++l1) {
                BlockPos.MutableBlockPos mutableBlockPos = blockPos.set(k1, 64, l1);
                Intrinsics.checkNotNullExpressionValue(mutableBlockPos, "set(...)");
                if (!this.isBlockLoaded(mutableBlockPos)) continue;
                for (int i22 = k - 1; i22 < l; ++i22) {
                    blockPos.set(k1, i22, l1);
                    if (flag && flag1) {
                        this.isOutsideBorder = false;
                    } else if (!flag && !flag1) {
                        this.isOutsideBorder = true;
                    }
                    IBlockState state = iblockstate;
                    if (worldborder.contains(blockPos) || !flag1) {
                        state = this.getBlockState(blockPos);
                    }
                    state.getBlock().addCollisionBoxesToList(this.worldObj, blockPos, state, box, list, this.player);
                }
            }
        }
        double d0 = 0.25;
        Entity entity = this.player;
        AxisAlignedBB axisAlignedBB = box.expand(d0, d0, d0);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "expand(...)");
        List<Entity> entities = this.getEntitiesWithinAABBExcludingEntity(entity, axisAlignedBB);
        int n = ((Collection)entities).size();
        for (int size = 0; size < n; ++size) {
            if (this.riddenByEntity == entities || this.ridingEntity == entities) continue;
            AxisAlignedBB boundingBox = entities.get(size).getCollisionBoundingBox();
            if (boundingBox != null && boundingBox.intersectsWith(box)) {
                list.add(boundingBox);
            }
            if ((boundingBox = this.getCollisionBox(this.player, entities.get(size))) == null || !boundingBox.intersectsWith(box)) continue;
            list.add(boundingBox);
        }
        return list;
    }

    @Nullable
    public final IBlockState getBlockState(@NotNull BlockPos blockPos) {
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        return this.worldObj.getBlockState(blockPos);
    }

    private final Chunk getChunkFromBlockCoords(BlockPos blockPos) {
        return this.getChunkFromChunkCoords(blockPos.getX() >> 4, blockPos.getZ() >> 4);
    }

    private final Chunk getChunkFromChunkCoords(int x, int z) {
        Chunk chunk = this.chunkProvider.provideChunk(x, z);
        Intrinsics.checkNotNullExpressionValue(chunk, "provideChunk(...)");
        return chunk;
    }

    private final boolean isValid(BlockPos pos) {
        return pos.getX() >= -30000000 && pos.getZ() >= -30000000 && pos.getX() < 30000000 && pos.getZ() < 30000000 && pos.getY() >= 0 && pos.getY() < 256;
    }

    private final WorldBorder getWorldBorder() {
        return this.worldBorder;
    }

    private final boolean isInsideBorder(WorldBorder border, boolean insideBorder) {
        double d0 = border.minX();
        double d1 = border.minZ();
        double d2 = border.maxX();
        double d3 = border.maxZ();
        if (insideBorder) {
            d0 += 1.0;
            d1 += 1.0;
            d2 += -1.0;
            v0 = d3 += -1.0;
        } else {
            d0 += -1.0;
            d1 += -1.0;
            d2 += 1.0;
            v0 = d3 += 1.0;
        }
        return this.posX > d0 && this.posX < d2 && this.posZ > d1 && this.posZ < d3;
    }

    private final boolean isBlockLoaded(BlockPos pos) {
        return this.isBlockLoaded(pos, true);
    }

    private final boolean isBlockLoaded(BlockPos pos, boolean check2) {
        return !this.isValid(pos) ? false : this.isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4, check2);
    }

    private final boolean isChunkLoaded(int x, int z, boolean flag) {
        return this.chunkProvider.chunkExists(x, z) && (flag || !this.chunkProvider.provideChunk(x, z).isEmpty());
    }

    private final List<Entity> getEntitiesWithinAABBExcludingEntity(Entity entity, AxisAlignedBB box) {
        return this.getEntitiesInAABBexcluding(entity, box, EntitySelectors.NOT_SPECTATING);
    }

    private final List<Entity> getEntitiesInAABBexcluding(Entity entity, AxisAlignedBB bb, Predicate<? super Entity> predicate) {
        ArrayList arrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayList, "newArrayList(...)");
        List list = arrayList;
        double entityRadius = 2.0;
        int i2 = MathHelper.floor_double((bb.minX - entityRadius) / 16.0);
        int j = MathHelper.floor_double((bb.maxX + entityRadius) / 16.0);
        int k = MathHelper.floor_double((bb.minZ - entityRadius) / 16.0);
        int l = MathHelper.floor_double((bb.maxZ + entityRadius) / 16.0);
        int i1 = i2;
        if (i1 <= j) {
            while (true) {
                int j1;
                if ((j1 = k) <= l) {
                    while (true) {
                        if (this.isChunkLoaded(i1, j1, true)) {
                            this.getChunkFromChunkCoords(i1, j1).getEntitiesWithinAABBForEntity(entity, bb, list, predicate);
                        }
                        if (j1 == l) break;
                        ++j1;
                    }
                }
                if (i1 == j) break;
                ++i1;
            }
        }
        return list;
    }

    private final AxisAlignedBB getCollisionBox(Entity player, Entity entity) {
        Entity entity2 = entity;
        return entity2 instanceof EntityBoat ? ((EntityBoat)entity).getEntityBoundingBox() : (entity2 instanceof EntityMinecart ? player.getCollisionBox(entity) : null);
    }

    private final float getAIMoveSpeed() {
        return (float)this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue();
    }

    private final IAttributeInstance getEntityAttribute(IAttribute iAttribute) {
        IAttributeInstance iAttributeInstance = this.getAttributeMap().getAttributeInstance(iAttribute);
        Intrinsics.checkNotNullExpressionValue(iAttributeInstance, "getAttributeInstance(...)");
        return iAttributeInstance;
    }

    private final BaseAttributeMap getAttributeMap() {
        if (this.attributeMap == null) {
            this.attributeMap = new ServersideAttributeMap();
        }
        BaseAttributeMap baseAttributeMap = this.attributeMap;
        Intrinsics.checkNotNull(baseAttributeMap);
        return baseAttributeMap;
    }

    private final boolean isLivingOnLadder(Block block, World world, BlockPos pos, EntityLivingBase entity) {
        boolean isSpectator = this.isSpectator;
        if (isSpectator) {
            return false;
        }
        AxisAlignedBB bb = entity.getEntityBoundingBox();
        int mX = MathHelper.floor_double(bb.minX);
        int mY = MathHelper.floor_double(bb.minY);
        int mZ = MathHelper.floor_double(bb.minZ);
        int n = MathHelper.floor_double(bb.maxY + 1.0);
        for (int y2 = mY; y2 < n; ++y2) {
            int n2 = MathHelper.floor_double(bb.maxX + 1.0);
            for (int x2 = mX; x2 < n2; ++x2) {
                int n3 = MathHelper.floor_double(bb.maxZ + 1.0);
                for (int z2 = mZ; z2 < n3; ++z2) {
                    BlockPos tmp = new BlockPos(x2, y2, z2);
                    Block blockInPos = world.getBlockState(tmp).getBlock();
                    if (!(blockInPos instanceof BlockLadder) && !(blockInPos instanceof BlockVine)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private final void resetPositionToBB() {
        this.posX = (this.getEntityBoundingBox().minX + this.getEntityBoundingBox().maxX) / 2.0;
        this.posY = this.getEntityBoundingBox().minY;
        this.posZ = (this.getEntityBoundingBox().minZ + this.getEntityBoundingBox().maxZ) / 2.0;
    }

    private final void onLanded(Block block) {
        if (block instanceof BlockSlime) {
            if (this.isSneaking()) {
                this.motionY = 0.0;
            } else if (this.motionY < 0.0) {
                this.motionY = -this.motionY;
            }
        } else {
            this.motionY = 0.0;
        }
    }

    public final boolean isSneaking() {
        return this.movementInput.sneak && !this.player.sleeping;
    }

    private final boolean isRainingAt(BlockPos pos) {
        boolean bl;
        if ((double)this.worldObj.getRainStrength(1.0f) <= 0.2) {
            bl = false;
        } else if (!this.canSeeSky(pos)) {
            bl = false;
        } else if (this.worldObj.getPrecipitationHeight(pos).getY() > pos.getY()) {
            bl = false;
        } else {
            BiomeGenBase biomeGenBase = this.worldObj.getBiomeGenForCoords(pos);
            Intrinsics.checkNotNullExpressionValue(biomeGenBase, "getBiomeGenForCoords(...)");
            BiomeGenBase base = biomeGenBase;
            bl = base.getEnableSnow() ? false : (this.worldObj.canSnowAt(pos, false) ? false : base.canRain());
        }
        return bl;
    }

    private final boolean canSeeSky(BlockPos pos) {
        return this.getChunkFromBlockCoords(pos).canSeeSky(pos);
    }

    private final boolean isPushedByWater() {
        return !this.capabilities.isFlying;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/simulation/SimulatedPlayer$Companion;", "", "<init>", "()V", "SPEED_IN_AIR", "", "fromClientPlayer", "Lnet/ccbluex/avocado/utils/simulation/SimulatedPlayer;", "input", "Lnet/minecraft/util/MovementInput;", "createFoodStatsCopy", "Lnet/minecraft/util/FoodStats;", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "createCapabilitiesCopy", "Lnet/minecraft/entity/player/PlayerCapabilities;", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final SimulatedPlayer fromClientPlayer(@NotNull MovementInput input) {
            MovementInput movementInput;
            Intrinsics.checkNotNullParameter(input, "input");
            EntityPlayerSP player = MinecraftInstance.mc.thePlayer;
            Intrinsics.checkNotNull(player);
            PlayerCapabilities capabilities = this.createCapabilitiesCopy(player);
            FoodStats foodStats = this.createFoodStatsCopy(player);
            MovementInput $this$fromClientPlayer_u24lambda_u240 = movementInput = new MovementInput();
            boolean bl = false;
            $this$fromClientPlayer_u24lambda_u240.jump = input.jump;
            $this$fromClientPlayer_u24lambda_u240.moveForward = input.moveForward;
            $this$fromClientPlayer_u24lambda_u240.moveStrafe = input.moveStrafe;
            $this$fromClientPlayer_u24lambda_u240.sneak = input.sneak;
            MovementInput movementInput2 = movementInput;
            AxisAlignedBB axisAlignedBB = player.getEntityBoundingBox();
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
            int n = player.jumpTicks;
            double d2 = player.motionZ;
            double d3 = player.motionY;
            double d4 = player.motionX;
            boolean bl2 = player.isInWater();
            boolean bl3 = player.onGround;
            boolean bl4 = player.isAirBorne;
            float f = player.rotationYaw;
            double d5 = player.posX;
            double d6 = player.posY;
            double d7 = player.posZ;
            Entity entity = player.ridingEntity;
            float f2 = player.jumpMovementFactor;
            World world = player.worldObj;
            Intrinsics.checkNotNullExpressionValue(world, "worldObj");
            boolean bl5 = player.isCollidedHorizontally;
            boolean bl6 = player.isCollidedVertically;
            WorldBorder worldBorder = player.worldObj.getWorldBorder();
            Intrinsics.checkNotNullExpressionValue(worldBorder, "getWorldBorder(...)");
            IChunkProvider iChunkProvider = player.worldObj.getChunkProvider();
            Intrinsics.checkNotNullExpressionValue(iChunkProvider, "getChunkProvider(...)");
            return new SimulatedPlayer(player, axisAlignedBB, movementInput2, n, d2, d3, d4, bl2, bl3, bl4, f, d5, d6, d7, capabilities, entity, f2, world, bl5, bl6, worldBorder, iChunkProvider, player.isOutsideBorder(), player.riddenByEntity, player.getAttributeMap(), player.isSpectator(), player.fallDistance, player.stepHeight, player.isCollided, player.getFire(), player.distanceWalkedModified, player.distanceWalkedOnStepModified, player.getNextStepDistance(), player.height, player.width, player.fireResistance, player.isInWeb, player.noClip, player.isSprinting(), foodStats);
        }

        private final FoodStats createFoodStatsCopy(EntityPlayerSP player) {
            NBTTagCompound foodStatsNBT = new NBTTagCompound();
            FoodStats foodStats = new FoodStats();
            player.getFoodStats().writeNBT(foodStatsNBT);
            foodStats.readNBT(foodStatsNBT);
            return foodStats;
        }

        private final PlayerCapabilities createCapabilitiesCopy(EntityPlayerSP player) {
            NBTTagCompound capabilitiesNBT = new NBTTagCompound();
            PlayerCapabilities capabilities = new PlayerCapabilities();
            player.capabilities.writeCapabilitiesToNBT(capabilitiesNBT);
            capabilities.readCapabilitiesFromNBT(capabilitiesNBT);
            return capabilities;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

