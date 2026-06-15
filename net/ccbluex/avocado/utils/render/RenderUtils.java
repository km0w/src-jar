/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import co.uk.hexeption.utils.OutlineUtils;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.vecmath.Point3d;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.block.BlockExtensionKt;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.io.BufferExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.animation.AnimationUtil;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u00de\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0013\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0004\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0006\u00c8\u0001\u00c9\u0001\u00ca\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0086\b\u00f8\u0001\u0000J(\u0010\u0016\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0086\b\u00f8\u0001\u0000J\u0010\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0005J4\u0010 \u001a\u00020\u0012*\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020#H\u0007J\u001e\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020!2\u0006\u0010'\u001a\u00020+2\u0006\u0010,\u001a\u00020\tJ\u000e\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020/J^\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020#2\f\u00104\u001a\b\u0012\u0004\u0012\u00020#052\u0006\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020\t2\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u00020#\u0018\u0001052\u0006\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u0005J&\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020+J?\u0010B\u001a\u00020\u00122\u0006\u0010C\u001a\u00020>2\u0006\u0010D\u001a\u00020\u00192\u0006\u0010E\u001a\u00020\u00192\n\b\u0002\u0010F\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020+2\u0006\u0010G\u001a\u00020\u0005\u00a2\u0006\u0002\u0010HJ@\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u00192\u0006\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u0019H\u0002J\u0014\u0010R\u001a\u00020\u00122\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014J \u0010T\u001a\u00020\u00122\u0006\u0010U\u001a\u00020#2\u0006\u00104\u001a\u00020#2\b\b\u0002\u0010V\u001a\u00020\tJ\u001e\u0010W\u001a\u00020\u00122\u0006\u00101\u001a\u00020X2\u0006\u0010'\u001a\u00020+2\u0006\u0010,\u001a\u00020\tJ>\u0010Y\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020\u00192\u0006\u0010U\u001a\u00020#2\u0006\u00104\u001a\u00020#2\u0006\u0010'\u001a\u00020+2\u0006\u0010,\u001a\u00020\tJ\u0016\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020/2\u0006\u0010'\u001a\u00020+J\u0016\u0010_\u001a\u00020\u00122\u0006\u0010^\u001a\u00020/2\u0006\u0010'\u001a\u00020+J\u001e\u0010`\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\u00192\u0006\u0010'\u001a\u00020+2\u0006\u00106\u001a\u00020\u0019J\u0016\u0010`\u001a\u00020\u00122\u0006\u00101\u001a\u00020X2\u0006\u0010'\u001a\u00020+J\u000e\u0010a\u001a\u00020\u00122\u0006\u0010^\u001a\u00020/J.\u0010b\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020+J>\u0010e\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010U\u001a\u00020#2\u0006\u0010f\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005J>\u0010e\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u00052\u0006\u0010U\u001a\u00020h2\u0006\u0010f\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005JF\u0010i\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010U\u001a\u00020#2\u0006\u0010j\u001a\u00020\u00052\u0006\u0010k\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#JF\u0010l\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u0010j\u001a\u00020\u00052\u0006\u0010k\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#J6\u0010m\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010U\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0005J6\u0010m\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u00052\u0006\u0010U\u001a\u00020h2\u0006\u0010'\u001a\u00020\u0005J>\u0010n\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010U\u001a\u00020#2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#J>\u0010o\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u00052\u0006\u0010U\u001a\u00020#2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#JJ\u0010p\u001a\u00020\u00122\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010U\u001a\u00020#2\u0006\u0010?\u001a\u00020#2\b\b\u0002\u0010s\u001a\u00020\tH\u0002J>\u0010t\u001a\u00020\u00122\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010U\u001a\u00020#2\u0006\u0010?\u001a\u00020#J&\u0010u\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#J.\u0010b\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0005J.\u0010b\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J.\u0010u\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0005J>\u0010v\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010U\u001a\u00020#2\u0006\u0010j\u001a\u00020\u00052\u0006\u0010k\u001a\u00020\u0005J>\u0010w\u001a\u00020\u00122\u0006\u0010x\u001a\u00020h2\u0006\u0010y\u001a\u00020h2\u0006\u0010z\u001a\u00020h2\u0006\u0010s\u001a\u00020h2\u0006\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00052\u0006\u0010{\u001a\u00020#J\u0016\u0010|\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#J@\u0010}\u001a\u00020\u00122\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#2\b\b\u0002\u0010~\u001a\u00020\u007fJA\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0006\u0010'\u001a\u00020+2\u0006\u0010?\u001a\u00020#2\b\b\u0002\u0010~\u001a\u00020\u007fJB\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0007\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#2\b\b\u0002\u0010~\u001a\u00020\u007fJA\u0010\u0083\u0001\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u00052\u0006\u0010r\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00052\u0006\u0010d\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#2\b\b\u0002\u0010~\u001a\u00020\u007fJ_\u0010\u0084\u0001\u001a\u00020\u00122\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#2\u0007\u0010\u0085\u0001\u001a\u00020#2\u0007\u0010\u0086\u0001\u001a\u00020#2\u0007\u0010\u0087\u0001\u001a\u00020#2\u0007\u0010\u0088\u0001\u001a\u00020#2\u0006\u0010?\u001a\u00020#2\b\b\u0002\u0010~\u001a\u00020\u007fH\u0002J*\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0006\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#H\u0002J0\u00100\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010?\u001a\u00020#2\u0007\u0010\u008b\u0001\u001a\u00020\u00052\u0007\u0010\u008c\u0001\u001a\u00020\u0005J)\u0010\u008d\u0001\u001a\u00020\u00122\u0007\u0010\u008e\u0001\u001a\u00020\u00052\u0007\u0010\u008f\u0001\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#2\u0006\u0010'\u001a\u00020+Jq\u0010\u0090\u0001\u001a\u00020\u00122\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0007\u0010\u0093\u0001\u001a\u00020#2\u0007\u0010\u0094\u0001\u001a\u00020#2\u0007\u0010\u0095\u0001\u001a\u00020\u00052\u0007\u0010\u0096\u0001\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0007\u0010\u0097\u0001\u001a\u00020#2\u0007\u0010\u0098\u0001\u001a\u00020#2\u0006\u0010'\u001a\u00020+JG\u0010\u0099\u0001\u001a\u00020\u00122\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0092\u00012\u0006\u0010Z\u001a\u00020h2\u0006\u0010[\u001a\u00020h2\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020+2\b\b\u0002\u0010?\u001a\u00020#JK\u0010\u009b\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0007\u0010\u0093\u0001\u001a\u00020#2\u0007\u0010\u0094\u0001\u001a\u00020#2\u0006\u0010U\u001a\u00020#2\u0006\u00104\u001a\u00020#2\u0007\u0010\u009c\u0001\u001a\u00020#2\u0007\u0010\u009d\u0001\u001a\u00020#JA\u0010\u009e\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0007\u0010\u009f\u0001\u001a\u00020\u00052\u0007\u0010\u00a0\u0001\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u0010{\u001a\u00020#J+\u0010\u00a1\u0001\u001a\u00020\u00122\u0007\u0010\u0085\u0001\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u00052\u0007\u0010\u0087\u0001\u001a\u00020\u00052\u0007\u0010\u0088\u0001\u001a\u00020\u0005J\u000f\u0010\u00a1\u0001\u001a\u00020\u00122\u0006\u0010'\u001a\u00020+J\u000f\u0010\u00a2\u0001\u001a\u00020\u00122\u0006\u0010'\u001a\u00020+J\u0012\u0010\u00a1\u0001\u001a\u00020\u00122\u0007\u0010\u00a3\u0001\u001a\u00020\u0005H\u0002J;\u0010\u00a4\u0001\u001a\u00020\u00122\u0006\u00101\u001a\u0002022\u0007\u0010\u00a5\u0001\u001a\u00020\u00192\u0007\u0010\u00a6\u0001\u001a\u00020\u00192\u0007\u0010\u00a7\u0001\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00052\u0007\u0010\u00a8\u0001\u001a\u00020\u0005J \u0010\u00a4\u0001\u001a\u00020\u00122\u0006\u0010*\u001a\u00020!2\u0006\u0010'\u001a\u00020\u00052\u0007\u0010\u00a8\u0001\u001a\u00020\u0005J'\u0010\u00a9\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010?\u001a\u00020#2\u0006\u0010'\u001a\u00020+J)\u0010\u00aa\u0001\u001a\u00020\u00122\b\u0010\u00ab\u0001\u001a\u00030\u00ac\u00012\u0006\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020\u0019J/\u0010\u00ad\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u00192\u0006\u0010q\u001a\u00020\u00192\u0006\u0010r\u001a\u00020\u00192\u0006\u0010U\u001a\u00020#J'\u0010\u00ae\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010c\u001a\u00020#2\u0006\u0010d\u001a\u00020#J\u0007\u0010\u00af\u0001\u001a\u00020\u0012J\u0010\u0010\u00b0\u0001\u001a\u00020\u00122\u0007\u0010\u00b1\u0001\u001a\u00020\u0005J\u0014\u0010\u00b0\u0001\u001a\u00020\u00122\u000b\u0010\u00b2\u0001\u001a\u00020\u000b\"\u00020\u0005J\u0010\u0010\u00b3\u0001\u001a\u00020\u00122\u0007\u0010\u00b1\u0001\u001a\u00020\u0005J\u0014\u0010\u00b3\u0001\u001a\u00020\u00122\u000b\u0010\u00b2\u0001\u001a\u00020\u000b\"\u00020\u0005J\u0019\u0010\u00b4\u0001\u001a\u00020\u00122\u0007\u0010\u00b1\u0001\u001a\u00020\u00052\u0007\u0010\u00b5\u0001\u001a\u00020\tJ\u0019\u0010\u00b6\u0001\u001a\u00020\u00122\u0007\u0010\u00b1\u0001\u001a\u00020\u00052\u0007\u0010\u00b5\u0001\u001a\u00020\tJ]\u0010\u00b7\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0007\u0010\u0093\u0001\u001a\u00020#2\u0007\u0010\u0094\u0001\u001a\u00020#2\u0007\u0010\u0095\u0001\u001a\u00020\u00052\u0007\u0010\u0096\u0001\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0007\u0010\u0097\u0001\u001a\u00020#2\u0007\u0010\u0098\u0001\u001a\u00020#Jb\u0010\u00bb\u0001\u001a\u00020\u0012*\u00030\u00b9\u00012\u0007\u0010\u00bc\u0001\u001a\u00020\u00052\u0007\u0010\u00bd\u0001\u001a\u00020#2\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u001c\u0010\u00be\u0001\u001a\u0017\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c1\u0001\u0012\u0004\u0012\u00020\u00120\u00bf\u00012\u0014\u0010\u00c2\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00c3\u0001J7\u0010\u00c4\u0001\u001a\u00030\u00c0\u00012\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u001b\u0010S\u001a\u0017\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c1\u0001\u0012\u0004\u0012\u00020\u00120\u00bf\u0001H\u0002J\u0013\u0010\u00c5\u0001\u001a\u00020\u00052\b\u0010\u009a\u0001\u001a\u00030\u00c0\u0001H\u0002J0\u0010\u00c6\u0001\u001a\u00020\u00122\u0007\u0010\u00c7\u0001\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u001fR)\u0010\u00b8\u0001\u001a\u001c\u0012\u0005\u0012\u00030\u00b9\u0001\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030\u00ba\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u00cb\u0001"}, d2={"Lnet/ccbluex/avocado/utils/render/RenderUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "CLIENT_COLOR", "", "CLIENT_COLOR_HALF_ALPHA", "glCapMap", "", "", "DISPLAY_LISTS_2D", "", "deltaTime", "getDeltaTime", "()I", "setDeltaTime", "(I)V", "withClipping", "", "main", "Lkotlin/Function0;", "toClip", "withOutline", "toOutline", "deltaTimeNormalized", "", "ticks", "CIRCLE_STEPS", "circlePoints", "", "Ljavax/vecmath/Point3d;", "[Ljavax/vecmath/Point3d;", "drawBlockDamageText", "Lnet/minecraft/util/BlockPos;", "currentDamage", "", "font", "Lnet/minecraft/client/gui/FontRenderer;", "fontShadow", "color", "scale", "drawBlockBox", "blockPos", "Ljava/awt/Color;", "outline", "drawSelectionBoundingBox", "boundingBox", "Lnet/minecraft/util/AxisAlignedBB;", "drawCircle", "entity", "Lnet/minecraft/entity/EntityLivingBase;", "speed", "height", "Lkotlin/ranges/ClosedFloatingPointRange;", "size", "filled", "withHeight", "circleY", "startColor", "endColor", "drawHueCircle", "position", "Lnet/minecraft/util/Vec3;", "radius", "innerColor", "outerColor", "drawDome", "pos", "hRadius", "vRadius", "lineWidth", "renderMode", "(Lnet/minecraft/util/Vec3;DDLjava/lang/Float;Ljava/awt/Color;I)V", "calculateDomeVertex", "", "entityX", "entityY", "entityZ", "theta", "phi", "horizontalRadius", "verticalRadius", "drawConesForEntities", "f", "drawCone", "width", "useTexture", "drawEntityBox", "Lnet/minecraft/entity/Entity;", "drawPosBox", "x", "y", "z", "drawBacktrackBox", "axisAlignedBB", "drawAxisAlignedBB", "drawPlatform", "drawFilledBox", "drawRect", "x2", "y2", "drawBorderedRect", "borderColor", "rectColor", "", "drawRoundedBorderRect", "color1", "color2", "drawRoundedBorderRectInt", "drawBorder", "drawRoundedBorder", "drawRoundedBorderInt", "renderRoundedBorder", "x1", "y1", "bottom", "drawRoundedBorderedWithoutBottom", "quickDrawRect", "quickDrawBorderedRect", "drawGradientRect", "left", "top", "right", "zLevel", "drawLoadingCircle", "drawRoundedRect", "cornersToRound", "Lnet/ccbluex/avocado/utils/render/RenderUtils$RoundedCorners;", "drawRoundedRect2", "drawRoundedRect3", "rgba", "drawRoundedRectInt", "drawRoundedRectangle", "red", "green", "blue", "alpha", "orderPoints", "", "start", "end", "drawFilledCircle", "xx", "yy", "drawHead", "skin", "Lnet/minecraft/util/ResourceLocation;", "u", "v", "uWidth", "vHeight", "tileWidth", "tileHeight", "drawImage", "image", "drawModalRectWithCustomSizedTexture", "textureWidth", "textureHeight", "drawTexturedModalRect", "textureX", "textureY", "glColor", "glStateManagerColor", "hex", "draw2D", "posX", "posY", "posZ", "backgroundColor", "drawQuarterCircle", "renderNameTag", "string", "", "drawLine", "makeScissorBox", "resetCaps", "enableGlCap", "cap", "caps", "disableGlCap", "setGlCap", "state", "setGlState", "drawScaledCustomSizeModalRect", "colorValueCache", "Lnet/ccbluex/avocado/config/ColorValue;", "Lnet/ccbluex/avocado/utils/render/RenderUtils$ColorValueCache;", "updateTextureCache", "id", "hue", "generateImage", "Lkotlin/Function2;", "Ljava/awt/image/BufferedImage;", "Ljava/awt/Graphics2D;", "drawAt", "Lkotlin/Function1;", "createRGBImageDrawing", "convertImageToTexture", "drawTexture", "textureID", "Corner", "RoundedCorners", "ColorValueCache", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRenderUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n+ 2 RenderExtensions.kt\nnet/ccbluex/avocado/utils/render/RenderExtensionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1646:1\n8#2,9:1647\n8#2,9:1669\n8#2,9:1678\n8#2,9:1687\n8#2,9:1696\n8#2,9:1705\n8#2,9:1714\n8#2,9:1723\n8#2,9:1732\n8#2,9:1741\n8#2,9:1750\n8#2,9:1759\n8#2,9:1768\n8#2,9:1777\n8#2,9:1786\n8#2,9:1795\n8#2,9:1806\n13474#3,3:1656\n13474#3,3:1662\n13474#3,3:1665\n1872#4,3:1659\n1#5:1668\n216#6,2:1804\n381#7,7:1815\n*S KotlinDebug\n*F\n+ 1 RenderUtils.kt\nnet/ccbluex/avocado/utils/render/RenderUtils\n*L\n237#1:1647,9\n450#1:1669,9\n555#1:1678,9\n694#1:1687,9\n780#1:1696,9\n803#1:1705,9\n850#1:1714,9\n875#1:1723,9\n891#1:1732,9\n914#1:1741,9\n933#1:1750,9\n949#1:1759,9\n1152#1:1768,9\n1279#1:1777,9\n1318#1:1786,9\n1337#1:1795,9\n1526#1:1806,9\n319#1:1656,3\n382#1:1662,3\n395#1:1665,3\n337#1:1659,3\n1494#1:1804,2\n1559#1:1815,7\n*E\n"})
public final class RenderUtils
implements MinecraftInstance {
    @NotNull
    public static final RenderUtils INSTANCE;
    public static final int CLIENT_COLOR = -16748545;
    public static final int CLIENT_COLOR_HALF_ALPHA = 2130735103;
    @NotNull
    private static final Map<Integer, Boolean> glCapMap;
    @NotNull
    private static final int[] DISPLAY_LISTS_2D;
    private static int deltaTime;
    private static final int CIRCLE_STEPS = 40;
    @NotNull
    private static final Point3d[] circlePoints;
    @NotNull
    private static final Map<ColorValue, Map<Integer, ColorValueCache>> colorValueCache;

    private RenderUtils() {
    }

    public final int getDeltaTime() {
        return deltaTime;
    }

    public final void setDeltaTime(int n) {
        deltaTime = n;
    }

    public final void withClipping(@NotNull Function0<Unit> main, @NotNull Function0<Unit> toClip) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(toClip, "toClip");
        boolean $i$f$withClipping = false;
        ClientUtils.INSTANCE.disableFastRender();
        OutlineUtils.checkSetupFBO();
        GL11.glPushMatrix();
        GlStateManager.disableAlpha();
        GL11.glEnable(2960);
        GL11.glStencilFunc(519, 1, 1);
        GL11.glStencilOp(7681, 7681, 7681);
        GL11.glStencilMask(1);
        GL11.glClear(1024);
        main.invoke();
        GL11.glStencilFunc(514, 1, 1);
        GL11.glStencilOp(7680, 7680, 7680);
        GL11.glStencilMask(0);
        toClip.invoke();
        GL11.glStencilMask(255);
        GL11.glDisable(2960);
        GlStateManager.enableAlpha();
        GL11.glPopMatrix();
    }

    public final void withOutline(@NotNull Function0<Unit> main, @NotNull Function0<Unit> toOutline) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(toOutline, "toOutline");
        boolean $i$f$withOutline = false;
        ClientUtils.INSTANCE.disableFastRender();
        OutlineUtils.checkSetupFBO();
        GL11.glPushMatrix();
        GlStateManager.disableAlpha();
        GL11.glEnable(2960);
        GL11.glClear(1024);
        GL11.glStencilFunc(519, 1, 1);
        GL11.glStencilOp(7680, 7680, 7681);
        GL11.glStencilMask(1);
        main.invoke();
        GL11.glStencilFunc(514, 0, 1);
        GL11.glStencilOp(7680, 7680, 7680);
        GL11.glStencilMask(0);
        toOutline.invoke();
        GL11.glStencilMask(255);
        GL11.glDisable(2960);
        GlStateManager.enableAlpha();
        GL11.glPopMatrix();
    }

    public final double deltaTimeNormalized(int ticks) {
        return RangesKt.coerceAtMost(MathExtensionsKt.safeDivD(deltaTime, (double)ticks * 50.0), 1.0);
    }

    public static /* synthetic */ double deltaTimeNormalized$default(RenderUtils renderUtils, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = 1;
        }
        return renderUtils.deltaTimeNormalized(n);
    }

    @JvmStatic
    public static final void drawBlockDamageText(@NotNull BlockPos $this$drawBlockDamageText, float currentDamage, @NotNull FontRenderer font, boolean fontShadow, int color, float scale) {
        Intrinsics.checkNotNullParameter($this$drawBlockDamageText, "<this>");
        Intrinsics.checkNotNullParameter(font, "font");
        if (!(0.0f <= currentDamage ? currentDamage <= 1.0f : false)) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        int progress = (int)RangesKt.coerceIn(currentDamage * (float)100, 0.0f, 100.0f);
        String progressText = progress + "%";
        GL11.glPushAttrib(8192);
        GL11.glPushMatrix();
        Vec3 vec3 = BlockExtensionKt.getCenter($this$drawBlockDamageText);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        GL11.glTranslated(x, y, z);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        int[] nArray = new int[]{2896, 2929};
        INSTANCE.disableGlCap(nArray);
        INSTANCE.enableGlCap(3042);
        GL11.glBlendFunc(770, 771);
        double renderScale = RangesKt.coerceAtLeast(RenderUtils.INSTANCE.getMc().thePlayer.getDistanceSq($this$drawBlockDamageText) / (double)8.0f, 1.5) / (double)150.0f * (double)scale;
        GL11.glScaled(-renderScale, -renderScale, renderScale);
        float width = (float)font.getStringWidth(progressText) * 0.5f;
        font.drawString(progressText, -width, Intrinsics.areEqual(font, Fonts.INSTANCE.getMinecraftFont()) ? 1.0f : 1.5f, color, fontShadow);
        INSTANCE.resetCaps();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    public final void drawBlockBox(@NotNull BlockPos blockPos, @NotNull Color color, boolean outline) {
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        Intrinsics.checkNotNullParameter(color, "color");
        RenderManager renderManager = this.getMc().getRenderManager();
        Vec3 vec3 = BlockExtensionKt.toVec(blockPos);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        AxisAlignedBB axisAlignedBB = null;
        axisAlignedBB = AxisAlignedBB.fromBounds(x, y, z, x + 1.0, y + 1.0, z + 1.0);
        Block block = BlockExtensionKt.getBlock(blockPos);
        if (block != null) {
            Block block2 = block;
            boolean bl = false;
            EntityPlayerSP player = RenderUtils.INSTANCE.getMc().thePlayer;
            Intrinsics.checkNotNull(player);
            Vec3 pos = MathExtensionsKt.unaryMinus(PlayerExtensionKt.interpolatedPosition$default(player, PlayerExtensionKt.getLastTickPos(player), null, 2, null));
            double f = 0.002f;
            block2.setBlockBoundsBasedOnState(RenderUtils.INSTANCE.getMc().theWorld, blockPos);
            AxisAlignedBB axisAlignedBB2 = block2.getSelectedBoundingBox(RenderUtils.INSTANCE.getMc().theWorld, blockPos).expand(f, f, f);
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB2, "expand(...)");
            axisAlignedBB = MathExtensionsKt.offset(axisAlignedBB2, pos);
        }
        GL11.glBlendFunc(770, 771);
        this.enableGlCap(3042);
        int[] nArray = new int[]{3553, 2929};
        this.disableGlCap(nArray);
        GL11.glDepthMask(false);
        this.glColor(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha() != 255 ? color.getAlpha() : (outline ? 26 : 35));
        AxisAlignedBB axisAlignedBB3 = axisAlignedBB;
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB3, "element");
        this.drawFilledBox(axisAlignedBB3);
        if (outline) {
            GL11.glLineWidth(1.0f);
            this.enableGlCap(2848);
            this.glColor(color);
            AxisAlignedBB axisAlignedBB4 = axisAlignedBB;
            Intrinsics.checkNotNullExpressionValue(axisAlignedBB4, "element");
            this.drawSelectionBoundingBox(axisAlignedBB4);
        }
        GlStateManager.resetColor();
        GL11.glDepthMask(true);
        this.resetCaps();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawSelectionBoundingBox(@NotNull AxisAlignedBB boundingBox) {
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawSelectionBoundingBox_u24lambda_u241 = worldRenderer;
            boolean bl = false;
            $this$drawSelectionBoundingBox_u24lambda_u241.begin(3, DefaultVertexFormats.POSITION);
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.minY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.minY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.minY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.minY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.minY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.maxY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.maxY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.maxY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.maxY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.minX, boundingBox.minY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.minY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.minZ).endVertex();
            $this$drawSelectionBoundingBox_u24lambda_u241.pos(boundingBox.maxX, boundingBox.minY, boundingBox.minZ).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void drawCircle(@NotNull EntityLivingBase entity, float speed, @NotNull ClosedFloatingPointRange<Float> height, float size, boolean filled, boolean withHeight, @Nullable ClosedFloatingPointRange<Float> circleY, int startColor, int endColor) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(height, "height");
        RenderManager manager = this.getMc().getRenderManager();
        List positions = new ArrayList();
        double renderX = manager.viewerPosX;
        double renderY = manager.viewerPosY;
        double renderZ = manager.viewerPosZ;
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(2884);
        GL11.glEnable(3008);
        GL11.glDepthMask(false);
        GL11.glAlphaFunc(516, 0.0f);
        this.getMc().entityRenderer.disableLightmap();
        GlStateManager.shadeModel(7425);
        float a1 = (float)(startColor >> 24 & 0xFF) / 255.0f;
        float r1 = (float)(startColor >> 16 & 0xFF) / 255.0f;
        float g1 = (float)(startColor >> 8 & 0xFF) / 255.0f;
        float b1 = (float)(startColor & 0xFF) / 255.0f;
        float a2 = (float)(endColor >> 24 & 0xFF) / 255.0f;
        float r2 = (float)(endColor >> 16 & 0xFF) / 255.0f;
        float g2 = (float)(endColor >> 8 & 0xFF) / 255.0f;
        float b2 = (float)(endColor & 0xFF) / 255.0f;
        float breathingT = AnimationUtil.INSTANCE.breathe(speed);
        float entityHeight = (float)(PlayerExtensionKt.getHitBox((Entity)((Entity)entity)).maxY - PlayerExtensionKt.getHitBox((Entity)((Entity)entity)).minY);
        Render render = this.getMc().getRenderManager().getEntityRenderObject(entity);
        float width = (render != null ? render.shadowSize : 0.5f) + size;
        float animatedHeight = MathExtensionsKt.lerpWith(RangesKt.rangeTo(0.0f, entityHeight), (Number)Float.valueOf(MathExtensionsKt.lerpWith(RangesKt.rangeTo(((Number)height.getEndInclusive()).floatValue(), ((Number)height.getStart()).floatValue()), (Number)Float.valueOf(breathingT))));
        ClosedFloatingPointRange<Float> closedFloatingPointRange = circleY;
        float animatedCircleY = MathExtensionsKt.lerpWith(RangesKt.rangeTo(0.0f, entityHeight), (Number)Float.valueOf(closedFloatingPointRange != null ? MathExtensionsKt.lerpWith(closedFloatingPointRange, (Number)Float.valueOf(breathingT)) : 0.0f));
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer buffer = tessellator.getWorldRenderer();
        if (filled) {
            buffer.begin(6, DefaultVertexFormats.POSITION_COLOR);
        }
        Vec3 pos = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getPrevPos(entity), null, 2, null);
        boolean bl = false;
        Point3d[] $this$forEachIndexed$iv = circlePoints;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Point3d item$iv : $this$forEachIndexed$iv) {
            void it;
            int n = index$iv++;
            Point3d point3d = item$iv;
            int index = n;
            boolean bl2 = false;
            Vec3 p = MathExtensionsKt.plus(pos, new Vec3(it.x * (double)width, it.y + (double)animatedCircleY, it.z * (double)width));
            Collection collection = positions;
            double[] dArray = new double[]{p.xCoord, p.yCoord, p.zCoord};
            collection.add(dArray);
            if (!filled) continue;
            buffer.pos(p.xCoord - renderX, p.yCoord - renderY, p.zCoord - renderZ).color(r1, g1, b1, a1).endVertex();
        }
        if (filled) {
            tessellator.draw();
        }
        if (withHeight) {
            buffer.begin(7, DefaultVertexFormats.POSITION_COLOR);
            Iterable $this$forEachIndexed$iv2 = positions;
            boolean $i$f$forEachIndexed2 = false;
            int index$iv2 = 0;
            for (Object item$iv : $this$forEachIndexed$iv2) {
                double[] endPos;
                void pos2;
                int n;
                if ((n = index$iv2++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                double[] dArray = (double[])item$iv;
                int index = n;
                boolean bl3 = false;
                if ((double[])CollectionsKt.getOrNull(positions, index + 1) == null) continue;
                buffer.pos((double)(pos2[0] - renderX), (double)(pos2[1] - renderY), (double)(pos2[2] - renderZ)).color(r1, g1, b1, a1).endVertex();
                buffer.pos(endPos[0] - renderX, endPos[1] - renderY, endPos[2] - renderZ).color(r1, g1, b1, a1).endVertex();
                buffer.pos(endPos[0] - renderX, endPos[1] - renderY + (double)animatedHeight, endPos[2] - renderZ).color(r2, g2, b2, a2).endVertex();
                buffer.pos((double)(pos2[0] - renderX), (double)(pos2[1] - renderY + (double)animatedHeight), (double)(pos2[2] - renderZ)).color(r2, g2, b2, a2).endVertex();
            }
            tessellator.draw();
        }
        GlStateManager.shadeModel(7424);
        GL11.glDisable(3008);
        GL11.glDisable(3042);
        GL11.glEnable(2884);
        GL11.glDepthMask(true);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    public static /* synthetic */ void drawCircle$default(RenderUtils renderUtils, EntityLivingBase entityLivingBase, float f, ClosedFloatingPointRange closedFloatingPointRange, float f2, boolean bl, boolean bl2, ClosedFloatingPointRange closedFloatingPointRange2, int n, int n2, int n3, Object object) {
        if ((n3 & 0x40) != 0) {
            closedFloatingPointRange2 = null;
        }
        renderUtils.drawCircle(entityLivingBase, f, closedFloatingPointRange, f2, bl, bl2, closedFloatingPointRange2, n, n2);
    }

    public final void drawHueCircle(@NotNull Vec3 position, float radius, @NotNull Color innerColor, @NotNull Color outerColor) {
        Point3d pos;
        int index;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(innerColor, "innerColor");
        Intrinsics.checkNotNullParameter(outerColor, "outerColor");
        RenderManager manager = this.getMc().getRenderManager();
        double renderX = manager.viewerPosX;
        double renderY = manager.viewerPosY;
        double renderZ = manager.viewerPosZ;
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glDisable(2929);
        GL11.glDisable(2884);
        GL11.glEnable(3008);
        GL11.glAlphaFunc(516, 0.0f);
        this.getMc().entityRenderer.disableLightmap();
        GL11.glBegin(6);
        Point3d[] $this$forEachIndexed$iv = circlePoints;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Point3d item$iv : $this$forEachIndexed$iv) {
            int n = index$iv++;
            Point3d point3d = item$iv;
            index = n;
            boolean bl = false;
            double innerX = pos.x * (double)radius;
            double innerZ = pos.z * (double)radius;
            Color innerHue = ColorUtils.INSTANCE.shiftHue(innerColor, index / 40);
            GL11.glColor4f((float)innerHue.getRed() / 255.0f, (float)innerHue.getGreen() / 255.0f, (float)innerHue.getBlue() / 255.0f, (float)innerColor.getAlpha() / 255.0f);
            GL11.glVertex3d(position.xCoord - renderX + innerX, position.yCoord - renderY, position.zCoord - renderZ + innerZ);
        }
        GL11.glEnd();
        GL11.glBegin(2);
        $this$forEachIndexed$iv = circlePoints;
        $i$f$forEachIndexed = false;
        index$iv = 0;
        for (Point3d item$iv : $this$forEachIndexed$iv) {
            int n = index$iv++;
            pos = item$iv;
            index = n;
            boolean bl = false;
            double outerX = pos.x * (double)radius;
            double outerZ = pos.z * (double)radius;
            Color outerHue = ColorUtils.INSTANCE.shiftHue(outerColor, index / 40);
            GL11.glColor4f((float)outerHue.getRed() / 255.0f, (float)outerHue.getGreen() / 255.0f, (float)outerHue.getAlpha() / 255.0f, (float)outerColor.getAlpha() / 255.0f);
            GL11.glVertex3d(position.xCoord - renderX + outerX, position.yCoord - renderY, position.zCoord - renderZ + outerZ);
        }
        GL11.glEnd();
        GL11.glEnable(2884);
        GL11.glEnable(2929);
        GL11.glDisable(3008);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawDome(@NotNull Vec3 pos, double hRadius, double vRadius, @Nullable Float lineWidth, @NotNull Color color, int renderMode) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(color, "color");
        Integer[] integerArray = new Integer[]{1, 4, 7};
        if (!ArraysKt.contains(integerArray, Integer.valueOf(renderMode))) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        RenderManager renderManager = this.getMc().getRenderManager();
        if (renderManager == null) {
            return;
        }
        RenderManager manager = renderManager;
        double renderX = manager.viewerPosX;
        double renderY = manager.viewerPosY;
        double renderZ = manager.viewerPosZ;
        double posX = MathExtensionsKt.component1(pos);
        double posY = MathExtensionsKt.component2(pos);
        double posZ = MathExtensionsKt.component3(pos);
        double vStep = 0.15707963267948966;
        double hStep = 0.15707963267948966;
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        Float f = lineWidth;
        if (f != null) {
            float it = ((Number)f).floatValue();
            boolean bl = false;
            GL11.glLineWidth(it);
        }
        GL11.glDisable(2929);
        GL11.glDisable(2884);
        GL11.glEnable(3008);
        GL11.glAlphaFunc(516, 0.0f);
        GL11.glTranslated(-renderX, -renderY, -renderZ);
        this.glColor(color);
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawDome_u24lambda_u248 = worldRenderer;
            boolean bl = false;
            $this$drawDome_u24lambda_u248.begin(renderMode, DefaultVertexFormats.POSITION);
            Pair<Integer, Integer> min = renderMode != 4 ? TuplesKt.to(0, 0) : TuplesKt.to(-1, 1);
            for (int i2 = ((Number)min.getFirst()).intValue(); i2 < 20; ++i2) {
                double vAngle1 = (double)i2 * vStep;
                double vAngle2 = (double)(i2 + 1) * vStep;
                block8: for (int j = ((Number)min.getSecond()).intValue(); j < 40; ++j) {
                    double hAngle1 = (double)j * hStep;
                    double hAngle2 = (double)(j + 1) * hStep;
                    double[] p1 = INSTANCE.calculateDomeVertex(posX, posY, posZ, vAngle1, hAngle1, hRadius, vRadius);
                    double[] p2 = INSTANCE.calculateDomeVertex(posX, posY, posZ, vAngle2, hAngle1, hRadius, vRadius);
                    double[] p3 = INSTANCE.calculateDomeVertex(posX, posY, posZ, vAngle2, hAngle2, hRadius, vRadius);
                    double[] p4 = INSTANCE.calculateDomeVertex(posX, posY, posZ, vAngle1, hAngle2, hRadius, vRadius);
                    switch (renderMode) {
                        case 7: {
                            $this$drawDome_u24lambda_u248.pos(p1[0], p1[1], p1[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p2[0], p2[1], p2[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p3[0], p3[1], p3[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p4[0], p4[1], p4[2]).endVertex();
                            continue block8;
                        }
                        case 1: 
                        case 4: {
                            $this$drawDome_u24lambda_u248.pos(p1[0], p1[1], p1[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p2[0], p2[1], p2[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p2[0], p2[1], p2[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p3[0], p3[1], p3[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p3[0], p3[1], p3[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p4[0], p4[1], p4[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p4[0], p4[1], p4[2]).endVertex();
                            $this$drawDome_u24lambda_u248.pos(p1[0], p1[1], p1[2]).endVertex();
                        }
                    }
                }
            }
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        GL11.glEnable(2884);
        GL11.glEnable(2929);
        GL11.glDisable(3008);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    public static /* synthetic */ void drawDome$default(RenderUtils renderUtils, Vec3 vec3, double d2, double d3, Float f, Color color, int n, int n2, Object object) {
        if ((n2 & 8) != 0) {
            f = null;
        }
        renderUtils.drawDome(vec3, d2, d3, f, color, n);
    }

    private final double[] calculateDomeVertex(double entityX, double entityY, double entityZ, double theta, double phi, double horizontalRadius, double verticalRadius) {
        double[] dArray = new double[]{entityX + horizontalRadius * Math.sin(theta) * Math.cos(phi), entityY + verticalRadius * Math.cos(theta), entityZ + horizontalRadius * Math.sin(theta) * Math.sin(phi)};
        return dArray;
    }

    public final void drawConesForEntities(@NotNull Function0<Unit> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        GlStateManager.pushAttrib();
        GlStateManager.pushMatrix();
        GlStateManager.disableTexture2D();
        GlStateManager.disableCull();
        GlStateManager.enableBlend();
        GL11.glEnable(2929);
        GlStateManager.depthMask(false);
        GlStateManager.blendFunc(770, 771);
        f.invoke();
        GlStateManager.resetColor();
        GlStateManager.enableTexture2D();
        GlStateManager.depthMask(true);
        GlStateManager.enableCull();
        GlStateManager.disableBlend();
        GL11.glDisable(2929);
        GlStateManager.popMatrix();
        GlStateManager.popAttrib();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawCone(float width, float height, boolean useTexture) {
        if (useTexture) {
            this.getMc().getTextureManager().bindTexture(new ResourceLocation("avocado/textures/hat.png"));
            GlStateManager.enableTexture2D();
            GlStateManager.depthMask(true);
        }
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawCone_u24lambda_u249 = worldRenderer;
            boolean bl = false;
            $this$drawCone_u24lambda_u249.begin(6, useTexture ? DefaultVertexFormats.POSITION_TEX : DefaultVertexFormats.POSITION);
            if (useTexture) {
                $this$drawCone_u24lambda_u249.pos(0.0, height, 0.0).tex(0.5, 0.5).endVertex();
            } else {
                $this$drawCone_u24lambda_u249.pos(0.0, height, 0.0).endVertex();
            }
            for (Point3d point : circlePoints) {
                if (useTexture) {
                    double u = 0.5 + 0.5 * point.x;
                    double v = 0.5 + 0.5 * point.z;
                    $this$drawCone_u24lambda_u249.pos(point.x * (double)width, 0.0, point.z * (double)width).tex(u, v).endVertex();
                    continue;
                }
                $this$drawCone_u24lambda_u249.pos(point.x * (double)width, 0.0, point.z * (double)width).endVertex();
            }
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    public static /* synthetic */ void drawCone$default(RenderUtils renderUtils, float f, float f2, boolean bl, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        renderUtils.drawCone(f, f2, bl);
    }

    public final void drawEntityBox(@NotNull Entity entity, @NotNull Color color, boolean outline) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(color, "color");
        GL11.glBlendFunc(770, 771);
        this.enableGlCap(3042);
        Object object = new int[]{3553, 2929};
        this.disableGlCap((int)object);
        GL11.glDepthMask(false);
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
        RenderManager renderManager = this.getMc().getRenderManager();
        Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
        object = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1((Vec3)object);
        double y = MathExtensionsKt.component2((Vec3)object);
        double z = MathExtensionsKt.component3((Vec3)object);
        AxisAlignedBB entityBox = PlayerExtensionKt.getHitBox(entity);
        AxisAlignedBB axisAlignedBB = AxisAlignedBB.fromBounds(entityBox.minX - entity.posX + x - 0.05, entityBox.minY - entity.posY + y, entityBox.minZ - entity.posZ + z - 0.05, entityBox.maxX - entity.posX + x + 0.05, entityBox.maxY - entity.posY + y + 0.15, entityBox.maxZ - entity.posZ + z + 0.05);
        if (outline) {
            GL11.glLineWidth(1.0f);
            this.enableGlCap(2848);
            this.glColor(color.getRed(), color.getGreen(), color.getBlue(), 95);
            Intrinsics.checkNotNull(axisAlignedBB);
            this.drawSelectionBoundingBox(axisAlignedBB);
        }
        this.glColor(color.getRed(), color.getGreen(), color.getBlue(), outline ? 26 : 35);
        Intrinsics.checkNotNull(axisAlignedBB);
        this.drawFilledBox(axisAlignedBB);
        GlStateManager.resetColor();
        GL11.glDepthMask(true);
        this.resetCaps();
    }

    public final void drawPosBox(double x, double y, double z, float width, float height, @NotNull Color color, boolean outline) {
        Intrinsics.checkNotNullParameter(color, "color");
        Vec3 vec3 = new Vec3(x, y, z);
        RenderManager renderManager = this.getMc().getRenderManager();
        Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double adjustedX = MathExtensionsKt.component1(vec32);
        double adjustedY = MathExtensionsKt.component2(vec32);
        double adjustedZ = MathExtensionsKt.component3(vec32);
        AxisAlignedBB axisAlignedBB = AxisAlignedBB.fromBounds(adjustedX - (double)(width / (float)2), adjustedY, adjustedZ - (double)(width / (float)2), adjustedX + (double)(width / (float)2), adjustedY + (double)height, adjustedZ + (double)(width / (float)2));
        GL11.glBlendFunc(770, 771);
        this.enableGlCap(3042);
        int[] nArray = new int[]{3553, 2929};
        this.disableGlCap(nArray);
        GL11.glDepthMask(false);
        if (outline) {
            GL11.glLineWidth(1.0f);
            this.enableGlCap(2848);
            this.glColor(color.getRed(), color.getGreen(), color.getBlue(), 95);
            Intrinsics.checkNotNull(axisAlignedBB);
            this.drawSelectionBoundingBox(axisAlignedBB);
        }
        this.glColor(color.getRed(), color.getGreen(), color.getBlue(), outline ? 26 : 35);
        Intrinsics.checkNotNull(axisAlignedBB);
        this.drawFilledBox(axisAlignedBB);
        GlStateManager.resetColor();
        GL11.glDepthMask(true);
        this.resetCaps();
    }

    public final void drawBacktrackBox(@NotNull AxisAlignedBB axisAlignedBB, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(axisAlignedBB, "axisAlignedBB");
        Intrinsics.checkNotNullParameter(color, "color");
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(2.0f);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        this.glColor(color.getRed(), color.getGreen(), color.getBlue(), 90);
        this.drawFilledBox(axisAlignedBB);
        GlStateManager.resetColor();
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
    }

    public final void drawAxisAlignedBB(@NotNull AxisAlignedBB axisAlignedBB, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(axisAlignedBB, "axisAlignedBB");
        Intrinsics.checkNotNullParameter(color, "color");
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(2.0f);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        this.glColor(color);
        this.drawFilledBox(axisAlignedBB);
        GlStateManager.resetColor();
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
    }

    public final void drawPlatform(double y, @NotNull Color color, double size) {
        Intrinsics.checkNotNullParameter(color, "color");
        double renderY = y - this.getMc().getRenderManager().renderPosY;
        AxisAlignedBB axisAlignedBB = AxisAlignedBB.fromBounds(size, renderY + 0.02, size, -size, renderY, -size);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "fromBounds(...)");
        this.drawAxisAlignedBB(axisAlignedBB, color);
    }

    public final void drawPlatform(@NotNull Entity entity, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(color, "color");
        Vec3 vec3 = PlayerExtensionKt.interpolatedPosition$default(entity, PlayerExtensionKt.getLastTickPos(entity), null, 2, null);
        RenderManager renderManager = this.getMc().getRenderManager();
        Intrinsics.checkNotNullExpressionValue(renderManager, "getRenderManager(...)");
        Vec3 deltaPos = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        AxisAlignedBB axisAlignedBB = entity.getEntityBoundingBox();
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
        AxisAlignedBB axisAlignedBB2 = MathExtensionsKt.offset(axisAlignedBB, MathExtensionsKt.plus(MathExtensionsKt.unaryMinus(PlayerExtensionKt.getCurrPos(entity)), deltaPos));
        AxisAlignedBB axisAlignedBB3 = AxisAlignedBB.fromBounds(axisAlignedBB2.minX, axisAlignedBB2.maxY + 0.2, axisAlignedBB2.minZ, axisAlignedBB2.maxX, axisAlignedBB2.maxY + 0.26, axisAlignedBB2.maxZ);
        Intrinsics.checkNotNullExpressionValue(axisAlignedBB3, "fromBounds(...)");
        this.drawAxisAlignedBB(axisAlignedBB3, color);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawFilledBox(@NotNull AxisAlignedBB axisAlignedBB) {
        Intrinsics.checkNotNullParameter(axisAlignedBB, "axisAlignedBB");
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawFilledBox_u24lambda_u2410 = worldRenderer;
            boolean bl = false;
            $this$drawFilledBox_u24lambda_u2410.begin(7, DefaultVertexFormats.POSITION);
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.minX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.minZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.maxY, axisAlignedBB.maxZ).endVertex();
            $this$drawFilledBox_u24lambda_u2410.pos(axisAlignedBB.maxX, axisAlignedBB.minY, axisAlignedBB.maxZ).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    public final void drawRect(float x, float y, float x2, float y2, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.drawRect(x, y, x2, y2, color.getRGB());
    }

    public final void drawBorderedRect(float x, float y, float x2, float y2, float width, int borderColor, int rectColor) {
        this.drawRect(x, y, x2, y2, rectColor);
        this.drawBorder(x, y, x2, y2, width, borderColor);
    }

    public final void drawBorderedRect(int x, int y, int x2, int y2, @NotNull Number width, int borderColor, int rectColor) {
        Intrinsics.checkNotNullParameter(width, "width");
        this.drawRect(x, y, x2, y2, rectColor);
        this.drawBorder(x, y, x2, y2, width, borderColor);
    }

    public final void drawRoundedBorderRect(float x, float y, float x2, float y2, float width, int color1, int color2, float radius) {
        RenderUtils.drawRoundedRect$default(this, x, y, x2, y2, color1, radius, null, 64, null);
        this.drawRoundedBorder(x, y, x2, y2, width, color2, radius);
    }

    public final void drawRoundedBorderRectInt(int x, int y, int x2, int y2, int width, int color1, int color2, float radius) {
        RenderUtils.drawRoundedRectInt$default(this, x, y, x2, y2, color1, radius, null, 64, null);
        this.drawRoundedBorderInt(x, y, x2, y2, width, color2, radius);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawBorder(float x, float y, float x2, float y2, float width, int color) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        this.glColor(color);
        GL11.glLineWidth(width);
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawBorder_u24lambda_u2411 = worldRenderer;
            boolean bl = false;
            $this$drawBorder_u24lambda_u2411.begin(2, DefaultVertexFormats.POSITION);
            $this$drawBorder_u24lambda_u2411.pos(x2, y, 0.0).endVertex();
            $this$drawBorder_u24lambda_u2411.pos(x, y, 0.0).endVertex();
            $this$drawBorder_u24lambda_u2411.pos(x, y2, 0.0).endVertex();
            $this$drawBorder_u24lambda_u2411.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawBorder(int x, int y, int x2, int y2, @NotNull Number width, int color) {
        Intrinsics.checkNotNullParameter(width, "width");
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        this.glColor(color);
        GL11.glLineWidth(width.floatValue());
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawBorder_u24lambda_u2412 = worldRenderer;
            boolean bl = false;
            $this$drawBorder_u24lambda_u2412.begin(2, DefaultVertexFormats.POSITION);
            $this$drawBorder_u24lambda_u2412.pos(x2, y, 0.0).endVertex();
            $this$drawBorder_u24lambda_u2412.pos(x, y, 0.0).endVertex();
            $this$drawBorder_u24lambda_u2412.pos(x, y2, 0.0).endVertex();
            $this$drawBorder_u24lambda_u2412.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public final void drawRoundedBorder(float x, float y, float x2, float y2, float width, int color, float radius) {
        RenderUtils.renderRoundedBorder$default(this, x, y, x2, y2, color, width, radius, false, 128, null);
    }

    public final void drawRoundedBorderInt(int x, int y, int x2, int y2, float width, int color, float radius) {
        RenderUtils.renderRoundedBorder$default(this, x, y, x2, y2, color, width, radius, false, 128, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void renderRoundedBorder(float x1, float y1, float x2, float y2, int color, float width, float radius, boolean bottom) {
        float[] fArray = ColorUtils.INSTANCE.unpackARGBFloatValue(color);
        float alpha = fArray[0];
        float red = fArray[1];
        float green = fArray[2];
        float blue = fArray[3];
        float[] fArray2 = this.orderPoints(x1, y1, x2, y2);
        float newX1 = fArray2[0];
        float newY1 = fArray2[1];
        float newX2 = fArray2[2];
        float newY2 = fArray2[3];
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glLineWidth(width);
        GL11.glColor4f(red, green, blue, alpha);
        double radiusD = Math.min((double)radius, (double)Math.min(newX2 - newX1, newY2 - newY1) / 2.0);
        double[][] dArrayArray = new double[4][];
        double[] dArray = new double[]{(double)newX2 - radiusD, (double)newY2 - radiusD, 0.0};
        dArrayArray[0] = dArray;
        dArray = new double[]{(double)newX2 - radiusD, (double)newY1 + radiusD, 90.0};
        dArrayArray[1] = dArray;
        dArray = new double[]{(double)newX1 + radiusD, (double)newY1 + radiusD, 180.0};
        dArrayArray[2] = dArray;
        dArray = new double[]{(double)newX1 + radiusD, (double)newY2 - radiusD, 270.0};
        dArrayArray[3] = dArray;
        double[][] corners = dArrayArray;
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$renderRoundedBorder_u24lambda_u2413 = worldRenderer;
            boolean bl = false;
            $this$renderRoundedBorder_u24lambda_u2413.begin(bottom ? 2 : 3, DefaultVertexFormats.POSITION);
            int n = ((Object[])corners).length;
            block3: for (int j = 0; j < n; ++j) {
                double[] dArray2 = corners[j];
                double cx = dArray2[0];
                double cy = dArray2[1];
                double startAngle = dArray2[2];
                int i2 = 0;
                int n2 = ProgressionUtilKt.getProgressionLastElement(0, 90, 10);
                if (i2 > n2) continue;
                while (true) {
                    double angle = Math.toRadians(startAngle + (double)i2);
                    double x = cx + radiusD * Math.sin(angle);
                    double y = cy + radiusD * Math.cos(angle);
                    $this$renderRoundedBorder_u24lambda_u2413.pos(x, y, 0.0).endVertex();
                    if (i2 == n2) continue block3;
                    i2 += 10;
                }
            }
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    static /* synthetic */ void renderRoundedBorder$default(RenderUtils renderUtils, float f, float f2, float f3, float f4, int n, float f5, float f6, boolean bl, int n2, Object object) {
        if ((n2 & 0x80) != 0) {
            bl = true;
        }
        renderUtils.renderRoundedBorder(f, f2, f3, f4, n, f5, f6, bl);
    }

    public final void drawRoundedBorderedWithoutBottom(float x1, float y1, float x2, float y2, int color, float width, float radius) {
        this.renderRoundedBorder(x1, y1, x2, y2, color, width, radius, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void quickDrawRect(float x, float y, float x2, float y2) {
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$quickDrawRect_u24lambda_u2414 = worldRenderer;
            boolean bl = false;
            $this$quickDrawRect_u24lambda_u2414.begin(7, DefaultVertexFormats.POSITION);
            $this$quickDrawRect_u24lambda_u2414.pos(x2, y, 0.0).endVertex();
            $this$quickDrawRect_u24lambda_u2414.pos(x, y, 0.0).endVertex();
            $this$quickDrawRect_u24lambda_u2414.pos(x, y2, 0.0).endVertex();
            $this$quickDrawRect_u24lambda_u2414.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawRect(float x, float y, float x2, float y2, int color) {
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        this.glColor(color);
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawRect_u24lambda_u2415 = worldRenderer;
            boolean bl = false;
            $this$drawRect_u24lambda_u2415.begin(7, DefaultVertexFormats.POSITION);
            $this$drawRect_u24lambda_u2415.pos(x2, y, 0.0).endVertex();
            $this$drawRect_u24lambda_u2415.pos(x, y, 0.0).endVertex();
            $this$drawRect_u24lambda_u2415.pos(x, y2, 0.0).endVertex();
            $this$drawRect_u24lambda_u2415.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glPopMatrix();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawRect(int x, int y, int x2, int y2, int color) {
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        this.glColor(color);
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawRect_u24lambda_u2416 = worldRenderer;
            boolean bl = false;
            $this$drawRect_u24lambda_u2416.begin(7, DefaultVertexFormats.POSITION);
            $this$drawRect_u24lambda_u2416.pos(x2, y, 0.0).endVertex();
            $this$drawRect_u24lambda_u2416.pos(x, y, 0.0).endVertex();
            $this$drawRect_u24lambda_u2416.pos(x, y2, 0.0).endVertex();
            $this$drawRect_u24lambda_u2416.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glPopMatrix();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void quickDrawRect(float x, float y, float x2, float y2, int color) {
        GL11.glPushMatrix();
        this.glColor(color);
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$quickDrawRect_u24lambda_u2417 = worldRenderer;
            boolean bl = false;
            $this$quickDrawRect_u24lambda_u2417.begin(7, DefaultVertexFormats.POSITION);
            $this$quickDrawRect_u24lambda_u2417.pos(x2, y, 0.0).endVertex();
            $this$quickDrawRect_u24lambda_u2417.pos(x, y, 0.0).endVertex();
            $this$quickDrawRect_u24lambda_u2417.pos(x, y2, 0.0).endVertex();
            $this$quickDrawRect_u24lambda_u2417.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glPopMatrix();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void quickDrawBorderedRect(float x, float y, float x2, float y2, float width, int color1, int color2) {
        this.quickDrawRect(x, y, x2, y2, color2);
        this.glColor(color1);
        GL11.glLineWidth(width);
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$quickDrawBorderedRect_u24lambda_u2418 = worldRenderer;
            boolean bl = false;
            $this$quickDrawBorderedRect_u24lambda_u2418.begin(2, DefaultVertexFormats.POSITION);
            $this$quickDrawBorderedRect_u24lambda_u2418.pos(x2, y, 0.0).endVertex();
            $this$quickDrawBorderedRect_u24lambda_u2418.pos(x, y, 0.0).endVertex();
            $this$quickDrawBorderedRect_u24lambda_u2418.pos(x, y2, 0.0).endVertex();
            $this$quickDrawBorderedRect_u24lambda_u2418.pos(x2, y2, 0.0).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    public final void drawGradientRect(@NotNull Number left, @NotNull Number top, @NotNull Number right, @NotNull Number bottom, int startColor, int endColor, float zLevel) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        float a1 = (float)(startColor >> 24 & 0xFF) / 255.0f;
        float r1 = (float)(startColor >> 16 & 0xFF) / 255.0f;
        float g1 = (float)(startColor >> 8 & 0xFF) / 255.0f;
        float b1 = (float)(startColor & 0xFF) / 255.0f;
        float a2 = (float)(endColor >> 24 & 0xFF) / 255.0f;
        float r2 = (float)(endColor >> 16 & 0xFF) / 255.0f;
        float g2 = (float)(endColor >> 8 & 0xFF) / 255.0f;
        float b2 = (float)(endColor & 0xFF) / 255.0f;
        GlStateManager.pushMatrix();
        GlStateManager.disableTexture2D();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.shadeModel(7425);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer buffer = tessellator.getWorldRenderer();
        buffer.begin(7, DefaultVertexFormats.POSITION_COLOR);
        buffer.pos(right.doubleValue(), top.doubleValue(), zLevel).color(r2, g2, b2, a2).endVertex();
        buffer.pos(left.doubleValue(), top.doubleValue(), zLevel).color(r1, g1, b1, a1).endVertex();
        buffer.pos(left.doubleValue(), bottom.doubleValue(), zLevel).color(r1, g1, b1, a1).endVertex();
        buffer.pos(right.doubleValue(), bottom.doubleValue(), zLevel).color(r2, g2, b2, a2).endVertex();
        tessellator.draw();
        GlStateManager.shadeModel(7424);
        GlStateManager.disableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableTexture2D();
        GlStateManager.popMatrix();
    }

    public final void drawLoadingCircle(float x, float y) {
        for (int i2 = 0; i2 < 4; ++i2) {
            int rot = (int)(System.nanoTime() / (long)5000000 * (long)i2 % (long)360);
            this.drawCircle(x, y, i2 * 10, rot - 180, rot);
        }
    }

    public final void drawRoundedRect(float x1, float y1, float x2, float y2, int color, float radius, @NotNull RoundedCorners cornersToRound) {
        Intrinsics.checkNotNullParameter((Object)cornersToRound, "cornersToRound");
        float[] fArray = ColorUtils.INSTANCE.unpackARGBFloatValue(color);
        float alpha = fArray[0];
        float red = fArray[1];
        float green = fArray[2];
        float blue = fArray[3];
        float[] fArray2 = this.orderPoints(x1, y1, x2, y2);
        float newX1 = fArray2[0];
        float newY1 = fArray2[1];
        float newX2 = fArray2[2];
        float newY2 = fArray2[3];
        this.drawRoundedRectangle(newX1, newY1, newX2, newY2, red, green, blue, alpha, radius, cornersToRound);
    }

    public static /* synthetic */ void drawRoundedRect$default(RenderUtils renderUtils, float f, float f2, float f3, float f4, int n, float f5, RoundedCorners roundedCorners, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            roundedCorners = RoundedCorners.ALL;
        }
        renderUtils.drawRoundedRect(f, f2, f3, f4, n, f5, roundedCorners);
    }

    public final void drawRoundedRect2(float x1, float y1, float x2, float y2, @NotNull Color color, float radius, @NotNull RoundedCorners cornersToRound) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter((Object)cornersToRound, "cornersToRound");
        float alpha = (float)color.getAlpha() / 255.0f;
        float red = (float)color.getRed() / 255.0f;
        float green = (float)color.getGreen() / 255.0f;
        float blue = (float)color.getBlue() / 255.0f;
        float[] fArray = this.orderPoints(x1, y1, x2, y2);
        float newX1 = fArray[0];
        float newY1 = fArray[1];
        float newX2 = fArray[2];
        float newY2 = fArray[3];
        this.drawRoundedRectangle(newX1, newY1, newX2, newY2, red, green, blue, alpha, radius, cornersToRound);
    }

    public static /* synthetic */ void drawRoundedRect2$default(RenderUtils renderUtils, float f, float f2, float f3, float f4, Color color, float f5, RoundedCorners roundedCorners, int n, Object object) {
        if ((n & 0x40) != 0) {
            roundedCorners = RoundedCorners.ALL;
        }
        renderUtils.drawRoundedRect2(f, f2, f3, f4, color, f5, roundedCorners);
    }

    public final void drawRoundedRect3(float x1, float y1, float x2, float y2, int rgba, float radius, @NotNull RoundedCorners cornersToRound) {
        Intrinsics.checkNotNullParameter((Object)cornersToRound, "cornersToRound");
        float alpha = (float)(rgba >>> 24 & 0xFF) / 255.0f;
        float red = (float)(rgba >>> 16 & 0xFF) / 255.0f;
        float green = (float)(rgba >>> 8 & 0xFF) / 255.0f;
        float blue = (float)(rgba & 0xFF) / 255.0f;
        float[] fArray = this.orderPoints(x1, y1, x2, y2);
        float newX1 = fArray[0];
        float newY1 = fArray[1];
        float newX2 = fArray[2];
        float newY2 = fArray[3];
        this.drawRoundedRectangle(newX1, newY1, newX2, newY2, red, green, blue, alpha, radius, cornersToRound);
    }

    public static /* synthetic */ void drawRoundedRect3$default(RenderUtils renderUtils, float f, float f2, float f3, float f4, int n, float f5, RoundedCorners roundedCorners, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            roundedCorners = RoundedCorners.ALL;
        }
        renderUtils.drawRoundedRect3(f, f2, f3, f4, n, f5, roundedCorners);
    }

    public final void drawRoundedRectInt(int x1, int y1, int x2, int y2, int color, float radius, @NotNull RoundedCorners cornersToRound) {
        Intrinsics.checkNotNullParameter((Object)cornersToRound, "cornersToRound");
        float[] fArray = ColorUtils.INSTANCE.unpackARGBFloatValue(color);
        float alpha = fArray[0];
        float red = fArray[1];
        float green = fArray[2];
        float blue = fArray[3];
        float[] fArray2 = this.orderPoints(x1, y1, x2, y2);
        float newX1 = fArray2[0];
        float newY1 = fArray2[1];
        float newX2 = fArray2[2];
        float newY2 = fArray2[3];
        this.drawRoundedRectangle(newX1, newY1, newX2, newY2, red, green, blue, alpha, radius, cornersToRound);
    }

    public static /* synthetic */ void drawRoundedRectInt$default(RenderUtils renderUtils, int n, int n2, int n3, int n4, int n5, float f, RoundedCorners roundedCorners, int n6, Object object) {
        if ((n6 & 0x40) != 0) {
            roundedCorners = RoundedCorners.ALL;
        }
        renderUtils.drawRoundedRectInt(n, n2, n3, n4, n5, f, roundedCorners);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void drawRoundedRectangle(float x1, float y1, float x2, float y2, float red, float green, float blue, float alpha, float radius, RoundedCorners cornersToRound) {
        float[] fArray = this.orderPoints(x1, y1, x2, y2);
        float newX1 = fArray[0];
        float newY1 = fArray[1];
        float newX2 = fArray[2];
        float newY2 = fArray[3];
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glColor4f(red, green, blue, alpha);
        double radiusD = Math.min((double)radius, (double)Math.min(newX2 - newX1, newY2 - newY1) / 2.0);
        Pair[] pairArray = new Pair[4];
        double[] dArray = new double[]{(double)newX2 - radiusD, (double)newY2 - radiusD, 0.0, newX2, newY2};
        pairArray[0] = TuplesKt.to(Corner.BOTTOM_RIGHT, dArray);
        dArray = new double[]{(double)newX2 - radiusD, (double)newY1 + radiusD, 90.0, newX2, newY1};
        pairArray[1] = TuplesKt.to(Corner.TOP_RIGHT, dArray);
        dArray = new double[]{(double)newX1 + radiusD, (double)newY1 + radiusD, 180.0, newX1, newY1};
        pairArray[2] = TuplesKt.to(Corner.TOP_LEFT, dArray);
        dArray = new double[]{(double)newX1 + radiusD, (double)newY2 - radiusD, 270.0, newX1, newY2};
        pairArray[3] = TuplesKt.to(Corner.BOTTOM_LEFT, dArray);
        Pair[] corners = pairArray;
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawRoundedRectangle_u24lambda_u2419 = worldRenderer;
            boolean bl = false;
            $this$drawRoundedRectangle_u24lambda_u2419.begin(6, DefaultVertexFormats.POSITION);
            block3: for (Pair pair : corners) {
                Corner corner = (Corner)((Object)pair.component1());
                double[] directionData = (double[])pair.component2();
                double cx = directionData[0];
                double cy = directionData[1];
                double startAngle = directionData[2];
                double ox = directionData[3];
                double oy = directionData[4];
                if (cornersToRound.getCorners().contains((Object)corner)) {
                    int i2 = 0;
                    int n = ProgressionUtilKt.getProgressionLastElement(0, 90, 10);
                    if (i2 > n) continue;
                    while (true) {
                        double angle = Math.toRadians(startAngle + (double)i2);
                        double x = cx + radiusD * Math.sin(angle);
                        double y = cy + radiusD * Math.cos(angle);
                        $this$drawRoundedRectangle_u24lambda_u2419.pos(x, y, 0.0).endVertex();
                        if (i2 == n) continue block3;
                        i2 += 10;
                    }
                }
                $this$drawRoundedRectangle_u24lambda_u2419.pos(ox, oy, 0.0).endVertex();
            }
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.glColor(color);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    static /* synthetic */ void drawRoundedRectangle$default(RenderUtils renderUtils, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, RoundedCorners roundedCorners, int n, Object object) {
        if ((n & 0x200) != 0) {
            roundedCorners = RoundedCorners.ALL;
        }
        renderUtils.drawRoundedRectangle(f, f2, f3, f4, f5, f6, f7, f8, f9, roundedCorners);
    }

    private final float[] orderPoints(float x1, float y1, float x2, float y2) {
        float newX1 = Math.min(x1, x2);
        float newY1 = Math.min(y1, y2);
        float newX2 = Math.max(x1, x2);
        float newY2 = Math.max(y1, y2);
        float[] fArray = new float[]{newX1, newY1, newX2, newY2};
        return fArray;
    }

    public final void drawCircle(float x, float y, float radius, int start, int end) {
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        this.glColor(color);
        GL11.glEnable(2848);
        GL11.glLineWidth(2.0f);
        GL11.glBegin(3);
        for (float i2 = (float)end; i2 >= (float)start; i2 -= 4.0f) {
            float rad = MathExtensionsKt.toRadians(i2);
            GL11.glVertex2f(x + (float)Math.cos(rad) * (radius * 1.001f), y + (float)Math.sin(rad) * (radius * 1.001f));
        }
        GL11.glEnd();
        GL11.glDisable(2848);
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public final void drawFilledCircle(int xx, int yy, float radius, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        int sections = 50;
        double dAngle = Math.PI * 2 / (double)sections;
        float x = 0.0f;
        float y = 0.0f;
        GL11.glPushAttrib(8192);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glBegin(6);
        for (int i2 = 0; i2 < sections; ++i2) {
            x = (float)((double)radius * Math.sin((double)i2 * dAngle));
            y = (float)((double)radius * Math.cos((double)i2 * dAngle));
            GL11.glColor4f((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f);
            GL11.glVertex2f((float)xx + x, (float)yy + y);
        }
        GlStateManager.resetColor();
        GL11.glEnd();
        GL11.glPopAttrib();
    }

    public final void drawHead(@Nullable ResourceLocation skin, int x, int y, float u, float v, int uWidth, int vHeight, int width, int height, float tileWidth, float tileHeight, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        GL11.glPushMatrix();
        ResourceLocation resourceLocation = skin;
        if (resourceLocation == null) {
            ResourceLocation resourceLocation2 = this.getMc().thePlayer.getLocationSkin();
            resourceLocation = resourceLocation2;
            Intrinsics.checkNotNullExpressionValue(resourceLocation2, "getLocationSkin(...)");
        }
        ResourceLocation texture = resourceLocation;
        this.glColor(color);
        this.getMc().getTextureManager().bindTexture(texture);
        this.drawScaledCustomSizeModalRect(x, y, u, v, uWidth, vHeight, width, height, tileWidth, tileHeight);
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glPopMatrix();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawImage(@Nullable ResourceLocation image, @NotNull Number x, @NotNull Number y, int width, int height, @NotNull Color color, float radius) {
        Intrinsics.checkNotNullParameter(x, "x");
        Intrinsics.checkNotNullParameter(y, "y");
        Intrinsics.checkNotNullParameter(color, "color");
        GL11.glPushMatrix();
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask(false);
        GL14.glBlendFuncSeparate(770, 771, 1, 0);
        this.glColor(color);
        this.getMc().getTextureManager().bindTexture(image);
        if (radius > 0.0f) {
            float x1 = x.floatValue();
            float y1 = y.floatValue();
            float x2 = x1 + (float)width;
            float y2 = y1 + (float)height;
            double radiusD = Math.min((double)radius, (double)Math.min(width, height) / 2.0);
            boolean $i$f$drawWithTessellatorWorldRenderer = false;
            Tessellator instance$iv = Tessellator.getInstance();
            try {
                WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
                Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
                WorldRenderer $this$drawImage_u24lambda_u2420 = worldRenderer;
                boolean bl = false;
                $this$drawImage_u24lambda_u2420.begin(6, DefaultVertexFormats.POSITION_TEX);
                double[][] dArrayArray = new double[4][];
                double[] dArray = new double[]{(double)x2 - radiusD, (double)y2 - radiusD, 0.0};
                dArrayArray[0] = dArray;
                dArray = new double[]{(double)x2 - radiusD, (double)y1 + radiusD, 90.0};
                dArrayArray[1] = dArray;
                dArray = new double[]{(double)x1 + radiusD, (double)y1 + radiusD, 180.0};
                dArrayArray[2] = dArray;
                dArray = new double[]{(double)x1 + radiusD, (double)y2 - radiusD, 270.0};
                dArrayArray[3] = dArray;
                double[][] corners = dArrayArray;
                int n = ((Object[])corners).length;
                block3: for (int j = 0; j < n; ++j) {
                    double[] corner = corners[j];
                    double cx = corner[0];
                    double cy = corner[1];
                    double startAngle = corner[2];
                    int i2 = 0;
                    int n2 = ProgressionUtilKt.getProgressionLastElement(0, 90, 10);
                    if (i2 > n2) continue;
                    while (true) {
                        double angle = Math.toRadians(startAngle + (double)i2);
                        double px = cx + radiusD * Math.sin(angle);
                        double py = cy + radiusD * Math.cos(angle);
                        double texX = (px - (double)x1) / (double)width;
                        double texY = (py - (double)y1) / (double)height;
                        $this$drawImage_u24lambda_u2420.pos(px, py, 0.0).tex(texX, texY).endVertex();
                        if (i2 == n2) continue block3;
                        i2 += 10;
                    }
                }
            }
            finally {
                instance$iv.draw();
                GlStateManager.resetColor();
            }
        } else {
            this.drawModalRectWithCustomSizedTexture(x.floatValue(), y.floatValue(), 0.0f, 0.0f, width, height, width, height);
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        this.glColor(color2);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
        GL11.glPopMatrix();
    }

    public static /* synthetic */ void drawImage$default(RenderUtils renderUtils, ResourceLocation resourceLocation, Number number, Number number2, int n, int n2, Color color, float f, int n3, Object object) {
        if ((n3 & 0x20) != 0) {
            color = Color.WHITE;
        }
        if ((n3 & 0x40) != 0) {
            f = 0.0f;
        }
        renderUtils.drawImage(resourceLocation, number, number2, n, n2, color, f);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawModalRectWithCustomSizedTexture(float x, float y, float u, float v, float width, float height, float textureWidth, float textureHeight) {
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawModalRectWithCustomSizedTexture_u24lambda_u2421 = worldRenderer;
            boolean bl = false;
            float f = 1.0f / textureWidth;
            float f1 = 1.0f / textureHeight;
            $this$drawModalRectWithCustomSizedTexture_u24lambda_u2421.begin(7, DefaultVertexFormats.POSITION_TEX);
            $this$drawModalRectWithCustomSizedTexture_u24lambda_u2421.pos(x, y + height, 0.0).tex(u * f, (v + height) * f1).endVertex();
            $this$drawModalRectWithCustomSizedTexture_u24lambda_u2421.pos(x + width, y + height, 0.0).tex((u + width) * f, (v + height) * f1).endVertex();
            $this$drawModalRectWithCustomSizedTexture_u24lambda_u2421.pos(x + width, y, 0.0).tex((u + width) * f, v * f1).endVertex();
            $this$drawModalRectWithCustomSizedTexture_u24lambda_u2421.pos(x, y, 0.0).tex(u * f, v * f1).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawTexturedModalRect(int x, int y, int textureX, int textureY, int width, int height, float zLevel) {
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawTexturedModalRect_u24lambda_u2422 = worldRenderer;
            boolean bl = false;
            float f = 0.00390625f;
            float f1 = 0.00390625f;
            $this$drawTexturedModalRect_u24lambda_u2422.begin(7, DefaultVertexFormats.POSITION_TEX);
            $this$drawTexturedModalRect_u24lambda_u2422.pos(x, y + height, zLevel).tex((float)textureX * f, (float)(textureY + height) * f1).endVertex();
            $this$drawTexturedModalRect_u24lambda_u2422.pos(x + width, y + height, zLevel).tex((float)(textureX + width) * f, (float)(textureY + height) * f1).endVertex();
            $this$drawTexturedModalRect_u24lambda_u2422.pos(x + width, y, zLevel).tex((float)(textureX + width) * f, (float)textureY * f1).endVertex();
            $this$drawTexturedModalRect_u24lambda_u2422.pos(x, y, zLevel).tex((float)textureX * f, (float)textureY * f1).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    public final void glColor(int red, int green, int blue, int alpha) {
        GL11.glColor4f((float)red / 255.0f, (float)green / 255.0f, (float)blue / 255.0f, (float)alpha / 255.0f);
    }

    public final void glColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.glColor(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public final void glStateManagerColor(@NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        GlStateManager.color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, (float)color.getAlpha() / 255.0f);
    }

    private final void glColor(int hex) {
        this.glColor(hex >> 16 & 0xFF, hex >> 8 & 0xFF, hex & 0xFF, hex >> 24 & 0xFF);
    }

    public final void draw2D(@NotNull EntityLivingBase entity, double posX, double posY, double posZ, int color, int backgroundColor) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        GL11.glPushMatrix();
        GL11.glTranslated(posX, posY, posZ);
        GL11.glRotated(-((double)this.getMc().getRenderManager().playerViewY), 0.0, 1.0, 0.0);
        GL11.glScaled(-0.1, -0.1, 0.1);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        this.glColor(color);
        GL11.glCallList(DISPLAY_LISTS_2D[0]);
        this.glColor(backgroundColor);
        GL11.glCallList(DISPLAY_LISTS_2D[1]);
        GL11.glTranslated(0.0, (double)21 + -(entity.getEntityBoundingBox().maxY - entity.getEntityBoundingBox().minY) * (double)12, 0.0);
        this.glColor(color);
        GL11.glCallList(DISPLAY_LISTS_2D[2]);
        this.glColor(backgroundColor);
        GL11.glCallList(DISPLAY_LISTS_2D[3]);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public final void draw2D(@NotNull BlockPos blockPos, int color, int backgroundColor) {
        Intrinsics.checkNotNullParameter(blockPos, "blockPos");
        RenderManager renderManager = this.getMc().getRenderManager();
        Vec3 vec3 = MathExtensionsKt.offset(BlockExtensionKt.getCenter(blockPos), EnumFacing.DOWN, 0.5);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x = MathExtensionsKt.component1(vec32);
        double y = MathExtensionsKt.component2(vec32);
        double z = MathExtensionsKt.component3(vec32);
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        GL11.glRotated(-((double)renderManager.playerViewY), 0.0, 1.0, 0.0);
        GL11.glScaled(-0.1, -0.1, 0.1);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        this.glColor(color);
        GL11.glCallList(DISPLAY_LISTS_2D[0]);
        this.glColor(backgroundColor);
        GL11.glCallList(DISPLAY_LISTS_2D[1]);
        GL11.glTranslated(0.0, 9.0, 0.0);
        this.glColor(color);
        GL11.glCallList(DISPLAY_LISTS_2D[2]);
        this.glColor(backgroundColor);
        GL11.glCallList(DISPLAY_LISTS_2D[3]);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public final void drawQuarterCircle(int x, int y, float radius, @NotNull Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        this.glColor(color);
        GL11.glBegin(6);
        GL11.glVertex2f(x, y);
        for (int i2 = 5; i2 < 16; ++i2) {
            Point3d point = circlePoints[i2];
            GL11.glVertex2f((float)x + radius * (float)point.z, (float)y + radius * (float)point.x);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glPopMatrix();
    }

    public final void renderNameTag(@NotNull String string, double x, double y, double z) {
        Intrinsics.checkNotNullParameter(string, "string");
        RenderManager renderManager = this.getMc().getRenderManager();
        Vec3 vec3 = new Vec3(x, y, z);
        Intrinsics.checkNotNull(renderManager);
        Vec3 vec32 = MathExtensionsKt.minus(vec3, MathExtensionsKt.getRenderPos(renderManager));
        double x1 = MathExtensionsKt.component1(vec32);
        double y1 = MathExtensionsKt.component2(vec32);
        double z1 = MathExtensionsKt.component3(vec32);
        GL11.glPushMatrix();
        GL11.glTranslated(x1, y1, z1);
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        GL11.glScalef(-0.05f, -0.05f, 0.05f);
        this.setGlCap(2896, false);
        this.setGlCap(2929, false);
        this.setGlCap(3042, true);
        GL11.glBlendFunc(770, 771);
        int width = Fonts.INSTANCE.getFontProductSans40().getStringWidth(string) / 2;
        this.drawRect(-width - 1, -1, width + 1, Fonts.INSTANCE.getFontProductSans40().FONT_HEIGHT, Integer.MIN_VALUE);
        Fonts.INSTANCE.getFontProductSans40().drawString(string, -((float)width), 1.5f, Color.WHITE.getRGB(), true);
        this.resetCaps();
        GlStateManager.resetColor();
        GL11.glPopMatrix();
    }

    public final void drawLine(double x, double y, double x1, double y1, float width) {
        GL11.glDisable(3553);
        GL11.glLineWidth(width);
        GL11.glBegin(1);
        GL11.glVertex2d(x, y);
        GL11.glVertex2d(x1, y1);
        GL11.glEnd();
        GL11.glEnable(3553);
    }

    public final void makeScissorBox(float x, float y, float x2, float y2) {
        ScaledResolution scaledResolution = new ScaledResolution(this.getMc());
        int factor = scaledResolution.getScaleFactor();
        GL11.glScissor((int)(x * (float)factor), (int)(((float)scaledResolution.getScaledHeight() - y2) * (float)factor), (int)((x2 - x) * (float)factor), (int)((y2 - y) * (float)factor));
    }

    public final void resetCaps() {
        Map<Integer, Boolean> $this$forEach$iv = glCapMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<Integer, Boolean>> iterator2 = $this$forEach$iv.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry<Integer, Boolean> element$iv;
            Map.Entry<Integer, Boolean> entry = element$iv = iterator2.next();
            boolean bl = false;
            int cap = ((Number)entry.getKey()).intValue();
            boolean state = entry.getValue();
            INSTANCE.setGlState(cap, state);
        }
    }

    public final void enableGlCap(int cap) {
        this.setGlCap(cap, true);
    }

    public final void enableGlCap(int ... caps) {
        Intrinsics.checkNotNullParameter(caps, "caps");
        for (int cap : caps) {
            this.setGlCap(cap, true);
        }
    }

    public final void disableGlCap(int cap) {
        this.setGlCap(cap, true);
    }

    public final void disableGlCap(int ... caps) {
        Intrinsics.checkNotNullParameter(caps, "caps");
        for (int cap : caps) {
            this.setGlCap(cap, false);
        }
    }

    public final void setGlCap(int cap, boolean state) {
        Integer n = cap;
        glCapMap.put(n, GL11.glGetBoolean(cap));
        this.setGlState(cap, state);
    }

    public final void setGlState(int cap, boolean state) {
        if (state) {
            GL11.glEnable(cap);
        } else {
            GL11.glDisable(cap);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void drawScaledCustomSizeModalRect(int x, int y, float u, float v, int uWidth, int vHeight, int width, int height, float tileWidth, float tileHeight) {
        boolean $i$f$drawWithTessellatorWorldRenderer = false;
        Tessellator instance$iv = Tessellator.getInstance();
        try {
            WorldRenderer worldRenderer = instance$iv.getWorldRenderer();
            Intrinsics.checkNotNullExpressionValue(worldRenderer, "getWorldRenderer(...)");
            WorldRenderer $this$drawScaledCustomSizeModalRect_u24lambda_u2424 = worldRenderer;
            boolean bl = false;
            float f = 1.0f / tileWidth;
            float f1 = 1.0f / tileHeight;
            $this$drawScaledCustomSizeModalRect_u24lambda_u2424.begin(7, DefaultVertexFormats.POSITION_TEX);
            $this$drawScaledCustomSizeModalRect_u24lambda_u2424.pos(x, y + height, 0.0).tex(u * f, (v + (float)vHeight) * f1).endVertex();
            $this$drawScaledCustomSizeModalRect_u24lambda_u2424.pos(x + width, y + height, 0.0).tex((u + (float)uWidth) * f, (v + (float)vHeight) * f1).endVertex();
            $this$drawScaledCustomSizeModalRect_u24lambda_u2424.pos(x + width, y, 0.0).tex((u + (float)uWidth) * f, v * f1).endVertex();
            $this$drawScaledCustomSizeModalRect_u24lambda_u2424.pos(x, y, 0.0).tex(u * f, v * f1).endVertex();
        }
        finally {
            instance$iv.draw();
            GlStateManager.resetColor();
        }
    }

    public final void updateTextureCache(@NotNull ColorValue $this$updateTextureCache, int id, float hue, int width, int height, @NotNull Function2<? super BufferedImage, ? super Graphics2D, Unit> generateImage, @NotNull Function1<? super Integer, Unit> drawAt) {
        block3: {
            Object object;
            Float lastHue;
            ColorValueCache cached;
            Intrinsics.checkNotNullParameter($this$updateTextureCache, "<this>");
            Intrinsics.checkNotNullParameter(generateImage, "generateImage");
            Intrinsics.checkNotNullParameter(drawAt, "drawAt");
            Map<Integer, ColorValueCache> map2 = colorValueCache.get($this$updateTextureCache);
            ColorValueCache colorValueCache = cached = map2 != null ? map2.get(id) : null;
            Float f = lastHue = colorValueCache != null ? Float.valueOf(colorValueCache.getLastHue()) : null;
            if (lastHue == null || !Intrinsics.areEqual(lastHue, hue)) {
                Map map3;
                BufferedImage image = this.createRGBImageDrawing(width, height, (arg_0, arg_1) -> RenderUtils.updateTextureCache$lambda$25(generateImage, arg_0, arg_1));
                int texture = this.convertImageToTexture(image);
                Map<ColorValue, Map<Integer, ColorValueCache>> $this$getOrPut$iv = RenderUtils.colorValueCache;
                boolean $i$f$getOrPut = false;
                Map value$iv = $this$getOrPut$iv.get($this$updateTextureCache);
                if (value$iv == null) {
                    boolean $i$f$updateTextureCache$stub_for_inlining = false;
                    boolean bl = false;
                    Map answer$iv = new LinkedHashMap();
                    $this$getOrPut$iv.put($this$updateTextureCache, answer$iv);
                    map3 = answer$iv;
                } else {
                    map3 = value$iv;
                }
                Map map4 = map3;
                Integer n = id;
                ColorValueCache colorValueCache2 = new ColorValueCache(hue, texture);
                map4.put(n, colorValueCache2);
            }
            if ((object = RenderUtils.colorValueCache.get($this$updateTextureCache)) == null || (object = object.get(id)) == null) break block3;
            drawAt.invoke((Integer)((ColorValueCache)object).getCachedTextureID());
        }
    }

    private final BufferedImage createRGBImageDrawing(int width, int height, Function2<? super BufferedImage, ? super Graphics2D, Unit> f) {
        BufferedImage image = new BufferedImage(width, height, 2);
        Graphics2D g = image.createGraphics();
        Intrinsics.checkNotNull(g);
        f.invoke(image, g);
        g.dispose();
        return image;
    }

    private final int convertImageToTexture(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        int[] pixels = new int[width * height];
        image.getRGB(0, 0, width, height, pixels, 0, width);
        ByteBuffer buffer = ByteBuffer.allocateDirect(width * height * 4);
        for (int pixel : pixels) {
            buffer.put((byte)(pixel >> 16 & 0xFF));
            buffer.put((byte)(pixel >> 8 & 0xFF));
            buffer.put((byte)(pixel >> 0 & 0xFF));
            buffer.put((byte)(pixel >> 24 & 0xFF));
        }
        Intrinsics.checkNotNull(buffer);
        BufferExtensionsKt.flipSafely(buffer);
        int textureID = GL11.glGenTextures();
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glBindTexture(3553, textureID);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GL11.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, buffer);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
        return textureID;
    }

    public final void drawTexture(int textureID, int x, int y, int width, int height) {
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        GL11.glEnable(3553);
        GL11.glEnable(3042);
        GL11.glDisable(2884);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3008);
        GL11.glAlphaFunc(516, 0.0f);
        GL11.glBindTexture(3553, textureID);
        GL11.glTranslatef(x, y, 0.0f);
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex2f(0.0f, 0.0f);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex2f(width, 0.0f);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex2f(width, height);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex2f(0.0f, height);
        GL11.glEnd();
        GL11.glDisable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(3008);
        GL11.glEnable(2884);
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final Unit updateTextureCache$lambda$25(Function2 $generateImage, BufferedImage img, Graphics2D graphics) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(graphics, "graphics");
        $generateImage.invoke(img, graphics);
        return Unit.INSTANCE;
    }

    static {
        int n;
        INSTANCE = new RenderUtils();
        glCapMap = new LinkedHashMap();
        int n2 = 0;
        Object[] objectArray = new int[4];
        while (n2 < 4) {
            n = n2++;
            objectArray[n] = GL11.glGenLists(1);
        }
        DISPLAY_LISTS_2D = objectArray;
        n2 = 0;
        objectArray = new Point3d[41];
        while (n2 < 41) {
            n = n2++;
            double theta = Math.PI * 2 * (double)n / (double)40;
            objectArray[n] = (int)new Point3d(-Math.sin(theta), 0.0, Math.cos(theta));
        }
        circlePoints = (Point3d[])objectArray;
        GL11.glNewList(DISPLAY_LISTS_2D[0], 4864);
        INSTANCE.quickDrawRect(-7.0f, 2.0f, -4.0f, 3.0f);
        INSTANCE.quickDrawRect(4.0f, 2.0f, 7.0f, 3.0f);
        INSTANCE.quickDrawRect(-7.0f, 0.5f, -6.0f, 3.0f);
        INSTANCE.quickDrawRect(6.0f, 0.5f, 7.0f, 3.0f);
        GL11.glEndList();
        GL11.glNewList(DISPLAY_LISTS_2D[1], 4864);
        INSTANCE.quickDrawRect(-7.0f, 3.0f, -4.0f, 3.3f);
        INSTANCE.quickDrawRect(4.0f, 3.0f, 7.0f, 3.3f);
        INSTANCE.quickDrawRect(-7.3f, 0.5f, -7.0f, 3.3f);
        INSTANCE.quickDrawRect(7.0f, 0.5f, 7.3f, 3.3f);
        GL11.glEndList();
        GL11.glNewList(DISPLAY_LISTS_2D[2], 4864);
        INSTANCE.quickDrawRect(4.0f, -20.0f, 7.0f, -19.0f);
        INSTANCE.quickDrawRect(-7.0f, -20.0f, -4.0f, -19.0f);
        INSTANCE.quickDrawRect(6.0f, -20.0f, 7.0f, -17.5f);
        INSTANCE.quickDrawRect(-7.0f, -20.0f, -6.0f, -17.5f);
        GL11.glEndList();
        GL11.glNewList(DISPLAY_LISTS_2D[3], 4864);
        INSTANCE.quickDrawRect(7.0f, -20.0f, 7.3f, -17.5f);
        INSTANCE.quickDrawRect(-7.3f, -20.0f, -7.0f, -17.5f);
        INSTANCE.quickDrawRect(4.0f, -20.3f, 7.3f, -20.0f);
        INSTANCE.quickDrawRect(-7.3f, -20.3f, -4.0f, -20.0f);
        GL11.glEndList();
        colorValueCache = new LinkedHashMap();
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/utils/render/RenderUtils$ColorValueCache;", "", "lastHue", "", "cachedTextureID", "", "<init>", "(FI)V", "getLastHue", "()F", "getCachedTextureID", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Avocado"})
    public static final class ColorValueCache {
        private final float lastHue;
        private final int cachedTextureID;

        public ColorValueCache(float lastHue, int cachedTextureID) {
            this.lastHue = lastHue;
            this.cachedTextureID = cachedTextureID;
        }

        public final float getLastHue() {
            return this.lastHue;
        }

        public final int getCachedTextureID() {
            return this.cachedTextureID;
        }

        public final float component1() {
            return this.lastHue;
        }

        public final int component2() {
            return this.cachedTextureID;
        }

        @NotNull
        public final ColorValueCache copy(float lastHue, int cachedTextureID) {
            return new ColorValueCache(lastHue, cachedTextureID);
        }

        public static /* synthetic */ ColorValueCache copy$default(ColorValueCache colorValueCache, float f, int n, int n2, Object object) {
            if ((n2 & 1) != 0) {
                f = colorValueCache.lastHue;
            }
            if ((n2 & 2) != 0) {
                n = colorValueCache.cachedTextureID;
            }
            return colorValueCache.copy(f, n);
        }

        @NotNull
        public String toString() {
            return "ColorValueCache(lastHue=" + this.lastHue + ", cachedTextureID=" + this.cachedTextureID + ")";
        }

        public int hashCode() {
            int result2 = Float.hashCode(this.lastHue);
            result2 = result2 * 31 + Integer.hashCode(this.cachedTextureID);
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ColorValueCache)) {
                return false;
            }
            ColorValueCache colorValueCache = (ColorValueCache)other;
            if (Float.compare(this.lastHue, colorValueCache.lastHue) != 0) {
                return false;
            }
            return this.cachedTextureID == colorValueCache.cachedTextureID;
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/utils/render/RenderUtils$Corner;", "", "<init>", "(Ljava/lang/String;I)V", "TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT", "Avocado"})
    public static final class Corner
    extends Enum<Corner> {
        public static final /* enum */ Corner TOP_LEFT = new Corner();
        public static final /* enum */ Corner TOP_RIGHT = new Corner();
        public static final /* enum */ Corner BOTTOM_LEFT = new Corner();
        public static final /* enum */ Corner BOTTOM_RIGHT = new Corner();
        private static final /* synthetic */ Corner[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static Corner[] values() {
            return (Corner[])$VALUES.clone();
        }

        public static Corner valueOf(String value) {
            return Enum.valueOf(Corner.class, value);
        }

        @NotNull
        public static EnumEntries<Corner> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = cornerArray = new Corner[]{Corner.TOP_LEFT, Corner.TOP_RIGHT, Corner.BOTTOM_LEFT, Corner.BOTTOM_RIGHT};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/utils/render/RenderUtils$RoundedCorners;", "", "corners", "", "Lnet/ccbluex/avocado/utils/render/RenderUtils$Corner;", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/util/Set;Ljava/lang/String;)V", "getCorners", "()Ljava/util/Set;", "getDisplayName", "()Ljava/lang/String;", "NONE", "TOP_LEFT_ONLY", "TOP_RIGHT_ONLY", "BOTTOM_LEFT_ONLY", "BOTTOM_RIGHT_ONLY", "TOP_ONLY", "BOTTOM_ONLY", "LEFT_ONLY", "RIGHT_ONLY", "ALL", "Avocado"})
    public static final class RoundedCorners
    extends Enum<RoundedCorners> {
        @NotNull
        private final Set<Corner> corners;
        @NotNull
        private final String displayName;
        public static final /* enum */ RoundedCorners NONE = new RoundedCorners(SetsKt.emptySet(), "None");
        public static final /* enum */ RoundedCorners TOP_LEFT_ONLY = new RoundedCorners(SetsKt.setOf(Corner.TOP_LEFT), "Top-Left-Only");
        public static final /* enum */ RoundedCorners TOP_RIGHT_ONLY = new RoundedCorners(SetsKt.setOf(Corner.TOP_RIGHT), "Top-Right-Only");
        public static final /* enum */ RoundedCorners BOTTOM_LEFT_ONLY = new RoundedCorners(SetsKt.setOf(Corner.BOTTOM_LEFT), "Bottom-Left-Only");
        public static final /* enum */ RoundedCorners BOTTOM_RIGHT_ONLY = new RoundedCorners(SetsKt.setOf(Corner.BOTTOM_RIGHT), "Bottom-Right-Only");
        public static final /* enum */ RoundedCorners TOP_ONLY;
        public static final /* enum */ RoundedCorners BOTTOM_ONLY;
        public static final /* enum */ RoundedCorners LEFT_ONLY;
        public static final /* enum */ RoundedCorners RIGHT_ONLY;
        public static final /* enum */ RoundedCorners ALL;
        private static final /* synthetic */ RoundedCorners[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        private RoundedCorners(Set<? extends Corner> corners, String displayName) {
            this.corners = corners;
            this.displayName = displayName;
        }

        @NotNull
        public final Set<Corner> getCorners() {
            return this.corners;
        }

        @NotNull
        public final String getDisplayName() {
            return this.displayName;
        }

        public static RoundedCorners[] values() {
            return (RoundedCorners[])$VALUES.clone();
        }

        public static RoundedCorners valueOf(String value) {
            return Enum.valueOf(RoundedCorners.class, value);
        }

        @NotNull
        public static EnumEntries<RoundedCorners> getEntries() {
            return $ENTRIES;
        }

        static {
            Corner[] cornerArray = new Corner[]{Corner.TOP_LEFT, Corner.TOP_RIGHT};
            TOP_ONLY = new RoundedCorners(SetsKt.setOf(cornerArray), "Top-Only");
            cornerArray = new Corner[]{Corner.BOTTOM_LEFT, Corner.BOTTOM_RIGHT};
            BOTTOM_ONLY = new RoundedCorners(SetsKt.setOf(cornerArray), "Bottom-Only");
            cornerArray = new Corner[]{Corner.TOP_LEFT, Corner.BOTTOM_LEFT};
            LEFT_ONLY = new RoundedCorners(SetsKt.setOf(cornerArray), "Left-Only");
            cornerArray = new Corner[]{Corner.TOP_RIGHT, Corner.BOTTOM_RIGHT};
            RIGHT_ONLY = new RoundedCorners(SetsKt.setOf(cornerArray), "Right-Only");
            cornerArray = new Corner[]{Corner.TOP_LEFT, Corner.TOP_RIGHT, Corner.BOTTOM_LEFT, Corner.BOTTOM_RIGHT};
            ALL = new RoundedCorners(SetsKt.setOf(cornerArray), "All");
            $VALUES = roundedCornersArray = new RoundedCorners[]{RoundedCorners.NONE, RoundedCorners.TOP_LEFT_ONLY, RoundedCorners.TOP_RIGHT_ONLY, RoundedCorners.BOTTOM_LEFT_ONLY, RoundedCorners.BOTTOM_RIGHT_ONLY, RoundedCorners.TOP_ONLY, RoundedCorners.BOTTOM_ONLY, RoundedCorners.LEFT_ONLY, RoundedCorners.RIGHT_ONLY, RoundedCorners.ALL};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

