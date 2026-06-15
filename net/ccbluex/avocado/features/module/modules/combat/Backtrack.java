/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatRangeValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.EntityMovementEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.EventState;
import net.ccbluex.avocado.event.GameLoopEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.Render3DEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.BacktrackData;
import net.ccbluex.avocado.features.module.modules.combat.QueueData;
import net.ccbluex.avocado.features.module.modules.combat.TickBase;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.injection.implementations.IMixinEntity;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.client.PacketUtilsKt;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.ccbluex.avocado.utils.render.ColorSettingsInteger;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.timing.MSTimer;
import net.ccbluex.avocado.utils.timing.TimeUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.server.S01PacketPong;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldSettings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u00d0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0091\u0001\u001a\u00030\u0081\u0001H\u0016J\n\u0010\u0092\u0001\u001a\u00030\u0081\u0001H\u0016J\n\u0010\u0093\u0001\u001a\u00030\u0081\u0001H\u0002J\n\u0010\u0094\u0001\u001a\u00030\u0081\u0001H\u0002J\n\u0010\u0095\u0001\u001a\u00030\u0081\u0001H\u0002J\n\u0010\u0096\u0001\u001a\u00030\u0081\u0001H\u0002J\t\u0010\u0097\u0001\u001a\u00020KH\u0002J \u0010\u0098\u0001\u001a\u00030\u0081\u00012\t\b\u0002\u0010\u0095\u0001\u001a\u00020\"2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\"H\u0002J \u0010\u009a\u0001\u001a\u00030\u0081\u00012\t\b\u0002\u0010\u0095\u0001\u001a\u00020\"2\t\b\u0002\u0010\u0099\u0001\u001a\u00020\"H\u0002J\n\u0010\u009b\u0001\u001a\u00030\u0081\u0001H\u0002J7\u0010\u009c\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u009d\u0001\u001a\u00020x2\u0007\u0010\u009e\u0001\u001a\u00020N2\u0007\u0010\u009f\u0001\u001a\u00020N2\u0007\u0010\u00a0\u0001\u001a\u00020N2\u0007\u0010\u00a1\u0001\u001a\u00020KH\u0002J\u001a\u0010\u00a2\u0001\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010A2\u0007\u0010\u009d\u0001\u001a\u00020xH\u0002J\u001a\u0010\u00a3\u0001\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010A2\u0007\u0010\u009d\u0001\u001a\u00020xH\u0002J\u0011\u0010\u00a4\u0001\u001a\u00020N2\b\u0010\u00a5\u0001\u001a\u00030\u00a6\u0001J\"\u0010\u00a7\u0001\u001a\u00030\u0081\u00012\b\u0010\u00a5\u0001\u001a\u00030\u00a6\u00012\u000e\u0010\u00a8\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u00a9\u0001J0\u0010\u00aa\u0001\u001a\u0003H\u00ab\u0001\"\u0005\b\u0000\u0010\u00ab\u00012\b\u0010\u00a5\u0001\u001a\u00030\u00a6\u00012\u000f\u0010\u00ac\u0001\u001a\n\u0012\u0005\u0012\u0003H\u00ab\u00010\u00a9\u0001\u00a2\u0006\u0003\u0010\u00ad\u0001J=\u0010\u00ae\u0001\u001a\u0005\u0018\u0001H\u00ab\u0001\"\u0005\b\u0000\u0010\u00ab\u00012\b\u0010\u00a5\u0001\u001a\u00030\u00a6\u00012\u0007\u0010\u00af\u0001\u001a\u00020_2\u0011\u0010\u00ac\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u0001H\u00ab\u00010\u00a9\u0001\u00a2\u0006\u0003\u0010\u00b0\u0001J^\u0010\u00b1\u0001\u001a\u0005\u0018\u0001H\u00ab\u0001\"\u0005\b\u0000\u0010\u00ab\u00012\b\u0010\u00a5\u0001\u001a\u00030\u00b2\u00012\b\u0010\u00b3\u0001\u001a\u00030\u00b4\u00012\u0017\b\u0002\u0010\u00b5\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010^2\u0018\u0010\u00ac\u0001\u001a\u0013\u0012\u0005\u0012\u00030\u00b4\u0001\u0012\u0007\u0012\u0005\u0018\u0001H\u00ab\u00010\u00b6\u0001\u00a2\u0006\u0003\u0010\u00b7\u0001J\t\u0010\u00bc\u0001\u001a\u00020\"H\u0002J\n\u0010\u00bd\u0001\u001a\u00030\u0081\u0001H\u0002J\n\u0010\u00be\u0001\u001a\u00030\u0081\u0001H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b/\u0010$R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u001b\u00104\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010\u0007R\u001b\u0010:\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b>\u0010+RD\u0010@\u001a6\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 C*\b\u0012\u0002\b\u0003\u0018\u00010B0B C*\u001a\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 C*\b\u0012\u0002\b\u0003\u0018\u00010B0B\u0018\u00010D0AX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010ER\u0018\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030B0AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020KX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020NX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020NX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010R\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u0010\u0012\u001a\u0004\bS\u0010\u0010R\u001b\u0010U\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bW\u0010-\u001a\u0004\bV\u0010+R\u000e\u0010X\u001a\u00020YX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020K0^0[X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010`\u001a\u0004\u0018\u00010HX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u000e\u0010e\u001a\u00020fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010g\u001a\u00020\"X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bh\u0010$\"\u0004\bi\u0010jR\u000e\u0010k\u001a\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020KX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0^X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020\\0[X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020K0^0[X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020KX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010q\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\br\u0010\u0007R\u001b\u0010s\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bu\u0010\t\u001a\u0004\bt\u0010\u0007R \u0010v\u001a\u0014\u0012\u0004\u0012\u00020x\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0A0wX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010z\u001a\b\u0012\u0004\u0012\u00020\u000e0{X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010|R\u0011\u0010}\u001a\u00020\"8F\u00a2\u0006\u0006\u001a\u0004\b}\u0010$R\u0011\u0010~\u001a\u00020\"8F\u00a2\u0006\u0006\u001a\u0004\b\u007f\u0010$R\u0018\u0010\u0080\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0086\u0001\u0010\u0083\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0088\u0001\u0010\u0083\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u0083\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u008c\u0001\u0010\u0083\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u008e\u0001\u0010\u0083\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0090\u0001\u0010\u0083\u0001R\u0015\u0010\u00b8\u0001\u001a\u00030\u00b9\u00018F\u00a2\u0006\b\u001a\u0006\b\u00ba\u0001\u0010\u00bb\u0001R\u0016\u0010\u00bf\u0001\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00c0\u0001\u0010\u0010\u00a8\u0006\u00c1\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/Backtrack;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "nextBacktrackDelay", "", "getNextBacktrackDelay", "()I", "nextBacktrackDelay$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "maxDelay", "Lnet/ccbluex/avocado/config/Value;", "minDelay", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/Value;", "legacyPos", "getLegacyPos", "legacyPos$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "style", "getStyle", "style$delegate", "distance", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "getDistance", "()Lkotlin/ranges/ClosedFloatingPointRange;", "distance$delegate", "Lnet/ccbluex/avocado/config/FloatRangeValue;", "smart", "", "getSmart", "()Z", "smart$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "intaveMaxDelay", "intaveMinDelay", "intaveMaxDist", "getIntaveMaxDist", "()F", "intaveMaxDist$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "intaveSmart", "getIntaveSmart", "intaveSmart$delegate", "intaveMaxPackets", "getIntaveMaxPackets", "intaveMaxPackets$delegate", "intaveDelayJitter", "getIntaveDelayJitter", "intaveDelayJitter$delegate", "zoneMinDelay", "getZoneMinDelay", "zoneMinDelay$delegate", "zoneMaxDelay", "getZoneMaxDelay", "zoneMaxDelay$delegate", "zoneRange", "getZoneRange", "zoneRange$delegate", "zonePackets", "", "Lnet/minecraft/network/Packet;", "kotlin.jvm.PlatformType", "", "Ljava/util/List;", "zoneSkipPackets", "zoneTarget", "Lnet/minecraft/entity/EntityLivingBase;", "zoneCanFlush", "zoneDelay", "", "zoneLastFlush", "zoneRealX", "", "zoneRealY", "zoneRealZ", "zoneHasData", "espMode", "getEspMode", "espMode$delegate", "wireframeWidth", "getWireframeWidth", "wireframeWidth$delegate", "espColor", "Lnet/ccbluex/avocado/utils/render/ColorSettingsInteger;", "packetQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lnet/ccbluex/avocado/features/module/modules/combat/QueueData;", "positions", "Lkotlin/Pair;", "Lnet/minecraft/util/Vec3;", "target", "getTarget", "()Lnet/minecraft/entity/EntityLivingBase;", "setTarget", "(Lnet/minecraft/entity/EntityLivingBase;)V", "globalTimer", "Lnet/ccbluex/avocado/utils/timing/MSTimer;", "shouldRender", "getShouldRender", "setShouldRender", "(Z)V", "ignoreWholeTick", "delayForNextBacktrack", "modernDelay", "intavePacketQueue", "intavePositions", "intaveCurrentDelay", "supposedDelay", "getSupposedDelay", "maximumCachedPositions", "getMaximumCachedPositions", "maximumCachedPositions$delegate", "backtrackedPlayer", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/UUID;", "Lnet/ccbluex/avocado/features/module/modules/combat/BacktrackData;", "nonDelayedSoundSubstrings", "", "[Ljava/lang/String;", "isPacketQueueEmpty", "areQueuedPacketsEmpty", "getAreQueuedPacketsEmpty", "onPacket", "", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onGameLoop", "getOnGameLoop", "onQueuePacketClear", "getOnQueuePacketClear", "onAttack", "getOnAttack", "onRender3D", "getOnRender3D", "onEntityMove", "getOnEntityMove", "onWorld", "getOnWorld", "onEnable", "onDisable", "clearZonePackets", "flushZonePackets", "handlePackets", "handlePacketsRange", "getRangeTime", "clearPackets", "stopRendering", "clearIntavePackets", "drainOneIntavePacket", "addBacktrackData", "id", "x", "y", "z", "time", "getBacktrackData", "removeBacktrackData", "getNearestTrackedDistance", "entity", "Lnet/minecraft/entity/Entity;", "loopThroughBacktrackData", "action", "Lkotlin/Function0;", "runWithNearestTrackedDistance", "T", "f", "(Lnet/minecraft/entity/Entity;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runWithSimulatedPosition", "vec3", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/Vec3;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runWithModifiedRotation", "Lnet/minecraft/entity/player/EntityPlayer;", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "body", "Lkotlin/Function1;", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/ccbluex/avocado/utils/rotation/Rotation;Lkotlin/Pair;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "color", "Ljava/awt/Color;", "getColor", "()Ljava/awt/Color;", "shouldBacktrack", "reset", "clear", "tag", "getTag", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBacktrack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Backtrack.kt\nnet/ccbluex/avocado/features/module/modules/combat/Backtrack\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,1009:1\n1053#2:1010\n1863#2,2:1011\n216#3,2:1013\n1#4:1015\n22#5,7:1016\n22#5,7:1023\n22#5,7:1030\n22#5,7:1037\n22#5,7:1044\n22#5,7:1051\n22#5,7:1058\n*S KotlinDebug\n*F\n+ 1 Backtrack.kt\nnet/ccbluex/avocado/features/module/modules/combat/Backtrack\n*L\n927#1:1010\n282#1:1011,2\n358#1:1013,2\n157#1:1016,7\n356#1:1023,7\n474#1:1030,7\n487#1:1037,7\n519#1:1044,7\n709#1:1051,7\n721#1:1058,7\n*E\n"})
public final class Backtrack
extends Module {
    @NotNull
    public static final Backtrack INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue nextBacktrackDelay$delegate;
    @NotNull
    private static final Value<Integer> maxDelay;
    @NotNull
    private static final Value<Integer> minDelay;
    @NotNull
    private static final Value mode$delegate;
    @NotNull
    private static final ListValue legacyPos$delegate;
    @NotNull
    private static final ListValue style$delegate;
    @NotNull
    private static final FloatRangeValue distance$delegate;
    @NotNull
    private static final BoolValue smart$delegate;
    @NotNull
    private static final Value<Integer> intaveMaxDelay;
    @NotNull
    private static final Value<Integer> intaveMinDelay;
    @NotNull
    private static final FloatValue intaveMaxDist$delegate;
    @NotNull
    private static final BoolValue intaveSmart$delegate;
    @NotNull
    private static final IntValue intaveMaxPackets$delegate;
    @NotNull
    private static final IntValue intaveDelayJitter$delegate;
    @NotNull
    private static final IntValue zoneMinDelay$delegate;
    @NotNull
    private static final IntValue zoneMaxDelay$delegate;
    @NotNull
    private static final FloatValue zoneRange$delegate;
    private static final List<Packet<?>> zonePackets;
    @NotNull
    private static final List<Packet<?>> zoneSkipPackets;
    @Nullable
    private static EntityLivingBase zoneTarget;
    private static boolean zoneCanFlush;
    private static long zoneDelay;
    private static long zoneLastFlush;
    private static double zoneRealX;
    private static double zoneRealY;
    private static double zoneRealZ;
    private static boolean zoneHasData;
    @NotNull
    private static final Value espMode$delegate;
    @NotNull
    private static final FloatValue wireframeWidth$delegate;
    @NotNull
    private static final ColorSettingsInteger espColor;
    @NotNull
    private static final ConcurrentLinkedQueue<QueueData> packetQueue;
    @NotNull
    private static final ConcurrentLinkedQueue<Pair<Vec3, Long>> positions;
    @Nullable
    private static EntityLivingBase target;
    @NotNull
    private static MSTimer globalTimer;
    private static boolean shouldRender;
    private static boolean ignoreWholeTick;
    private static long delayForNextBacktrack;
    @NotNull
    private static Pair<Integer, Boolean> modernDelay;
    @NotNull
    private static final ConcurrentLinkedQueue<QueueData> intavePacketQueue;
    @NotNull
    private static final ConcurrentLinkedQueue<Pair<Vec3, Long>> intavePositions;
    private static long intaveCurrentDelay;
    @NotNull
    private static final IntValue maximumCachedPositions$delegate;
    @NotNull
    private static final ConcurrentHashMap<UUID, List<BacktrackData>> backtrackedPlayer;
    @NotNull
    private static final String[] nonDelayedSoundSubstrings;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onGameLoop;
    @NotNull
    private static final Unit onQueuePacketClear;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onRender3D;
    @NotNull
    private static final Unit onEntityMove;
    @NotNull
    private static final Unit onWorld;

    private Backtrack() {
        super("Backtrack", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final int getNextBacktrackDelay() {
        return ((Number)nextBacktrackDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    @NotNull
    public final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final String getLegacyPos() {
        return (String)legacyPos$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final String getStyle() {
        return (String)style$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3]);
    }

    private final ClosedFloatingPointRange<Float> getDistance() {
        return (ClosedFloatingPointRange)distance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4]);
    }

    private final boolean getSmart() {
        return (Boolean)smart$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final float getIntaveMaxDist() {
        return ((Number)intaveMaxDist$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final boolean getIntaveSmart() {
        return (Boolean)intaveSmart$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final int getIntaveMaxPackets() {
        return ((Number)intaveMaxPackets$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).intValue();
    }

    private final int getIntaveDelayJitter() {
        return ((Number)intaveDelayJitter$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).intValue();
    }

    private final int getZoneMinDelay() {
        return ((Number)zoneMinDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).intValue();
    }

    private final int getZoneMaxDelay() {
        return ((Number)zoneMaxDelay$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).intValue();
    }

    private final float getZoneRange() {
        return ((Number)zoneRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[12])).floatValue();
    }

    private final String getEspMode() {
        return (String)espMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[13]);
    }

    private final float getWireframeWidth() {
        return ((Number)wireframeWidth$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[14])).floatValue();
    }

    @Nullable
    public final EntityLivingBase getTarget() {
        return target;
    }

    public final void setTarget(@Nullable EntityLivingBase entityLivingBase) {
        target = entityLivingBase;
    }

    public final boolean getShouldRender() {
        return shouldRender;
    }

    public final void setShouldRender(boolean bl) {
        shouldRender = bl;
    }

    private final int getSupposedDelay() {
        return switch (this.getMode()) {
            case "Intave" -> (int)intaveCurrentDelay;
            case "Modern" -> ((Number)modernDelay.getFirst()).intValue();
            case "Zone" -> (int)zoneDelay;
            default -> ((Number)maxDelay.get()).intValue();
        };
    }

    private final int getMaximumCachedPositions() {
        return ((Number)maximumCachedPositions$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[15])).intValue();
    }

    public final boolean isPacketQueueEmpty() {
        return packetQueue.isEmpty();
    }

    public final boolean getAreQueuedPacketsEmpty() {
        return PacketUtils.INSTANCE.isQueueEmpty();
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnGameLoop() {
        return onGameLoop;
    }

    @NotNull
    public final Unit getOnQueuePacketClear() {
        return onQueuePacketClear;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnRender3D() {
        return onRender3D;
    }

    @NotNull
    public final Unit getOnEntityMove() {
        return onEntityMove;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    @Override
    public void onEnable() {
        this.reset();
        zoneLastFlush = System.currentTimeMillis();
    }

    @Override
    public void onDisable() {
        this.clearZonePackets();
        Backtrack.clearPackets$default(this, false, false, 3, null);
        Backtrack.clearIntavePackets$default(this, false, false, 3, null);
        backtrackedPlayer.clear();
    }

    private final void clearZonePackets() {
        zonePackets.clear();
        zoneSkipPackets.clear();
        zoneTarget = null;
        zoneHasData = false;
        zoneRealX = 0.0;
        zoneRealY = 0.0;
        zoneRealZ = 0.0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void flushZonePackets() {
        if (zonePackets.isEmpty()) {
            return;
        }
        List<Packet<?>> list = zonePackets;
        Intrinsics.checkNotNullExpressionValue(list, "zonePackets");
        List<Packet<?>> list2 = list;
        synchronized (list2) {
            boolean bl = false;
            while (true) {
                List<Packet<?>> list3 = zonePackets;
                Intrinsics.checkNotNullExpressionValue(list3, "zonePackets");
                if (!(!((Collection)list3).isEmpty())) break;
                Packet<?> packet = zonePackets.remove(0);
                Intrinsics.checkNotNull(packet);
                zoneSkipPackets.add(packet);
                PacketUtils.INSTANCE.schedulePacketProcess(packet);
            }
            Unit unit = Unit.INSTANCE;
        }
        zoneLastFlush = System.currentTimeMillis();
    }

    private final void handlePackets() {
        CollectionsKt.removeAll((Iterable)packetQueue, Backtrack::handlePackets$lambda$45);
        CollectionsKt.removeAll((Iterable)positions, Backtrack::handlePackets$lambda$46);
    }

    private final void handlePacketsRange() {
        long time = this.getRangeTime();
        if (time == -1L) {
            Backtrack.clearPackets$default(this, false, false, 3, null);
            return;
        }
        CollectionsKt.removeAll((Iterable)packetQueue, arg_0 -> Backtrack.handlePacketsRange$lambda$47(time, arg_0));
        CollectionsKt.removeAll((Iterable)positions, arg_0 -> Backtrack.handlePacketsRange$lambda$48(time, arg_0));
    }

    private final long getRangeTime() {
        EntityLivingBase entityLivingBase = target;
        if (entityLivingBase == null) {
            return 0L;
        }
        EntityLivingBase target = entityLivingBase;
        long time = 0L;
        boolean found = false;
        Iterator<Pair<Vec3, Long>> iterator2 = positions.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator<Pair<Vec3, Long>> iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Pair<Vec3, Long> data = iterator3.next();
            time = ((Number)data.getSecond()).longValue();
            Vec3 targetPos = PlayerExtensionKt.getCurrPos(target);
            AxisAlignedBB targetBox = MathExtensionsKt.offset(PlayerExtensionKt.getHitBox(target), MathExtensionsKt.minus(data.getFirst(), targetPos));
            ClosedRange closedRange = this.getDistance();
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
            Entity entity = entityPlayerSP;
            Intrinsics.checkNotNull(targetBox);
            if (!RangesKt.floatRangeContains((ClosedRange<Float>)closedRange, PlayerExtensionKt.getDistanceToBox(entity, targetBox))) continue;
            found = true;
            break;
        }
        return found ? time : -1L;
    }

    private final void clearPackets(boolean handlePackets, boolean stopRendering) {
        CollectionsKt.removeAll((Iterable)packetQueue, arg_0 -> Backtrack.clearPackets$lambda$49(handlePackets, arg_0));
        positions.clear();
        if (stopRendering) {
            shouldRender = false;
            ignoreWholeTick = true;
        }
    }

    static /* synthetic */ void clearPackets$default(Backtrack backtrack, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            bl2 = true;
        }
        backtrack.clearPackets(bl, bl2);
    }

    private final void clearIntavePackets(boolean handlePackets, boolean stopRendering) {
        CollectionsKt.removeAll((Iterable)intavePacketQueue, arg_0 -> Backtrack.clearIntavePackets$lambda$50(handlePackets, arg_0));
        intavePositions.clear();
        if (stopRendering) {
            shouldRender = false;
        }
    }

    static /* synthetic */ void clearIntavePackets$default(Backtrack backtrack, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            bl2 = true;
        }
        backtrack.clearIntavePackets(bl, bl2);
    }

    private final void drainOneIntavePacket() {
        QueueData queueData = intavePacketQueue.poll();
        if (queueData == null) {
            return;
        }
        QueueData oldest = queueData;
        PacketUtils.INSTANCE.schedulePacketProcess(oldest.getPacket());
        intavePositions.poll();
    }

    private final void addBacktrackData(UUID id, double x, double y, double z, long time) {
        List<BacktrackData> backtrackData = this.getBacktrackData(id);
        if (backtrackData != null) {
            if (backtrackData.size() >= this.getMaximumCachedPositions()) {
                CollectionsKt.removeFirst(backtrackData);
            }
            ((Collection)backtrackData).add(new BacktrackData(x, y, z, time));
        } else {
            Map map2 = backtrackedPlayer;
            Object object = new BacktrackData[]{new BacktrackData(x, y, z, time)};
            object = CollectionsKt.mutableListOf(object);
            map2.put(id, object);
        }
    }

    private final List<BacktrackData> getBacktrackData(UUID id) {
        return backtrackedPlayer.get(id);
    }

    private final List<BacktrackData> removeBacktrackData(UUID id) {
        return backtrackedPlayer.remove(id);
    }

    public final double getNearestTrackedDistance(@NotNull Entity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Ref.DoubleRef nearestRange = new Ref.DoubleRef();
        this.loopThroughBacktrackData(entity, () -> Backtrack.getNearestTrackedDistance$lambda$51(entity, nearestRange));
        return nearestRange.element;
    }

    public final void loopThroughBacktrackData(@NotNull Entity entity, @NotNull Function0<Boolean> action) {
        String[] stringArray;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!this.getState() || !(entity instanceof EntityPlayer) || ArraysKt.contains(stringArray = new String[]{"Modern", "Intave"}, this.getMode())) {
            return;
        }
        UUID uUID = ((EntityPlayer)entity).getUniqueID();
        Intrinsics.checkNotNullExpressionValue(uUID, "getUniqueID(...)");
        List<BacktrackData> list = this.getBacktrackData(uUID);
        if (list == null) {
            return;
        }
        List<BacktrackData> backtrackDataArray = list;
        Vec3 currPos = PlayerExtensionKt.getCurrPos(entity);
        Vec3 prevPos = PlayerExtensionKt.getPrevPos(entity);
        for (BacktrackData backtrackData : CollectionsKt.reversed((Iterable)backtrackDataArray)) {
            double x = backtrackData.component1();
            double y = backtrackData.component2();
            double z = backtrackData.component3();
            PlayerExtensionKt.setPosAndPrevPos$default(entity, new Vec3(x, y, z), null, null, 6, null);
            if (!action.invoke().booleanValue()) continue;
        }
        PlayerExtensionKt.setPosAndPrevPos$default(entity, currPos, prevPos, null, 4, null);
    }

    public final <T> T runWithNearestTrackedDistance(@NotNull Entity entity, @NotNull Function0<? extends T> f) {
        double z;
        double y;
        String[] stringArray;
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(f, "f");
        if (!(entity instanceof EntityPlayer) || !this.handleEvents() || ArraysKt.contains(stringArray = new String[]{"Modern", "Intave"}, this.getMode())) {
            return f.invoke();
        }
        UUID uUID = ((EntityPlayer)entity).getUniqueID();
        Intrinsics.checkNotNullExpressionValue(uUID, "getUniqueID(...)");
        List<BacktrackData> list = this.getBacktrackData(uUID);
        if (list == null || (list = CollectionsKt.toMutableList((Collection)list)) == null) {
            return f.invoke();
        }
        List<BacktrackData> backtrackDataArray = list;
        Iterable $this$sortedBy$iv = backtrackDataArray;
        boolean $i$f$sortedBy = false;
        backtrackDataArray = CollectionsKt.toMutableList(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(entity){
            final /* synthetic */ Entity $entity$inlined;
            {
                this.$entity$inlined = entity;
            }

            public final int compare(T a2, T b2) {
                BacktrackData backtrackData = (BacktrackData)a2;
                boolean bl = false;
                double x = backtrackData.component1();
                double y = backtrackData.component2();
                double z = backtrackData.component3();
                backtrackData = (BacktrackData)b2;
                Comparable comparable = (Double)Backtrack.INSTANCE.runWithSimulatedPosition(this.$entity$inlined, new Vec3(x, y, z), (Function0)new Function0<Double>(this.$entity$inlined){
                    final /* synthetic */ Entity $entity;
                    {
                        this.$entity = $entity;
                    }

                    public final Double invoke() {
                        EntityPlayerSP entityPlayerSP = Backtrack.INSTANCE.getMc().thePlayer;
                        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                        return PlayerExtensionKt.getDistanceToBox(entityPlayerSP, PlayerExtensionKt.getHitBox(this.$entity));
                    }
                });
                bl = false;
                x = backtrackData.component1();
                y = backtrackData.component2();
                z = backtrackData.component3();
                return ComparisonsKt.compareValues(comparable, (Comparable)((Double)Backtrack.INSTANCE.runWithSimulatedPosition(this.$entity$inlined, new Vec3(x, y, z), (Function0)new /* invalid duplicate definition of identical inner class */)));
            }
        }));
        BacktrackData backtrackData = CollectionsKt.first(backtrackDataArray);
        double x = backtrackData.component1();
        Object object = this.runWithSimulatedPosition(entity, new Vec3(x, y = backtrackData.component2(), z = backtrackData.component3()), () -> Backtrack.runWithNearestTrackedDistance$lambda$53(f));
        if (object == null) {
            object = f.invoke();
        }
        return (T)object;
    }

    @Nullable
    public final <T> T runWithSimulatedPosition(@NotNull Entity entity, @NotNull Vec3 vec3, @NotNull Function0<? extends T> f) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(vec3, "vec3");
        Intrinsics.checkNotNullParameter(f, "f");
        Vec3 currPos = PlayerExtensionKt.getCurrPos(entity);
        Vec3 prevPos = PlayerExtensionKt.getPrevPos(entity);
        PlayerExtensionKt.setPosAndPrevPos$default(entity, vec3, null, null, 6, null);
        T result2 = f.invoke();
        PlayerExtensionKt.setPosAndPrevPos$default(entity, currPos, prevPos, null, 4, null);
        return result2;
    }

    @Nullable
    public final <T> T runWithModifiedRotation(@NotNull EntityPlayer entity, @NotNull Rotation rotation, @Nullable Pair<Float, Float> body, @NotNull Function1<? super Rotation, ? extends T> f) {
        T result2;
        block1: {
            Intrinsics.checkNotNullParameter(entity, "entity");
            Intrinsics.checkNotNullParameter(rotation, "rotation");
            Intrinsics.checkNotNullParameter(f, "f");
            Rotation currRotation = PlayerExtensionKt.getRotation(entity);
            Rotation prevRotation = PlayerExtensionKt.getPrevRotation(entity);
            Pair<Float, Float> bodyYaw = TuplesKt.to(Float.valueOf(entity.prevRenderYawOffset), Float.valueOf(entity.renderYawOffset));
            Pair<Float, Float> headRotation = TuplesKt.to(Float.valueOf(entity.prevRotationYawHead), Float.valueOf(entity.rotationYawHead));
            PlayerExtensionKt.setPrevRotation(entity, rotation);
            PlayerExtensionKt.setRotation(entity, rotation);
            entity.prevRotationYawHead = rotation.getYaw();
            entity.rotationYawHead = rotation.getYaw();
            Pair<Float, Float> pair = body;
            if (pair != null) {
                Pair<Float, Float> it = pair;
                boolean bl = false;
                entity.prevRenderYawOffset = ((Number)it.getFirst()).floatValue();
                entity.renderYawOffset = ((Number)it.getSecond()).floatValue();
            }
            result2 = f.invoke(rotation);
            PlayerExtensionKt.setRotation(entity, currRotation);
            PlayerExtensionKt.setPrevRotation(entity, prevRotation);
            entity.rotationYawHead = ((Number)headRotation.getSecond()).floatValue();
            entity.prevRotationYawHead = ((Number)headRotation.getFirst()).floatValue();
            Pair<Float, Float> pair2 = body;
            if (pair2 == null) break block1;
            Pair<Float, Float> it = pair2;
            boolean bl = false;
            entity.prevRenderYawOffset = ((Number)bodyYaw.getFirst()).floatValue();
            entity.renderYawOffset = ((Number)bodyYaw.getSecond()).floatValue();
        }
        return result2;
    }

    public static /* synthetic */ Object runWithModifiedRotation$default(Backtrack backtrack, EntityPlayer entityPlayer, Rotation rotation, Pair pair, Function1 function1, int n, Object object) {
        if ((n & 4) != 0) {
            pair = null;
        }
        return backtrack.runWithModifiedRotation(entityPlayer, rotation, pair, function1);
    }

    @NotNull
    public final Color getColor() {
        return espColor.color();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean shouldBacktrack() {
        if (this.getMc().thePlayer == null) return false;
        if (this.getMc().theWorld == null) return false;
        if (target == null) return false;
        if (!(this.getMc().thePlayer.getHealth() > 0.0f)) return false;
        EntityLivingBase entityLivingBase = target;
        Intrinsics.checkNotNull(entityLivingBase);
        if (!(entityLivingBase.getHealth() > 0.0f)) {
            EntityLivingBase entityLivingBase2 = target;
            Intrinsics.checkNotNull(entityLivingBase2);
            if (!Float.isNaN(entityLivingBase2.getHealth())) return false;
        }
        if (this.getMc().playerController.getCurrentGameType() == WorldSettings.GameType.SPECTATOR) return false;
        if (!Intrinsics.areEqual(this.getMode(), "Intave")) {
            if (System.currentTimeMillis() < delayForNextBacktrack) return false;
        }
        EntityLivingBase entityLivingBase3 = target;
        if (entityLivingBase3 == null) return false;
        EntityLivingBase it = entityLivingBase3;
        boolean bl = false;
        if (!EntityUtils.INSTANCE.isSelected(it, true)) return false;
        EntityPlayerSP entityPlayerSP = Backtrack.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) return false;
        int n = entityPlayerSP.ticksExisted;
        if (n <= 20) return false;
        if (ignoreWholeTick) return false;
        return true;
    }

    private final void reset() {
        target = null;
        globalTimer.reset();
    }

    private final void clear() {
        Backtrack.clearPackets$default(this, false, false, 3, null);
        globalTimer.reset();
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(this.getSupposedDelay());
    }

    private static final boolean nextBacktrackDelay_delegate$lambda$0() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Modern");
    }

    private static final boolean maxDelay$lambda$1() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Legacy") || Intrinsics.areEqual(INSTANCE.getMode(), "Modern");
    }

    private static final int maxDelay$lambda$2(int n, int n2) {
        return RangesKt.coerceAtLeast(n2, ((Number)minDelay.get()).intValue());
    }

    private static final boolean minDelay$lambda$3() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Modern");
    }

    private static final int minDelay$lambda$4(int n, int n2) {
        return RangesKt.coerceAtMost(n2, ((Number)maxDelay.get()).intValue());
    }

    private static final Unit mode_delegate$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Backtrack.clearPackets$default(INSTANCE, false, false, 3, null);
        Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
        INSTANCE.clearZonePackets();
        backtrackedPlayer.clear();
        return Unit.INSTANCE;
    }

    private static final boolean legacyPos_delegate$lambda$6() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Legacy");
    }

    private static final boolean style_delegate$lambda$7() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Modern");
    }

    private static final boolean distance_delegate$lambda$8() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Modern") || Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean smart_delegate$lambda$9() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Modern");
    }

    private static final boolean intaveMaxDelay$lambda$10() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final int intaveMaxDelay$lambda$11(int n, int n2) {
        return RangesKt.coerceAtLeast(n2, ((Number)intaveMinDelay.get()).intValue());
    }

    private static final boolean intaveMinDelay$lambda$12() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final int intaveMinDelay$lambda$13(int n, int n2) {
        return RangesKt.coerceAtMost(n2, ((Number)intaveMaxDelay.get()).intValue());
    }

    private static final boolean intaveMaxDist_delegate$lambda$14() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean intaveSmart_delegate$lambda$15() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean intaveMaxPackets_delegate$lambda$16() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean intaveDelayJitter_delegate$lambda$17() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Intave");
    }

    private static final boolean zoneMinDelay_delegate$lambda$18() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Zone");
    }

    private static final boolean zoneMaxDelay_delegate$lambda$19() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Zone");
    }

    private static final boolean zoneRange_delegate$lambda$20() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Zone");
    }

    private static final boolean espMode_delegate$lambda$21() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Modern") || Intrinsics.areEqual(INSTANCE.getMode(), "Intave") || Intrinsics.areEqual(INSTANCE.getMode(), "Zone");
    }

    private static final boolean wireframeWidth_delegate$lambda$22() {
        return Intrinsics.areEqual(INSTANCE.getEspMode(), "WireFrame");
    }

    private static final boolean espColor$lambda$23() {
        return !Intrinsics.areEqual(INSTANCE.getEspMode(), "Model") && (Intrinsics.areEqual(INSTANCE.getMode(), "Modern") || Intrinsics.areEqual(INSTANCE.getMode(), "Intave") || Intrinsics.areEqual(INSTANCE.getMode(), "Zone"));
    }

    private static final boolean maximumCachedPositions_delegate$lambda$24() {
        return Intrinsics.areEqual(INSTANCE.getMode(), "Legacy");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final Unit onPacket$lambda$30(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (TickBase.INSTANCE.getDuringTickModification() && Intrinsics.areEqual(INSTANCE.getMode(), "Modern")) {
            Backtrack.clearPackets$default(INSTANCE, false, false, 1, null);
            return Unit.INSTANCE;
        }
        if (TickBase.INSTANCE.getDuringTickModification() && Intrinsics.areEqual(INSTANCE.getMode(), "Intave")) {
            Backtrack.clearIntavePackets$default(INSTANCE, false, false, 1, null);
            return Unit.INSTANCE;
        }
        if (Blink.INSTANCE.blinkingReceive() || event2.isCancelled()) {
            return Unit.INSTANCE;
        }
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "legacy": {
                IMixinEntity entityMixin;
                int n;
                Packet<?> packet2 = packet;
                if (packet2 instanceof S0CPacketSpawnPlayer) {
                    UUID uUID = ((S0CPacketSpawnPlayer)packet).getPlayer();
                    Intrinsics.checkNotNullExpressionValue(uUID, "getPlayer(...)");
                    INSTANCE.addBacktrackData(uUID, PacketUtilsKt.getRealX((S0CPacketSpawnPlayer)packet), PacketUtilsKt.getRealY((S0CPacketSpawnPlayer)packet), PacketUtilsKt.getRealZ((S0CPacketSpawnPlayer)packet), System.currentTimeMillis());
                    break;
                }
                if (!(packet2 instanceof S14PacketEntity) && !(packet2 instanceof S18PacketEntityTeleport) || !Intrinsics.areEqual(INSTANCE.getLegacyPos(), "ServerPos")) break;
                if (packet instanceof S14PacketEntity) {
                    n = ((S14PacketEntity)packet).entityId;
                } else {
                    Packet<?> packet3 = packet;
                    Intrinsics.checkNotNull(packet3, "null cannot be cast to non-null type net.minecraft.network.play.server.S18PacketEntityTeleport");
                    n = ((S18PacketEntityTeleport)packet3).getEntityId();
                }
                int id = n;
                WorldClient worldClient = Backtrack.INSTANCE.getMc().theWorld;
                Entity entity = worldClient != null ? worldClient.getEntityByID(id) : null;
                IMixinEntity iMixinEntity = entityMixin = entity instanceof IMixinEntity ? (IMixinEntity)entity : null;
                if (entityMixin == null) break;
                UUID uUID = entity.getUniqueID();
                Intrinsics.checkNotNullExpressionValue(uUID, "getUniqueID(...)");
                INSTANCE.addBacktrackData(uUID, entityMixin.getTrueX(), entityMixin.getTrueY(), entityMixin.getTrueZ(), System.currentTimeMillis());
                break;
            }
            case "zone": {
                if (event2.getEventType() != EventState.RECEIVE) {
                    return Unit.INSTANCE;
                }
                EntityLivingBase entityLivingBase = zoneTarget;
                if (entityLivingBase == null) {
                    return Unit.INSTANCE;
                }
                EntityLivingBase t = entityLivingBase;
                if (Backtrack.INSTANCE.getMc().theWorld == null) {
                    return Unit.INSTANCE;
                }
                if (zoneSkipPackets.remove(packet)) {
                    return Unit.INSTANCE;
                }
                Packet<?> id = packet;
                if (id instanceof S06PacketUpdateHealth) {
                    if (((S06PacketUpdateHealth)packet).getHealth() <= 0.0f) {
                        zoneCanFlush = true;
                    }
                } else if (id instanceof S08PacketPlayerPosLook || id instanceof S40PacketDisconnect || id instanceof S02PacketChat) {
                    zoneCanFlush = true;
                } else if (id instanceof S13PacketDestroyEntities) {
                    int[] nArray = ((S13PacketDestroyEntities)packet).getEntityIDs();
                    Intrinsics.checkNotNullExpressionValue(nArray, "getEntityIDs(...)");
                    if (ArraysKt.contains(nArray, t.getEntityId())) {
                        zoneCanFlush = true;
                    }
                }
                if (packet instanceof S14PacketEntity && ((S14PacketEntity)packet).entityId == t.getEntityId()) {
                    zoneRealX += (double)((S14PacketEntity)packet).func_149062_c();
                    zoneRealY += (double)((S14PacketEntity)packet).func_149061_d();
                    zoneRealZ += (double)((S14PacketEntity)packet).func_149064_e();
                }
                if (packet instanceof S18PacketEntityTeleport && ((S18PacketEntityTeleport)packet).getEntityId() == t.getEntityId()) {
                    zoneRealX = ((S18PacketEntityTeleport)packet).getX();
                    zoneRealY = ((S18PacketEntityTeleport)packet).getY();
                    zoneRealZ = ((S18PacketEntityTeleport)packet).getZ();
                    zoneHasData = true;
                }
                if (zoneTarget == null || zoneCanFlush) {
                    INSTANCE.flushZonePackets();
                    return Unit.INSTANCE;
                }
                String name = packet.getClass().getSimpleName();
                Intrinsics.checkNotNull(name);
                if (!StringsKt.startsWith$default(name, "S", false, 2, null)) {
                    return Unit.INSTANCE;
                }
                List<Packet<?>> list = zonePackets;
                Intrinsics.checkNotNullExpressionValue(list, "zonePackets");
                List<Packet<?>> entityMixin = list;
                synchronized (entityMixin) {
                    boolean $i$a$-synchronized-Backtrack$onPacket$1$22 = false;
                    zonePackets.add(packet);
                    event2.cancelEvent();
                    Unit $i$a$-synchronized-Backtrack$onPacket$1$22 = Unit.INSTANCE;
                    break;
                }
            }
            case "modern": {
                EntityLivingBase metadata2;
                if (INSTANCE.getMc().isSingleplayer() || INSTANCE.getMc().getCurrentServerData() == null) {
                    Backtrack.clearPackets$default(INSTANCE, false, false, 3, null);
                    return Unit.INSTANCE;
                }
                if (INSTANCE.isPacketQueueEmpty() && INSTANCE.getAreQueuedPacketsEmpty() && !INSTANCE.shouldBacktrack()) {
                    return Unit.INSTANCE;
                }
                Packet<?> t = packet;
                if (t instanceof C00Handshake || t instanceof C00PacketServerQuery || t instanceof S02PacketChat || t instanceof S01PacketPong) {
                    return Unit.INSTANCE;
                }
                if (t instanceof S29PacketSoundEffect) {
                    if (StringUtils.INSTANCE.contains(((S29PacketSoundEffect)packet).getSoundName(), nonDelayedSoundSubstrings)) {
                        return Unit.INSTANCE;
                    }
                } else if (t instanceof S06PacketUpdateHealth) {
                    if (((S06PacketUpdateHealth)packet).getHealth() <= 0.0f) {
                        Backtrack.clearPackets$default(INSTANCE, false, false, 3, null);
                        return Unit.INSTANCE;
                    }
                } else if (t instanceof S13PacketDestroyEntities) {
                    if (target != null) {
                        int[] nArray = ((S13PacketDestroyEntities)packet).getEntityIDs();
                        Intrinsics.checkNotNullExpressionValue(nArray, "getEntityIDs(...)");
                        EntityLivingBase entityLivingBase = target;
                        Intrinsics.checkNotNull(entityLivingBase);
                        if (ArraysKt.contains(nArray, entityLivingBase.getEntityId())) {
                            Backtrack.clearPackets$default(INSTANCE, false, false, 3, null);
                            INSTANCE.reset();
                            return Unit.INSTANCE;
                        }
                    }
                } else if (t instanceof S1CPacketEntityMetadata) {
                    EntityLivingBase entityLivingBase = target;
                    boolean bl = entityLivingBase != null ? entityLivingBase.getEntityId() == ((S1CPacketEntityMetadata)packet).getEntityId() : false;
                    if (bl) {
                        List<DataWatcher.WatchableObject> list = ((S1CPacketEntityMetadata)packet).func_149376_c();
                        if (list == null) {
                            return Unit.INSTANCE;
                        }
                        List<DataWatcher.WatchableObject> metadata2 = list;
                        Iterable $this$forEach$iv = metadata2;
                        boolean $i$f$forEach = false;
                        for (Object element$iv : $this$forEach$iv) {
                            Double objectValue;
                            DataWatcher.WatchableObject it = (DataWatcher.WatchableObject)element$iv;
                            boolean bl2 = false;
                            if (it.getDataValueId() != 6 || (objectValue = StringsKt.toDoubleOrNull(it.getObject().toString())) == null || Double.isNaN(objectValue) || !(objectValue <= 0.0)) continue;
                            Backtrack.clearPackets$default(INSTANCE, false, false, 3, null);
                            INSTANCE.reset();
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                } else if (t instanceof S19PacketEntityStatus) {
                    metadata2 = target;
                    boolean bl = metadata2 != null ? ((S19PacketEntityStatus)packet).entityId == metadata2.getEntityId() : false;
                    if (bl) {
                        return Unit.INSTANCE;
                    }
                }
                if (event2.getEventType() != EventState.RECEIVE) break;
                t = packet;
                if (t instanceof S14PacketEntity) {
                    metadata2 = target;
                    boolean bl = metadata2 != null ? ((S14PacketEntity)packet).entityId == metadata2.getEntityId() : false;
                    if (bl) {
                        EntityLivingBase entityLivingBase = target;
                        IMixinEntity iMixinEntity = entityLivingBase instanceof IMixinEntity ? (IMixinEntity)entityLivingBase : null;
                        if (iMixinEntity != null) {
                            IMixinEntity $this$onPacket_u24lambda_u2430_u24lambda_u2427 = iMixinEntity;
                            boolean bl3 = false;
                            ((Collection)positions).add(new Pair<Vec3, Long>(new Vec3($this$onPacket_u24lambda_u2430_u24lambda_u2427.getTrueX(), $this$onPacket_u24lambda_u2430_u24lambda_u2427.getTrueY(), $this$onPacket_u24lambda_u2430_u24lambda_u2427.getTrueZ()), System.currentTimeMillis()));
                        }
                    }
                } else if (t instanceof S18PacketEntityTeleport) {
                    metadata2 = target;
                    boolean bl = metadata2 != null ? ((S18PacketEntityTeleport)packet).getEntityId() == metadata2.getEntityId() : false;
                    if (bl) {
                        EntityLivingBase entityLivingBase = target;
                        IMixinEntity iMixinEntity = entityLivingBase instanceof IMixinEntity ? (IMixinEntity)entityLivingBase : null;
                        if (iMixinEntity != null) {
                            IMixinEntity $this$onPacket_u24lambda_u2430_u24lambda_u2428 = iMixinEntity;
                            boolean bl4 = false;
                            ((Collection)positions).add(new Pair<Vec3, Long>(new Vec3($this$onPacket_u24lambda_u2430_u24lambda_u2428.getTrueX(), $this$onPacket_u24lambda_u2430_u24lambda_u2428.getTrueY(), $this$onPacket_u24lambda_u2430_u24lambda_u2428.getTrueZ()), System.currentTimeMillis()));
                        }
                    }
                }
                event2.cancelEvent();
                ((Collection)packetQueue).add(new QueueData(packet, System.currentTimeMillis()));
                break;
            }
            case "intave": {
                boolean isTargetMovementPacket;
                EntityLivingBase entityLivingBase;
                if (INSTANCE.getMc().isSingleplayer() || INSTANCE.getMc().getCurrentServerData() == null) {
                    Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
                    return Unit.INSTANCE;
                }
                if (event2.getEventType() != EventState.RECEIVE) {
                    return Unit.INSTANCE;
                }
                if (!INSTANCE.shouldBacktrack()) {
                    if (!((Collection)intavePacketQueue).isEmpty()) {
                        Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
                    }
                    return Unit.INSTANCE;
                }
                Packet<?> metadata2 = packet;
                boolean bl = metadata2 instanceof S14PacketEntity ? ((entityLivingBase = target) != null ? ((S14PacketEntity)packet).entityId == entityLivingBase.getEntityId() : false) : (metadata2 instanceof S18PacketEntityTeleport ? ((entityLivingBase = target) != null ? ((S18PacketEntityTeleport)packet).getEntityId() == entityLivingBase.getEntityId() : false) : (isTargetMovementPacket = false));
                if (!isTargetMovementPacket) {
                    return Unit.INSTANCE;
                }
                entityLivingBase = target;
                IMixinEntity iMixinEntity = entityLivingBase instanceof IMixinEntity ? (IMixinEntity)entityLivingBase : null;
                if (iMixinEntity != null) {
                    IMixinEntity $this$onPacket_u24lambda_u2430_u24lambda_u2429 = iMixinEntity;
                    boolean bl5 = false;
                    ((Collection)intavePositions).add(new Pair<Vec3, Long>(new Vec3($this$onPacket_u24lambda_u2430_u24lambda_u2429.getTrueX(), $this$onPacket_u24lambda_u2430_u24lambda_u2429.getTrueY(), $this$onPacket_u24lambda_u2430_u24lambda_u2429.getTrueZ()), System.currentTimeMillis()));
                }
                event2.cancelEvent();
                if (intavePacketQueue.size() >= INSTANCE.getIntaveMaxPackets()) {
                    QueueData oldest = intavePacketQueue.poll();
                    if (oldest != null) {
                        PacketUtils.INSTANCE.schedulePacketProcess(oldest.getPacket());
                    }
                    intavePositions.poll();
                }
                ((Collection)intavePacketQueue).add(new QueueData(packet, System.currentTimeMillis()));
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean onGameLoop$lambda$35$lambda$32$lambda$31(BacktrackData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTime() + (long)INSTANCE.getSupposedDelay() < System.currentTimeMillis();
    }

    private static final boolean onGameLoop$lambda$35$lambda$33(long $now, QueueData queueData) {
        boolean bl;
        Packet<?> packet = queueData.component1();
        long timestamp = queueData.component2();
        if (timestamp <= $now - intaveCurrentDelay) {
            PacketUtils.INSTANCE.schedulePacketProcess(packet);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    private static final boolean onGameLoop$lambda$35$lambda$34(long $now, Pair pair) {
        long timestamp = ((Number)pair.component2()).longValue();
        return timestamp < $now - intaveCurrentDelay;
    }

    private static final Unit onGameLoop$lambda$35(GameLoopEvent it) {
        EntityLivingBase target;
        IMixinEntity targetMixin;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Legacy")) {
            Map $this$forEach$iv = backtrackedPlayer;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry element$iv;
                Map.Entry entry = element$iv = iterator2.next();
                boolean bl = false;
                UUID key = (UUID)entry.getKey();
                List backtrackData = (List)entry.getValue();
                CollectionsKt.removeAll(backtrackData, Backtrack::onGameLoop$lambda$35$lambda$32$lambda$31);
                if (!backtrackData.isEmpty()) continue;
                INSTANCE.removeBacktrackData(key);
            }
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Zone") && Backtrack.INSTANCE.getMc().thePlayer != null && Backtrack.INSTANCE.getMc().theWorld != null) {
            if (zoneTarget != null) {
                WorldClient worldClient = Backtrack.INSTANCE.getMc().theWorld;
                EntityLivingBase entityLivingBase = zoneTarget;
                Intrinsics.checkNotNull(entityLivingBase);
                if (worldClient.getEntityByID(entityLivingBase.getEntityId()) == null) {
                    INSTANCE.flushZonePackets();
                    zoneTarget = null;
                    zoneHasData = false;
                    return Unit.INSTANCE;
                }
            }
            EntityLivingBase entityLivingBase = zoneTarget;
            if (entityLivingBase == null) {
                return Unit.INSTANCE;
            }
            EntityLivingBase t = entityLivingBase;
            if (!zoneHasData) {
                return Unit.INSTANCE;
            }
            double worldX = zoneRealX / 32.0;
            double worldY = zoneRealY / 32.0;
            double worldZ = zoneRealZ / 32.0;
            double realDist = Backtrack.INSTANCE.getMc().thePlayer.getDistance(worldX, worldY, worldZ);
            double renderDist = Backtrack.INSTANCE.getMc().thePlayer.getDistance(t.posX, t.posY, t.posZ);
            if (zoneCanFlush) {
                INSTANCE.flushZonePackets();
                zoneCanFlush = false;
                return Unit.INSTANCE;
            }
            if (renderDist >= realDist || realDist > (double)INSTANCE.getZoneRange()) {
                INSTANCE.flushZonePackets();
            } else if (System.currentTimeMillis() - zoneLastFlush >= zoneDelay) {
                INSTANCE.flushZonePackets();
                zoneDelay = TimeUtils.INSTANCE.randomDelay(INSTANCE.getZoneMinDelay(), INSTANCE.getZoneMaxDelay());
            }
        }
        IMixinEntity iMixinEntity = targetMixin = (target = Backtrack.target) instanceof IMixinEntity ? (IMixinEntity)target : null;
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Modern")) {
            if (INSTANCE.shouldBacktrack() && targetMixin != null) {
                if (!Blink.INSTANCE.blinkingReceive() && targetMixin.getTruePos()) {
                    double trueDist = Backtrack.INSTANCE.getMc().thePlayer.getDistance(targetMixin.getTrueX(), targetMixin.getTrueY(), targetMixin.getTrueZ());
                    double dist = Backtrack.INSTANCE.getMc().thePlayer.getDistance(target.posX, target.posY, target.posZ);
                    if (!(!(trueDist <= 6.0) || INSTANCE.getSmart() && !(trueDist >= dist) || !Intrinsics.areEqual(INSTANCE.getStyle(), "Smooth") && globalTimer.hasTimePassed(INSTANCE.getSupposedDelay()))) {
                        shouldRender = true;
                        ClosedRange closedRange = INSTANCE.getDistance();
                        EntityPlayerSP entityPlayerSP = Backtrack.INSTANCE.getMc().thePlayer;
                        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                        if (RangesKt.floatRangeContains((ClosedRange<Float>)closedRange, PlayerExtensionKt.getDistanceToEntityBox(entityPlayerSP, target))) {
                            INSTANCE.handlePackets();
                        } else {
                            INSTANCE.handlePacketsRange();
                        }
                    } else {
                        INSTANCE.clear();
                    }
                }
            } else {
                INSTANCE.clear();
            }
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Intave")) {
            if (INSTANCE.shouldBacktrack() && targetMixin != null) {
                if (!Blink.INSTANCE.blinkingReceive() && targetMixin.getTruePos()) {
                    double trueDist = Backtrack.INSTANCE.getMc().thePlayer.getDistance(targetMixin.getTrueX(), targetMixin.getTrueY(), targetMixin.getTrueZ());
                    double dist = Backtrack.INSTANCE.getMc().thePlayer.getDistance(target.posX, target.posY, target.posZ);
                    if (trueDist > (double)INSTANCE.getIntaveMaxDist()) {
                        INSTANCE.drainOneIntavePacket();
                        return Unit.INSTANCE;
                    }
                    if (INSTANCE.getIntaveSmart() && trueDist < dist) {
                        Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
                        return Unit.INSTANCE;
                    }
                    shouldRender = true;
                    if (INSTANCE.getIntaveDelayJitter() > 0) {
                        long jitter = TimeUtils.INSTANCE.randomDelay(0, INSTANCE.getIntaveDelayJitter() * 2) - INSTANCE.getIntaveDelayJitter();
                        intaveCurrentDelay = RangesKt.coerceIn(intaveCurrentDelay + jitter, (long)((Number)intaveMinDelay.get()).intValue(), (long)((Number)intaveMaxDelay.get()).intValue());
                    }
                    long now = System.currentTimeMillis();
                    CollectionsKt.removeAll((Iterable)intavePacketQueue, arg_0 -> Backtrack.onGameLoop$lambda$35$lambda$33(now, arg_0));
                    CollectionsKt.removeAll((Iterable)intavePositions, arg_0 -> Backtrack.onGameLoop$lambda$35$lambda$34(now, arg_0));
                    ClosedRange closedRange = INSTANCE.getDistance();
                    EntityPlayerSP entityPlayerSP = Backtrack.INSTANCE.getMc().thePlayer;
                    Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                    if (RangesKt.floatRangeContains((ClosedRange<Float>)closedRange, PlayerExtensionKt.getDistanceToEntityBox(entityPlayerSP, target))) {
                        INSTANCE.drainOneIntavePacket();
                    }
                } else {
                    Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
                }
            } else {
                Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
            }
        }
        ignoreWholeTick = false;
        return Unit.INSTANCE;
    }

    private static final Unit onQueuePacketClear$lambda$36(GameLoopEvent it) {
        boolean shouldChangeDelay;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean bl = shouldChangeDelay = INSTANCE.isPacketQueueEmpty() && INSTANCE.getAreQueuedPacketsEmpty();
        if (!shouldChangeDelay) {
            modernDelay = TuplesKt.to(modernDelay.getFirst(), false);
        }
        if (shouldChangeDelay && !modernDelay.getSecond().booleanValue() && !INSTANCE.shouldBacktrack()) {
            delayForNextBacktrack = System.currentTimeMillis() + (long)INSTANCE.getNextBacktrackDelay();
            modernDelay = TuplesKt.to(TimeUtils.INSTANCE.randomDelay(((Number)minDelay.get()).intValue(), ((Number)maxDelay.get()).intValue()), true);
        }
        return Unit.INSTANCE;
    }

    private static final Unit onAttack$lambda$37(AttackEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (!EntityUtils.INSTANCE.isSelected(event2.getTargetEntity(), true)) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(target, event2.getTargetEntity())) {
            if (Intrinsics.areEqual(INSTANCE.getMode(), "Intave")) {
                Backtrack.clearIntavePackets$default(INSTANCE, false, false, 3, null);
            } else {
                Backtrack.clearPackets$default(INSTANCE, false, false, 3, null);
            }
            INSTANCE.reset();
        }
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Zone") && event2.getTargetEntity() instanceof EntityLivingBase) {
            Entity entity = event2.getTargetEntity();
            Intrinsics.checkNotNull(entity, "null cannot be cast to non-null type net.minecraft.entity.EntityLivingBase");
            EntityLivingBase entity2 = (EntityLivingBase)entity;
            if (!Intrinsics.areEqual(zoneTarget, entity2)) {
                INSTANCE.flushZonePackets();
                zoneHasData = false;
                zoneRealX = entity2.serverPosX;
                zoneRealY = entity2.serverPosY;
                zoneRealZ = entity2.serverPosZ;
                zoneHasData = true;
            }
            zoneTarget = entity2;
            zoneDelay = TimeUtils.INSTANCE.randomDelay(INSTANCE.getZoneMinDelay(), INSTANCE.getZoneMaxDelay());
        }
        if (event2.getTargetEntity() instanceof EntityLivingBase) {
            target = (EntityLivingBase)event2.getTargetEntity();
            if (Intrinsics.areEqual(INSTANCE.getMode(), "Intave")) {
                intaveCurrentDelay = TimeUtils.INSTANCE.randomDelay(((Number)intaveMinDelay.get()).intValue(), ((Number)intaveMaxDelay.get()).intValue());
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean onRender3D$lambda$41$lambda$39(Entity $entity, RenderManager $manager) {
        Vec3 it = MathExtensionsKt.minus(PlayerExtensionKt.getCurrPos($entity), MathExtensionsKt.getRenderPos($manager));
        boolean bl = false;
        GL11.glVertex3d(it.xCoord, it.yCoord, it.zCoord);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Unit onRender3D$lambda$41(Render3DEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        RenderManager renderManager = INSTANCE.getMc().getRenderManager();
        if (renderManager == null) {
            return Unit.INSTANCE;
        }
        RenderManager manager = renderManager;
        String string = INSTANCE.getMode().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "legacy": {
                Color color = Color.RED;
                Iterator iterator2 = Backtrack.INSTANCE.getMc().theWorld.loadedEntityList.iterator();
                while (iterator2.hasNext()) {
                    Entity entity = (Entity)iterator2.next();
                    if (!(entity instanceof EntityPlayer)) continue;
                    GL11.glPushMatrix();
                    GL11.glDisable(3553);
                    GL11.glBlendFunc(770, 771);
                    GL11.glEnable(2848);
                    GL11.glEnable(3042);
                    GL11.glDisable(2929);
                    Backtrack.INSTANCE.getMc().entityRenderer.disableLightmap();
                    GL11.glBegin(3);
                    Intrinsics.checkNotNull(color);
                    RenderUtils.INSTANCE.glColor(color);
                    INSTANCE.loopThroughBacktrackData(entity, () -> Backtrack.onRender3D$lambda$41$lambda$39(entity, manager));
                    GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
                    GL11.glEnd();
                    GL11.glEnable(2929);
                    GL11.glDisable(2848);
                    GL11.glDisable(3042);
                    GL11.glEnable(3553);
                    GL11.glPopMatrix();
                }
                return Unit.INSTANCE;
            }
            case "zone": {
                if (Intrinsics.areEqual(INSTANCE.getEspMode(), "None")) {
                    return Unit.INSTANCE;
                }
                EntityLivingBase entityLivingBase = zoneTarget;
                if (entityLivingBase == null) {
                    return Unit.INSTANCE;
                }
                EntityLivingBase t = entityLivingBase;
                if (!zoneHasData) {
                    return Unit.INSTANCE;
                }
                double realX = zoneRealX / 32.0;
                double realY = zoneRealY / 32.0;
                double realZ = zoneRealZ / 32.0;
                double renderX = realX - manager.renderPosX;
                double renderY = realY - manager.renderPosY;
                double renderZ = realZ - manager.renderPosZ;
                AxisAlignedBB offsetBox = t.getEntityBoundingBox().offset(renderX - t.posX, renderY - t.posY, renderZ - t.posZ);
                String string2 = INSTANCE.getEspMode().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                switch (string2) {
                    case "box": {
                        Intrinsics.checkNotNull(offsetBox);
                        RenderUtils.INSTANCE.drawBacktrackBox(offsetBox, INSTANCE.getColor());
                        return Unit.INSTANCE;
                    }
                    case "model": {
                        GL11.glPushMatrix();
                        GL11.glPushAttrib(1048575);
                        GlStateManager.color(0.6f, 0.6f, 0.6f, 1.0f);
                        manager.doRenderEntity(t, renderX, renderY, renderZ, t.prevRotationYaw + (t.rotationYaw - t.prevRotationYaw) * event2.getPartialTicks(), event2.getPartialTicks(), true);
                        GL11.glPopAttrib();
                        GL11.glPopMatrix();
                        return Unit.INSTANCE;
                    }
                    case "wireframe": {
                        GL11.glPushMatrix();
                        GL11.glPushAttrib(1048575);
                        GL11.glPolygonMode(1032, 6913);
                        GL11.glDisable(3553);
                        GL11.glDisable(2896);
                        GL11.glDisable(2929);
                        GL11.glEnable(2848);
                        GL11.glEnable(3042);
                        GL11.glBlendFunc(770, 771);
                        GL11.glLineWidth(INSTANCE.getWireframeWidth());
                        RenderUtils.INSTANCE.glColor(INSTANCE.getColor());
                        manager.doRenderEntity(t, renderX, renderY, renderZ, t.prevRotationYaw + (t.rotationYaw - t.prevRotationYaw) * event2.getPartialTicks(), event2.getPartialTicks(), true);
                        GL11.glPopAttrib();
                        GL11.glPopMatrix();
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
            case "intave": 
            case "modern": {
                if (!INSTANCE.shouldBacktrack()) return Unit.INSTANCE;
                if (shouldRender) break;
                return Unit.INSTANCE;
            }
            default: {
                return Unit.INSTANCE;
            }
        }
        EntityLivingBase entityLivingBase = target;
        if (entityLivingBase == null) return Unit.INSTANCE;
        EntityLivingBase $this$onRender3D_u24lambda_u2441_u24lambda_u2440 = entityLivingBase;
        boolean bl = false;
        EntityLivingBase entityLivingBase2 = target;
        Intrinsics.checkNotNull(entityLivingBase2, "null cannot be cast to non-null type net.ccbluex.avocado.injection.implementations.IMixinEntity");
        IMixinEntity targetEntity = entityLivingBase2;
        Vec3 vec3 = MathExtensionsKt.minus(PlayerExtensionKt.getInterpolatedPosition(targetEntity), MathExtensionsKt.getRenderPos(manager));
        double x = MathExtensionsKt.component1(vec3);
        double y = MathExtensionsKt.component2(vec3);
        double z = MathExtensionsKt.component3(vec3);
        if (targetEntity.getTruePos()) {
            String string3 = INSTANCE.getEspMode().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
            switch (string3) {
                case "box": {
                    AxisAlignedBB axisAlignedBB = $this$onRender3D_u24lambda_u2441_u24lambda_u2440.getEntityBoundingBox();
                    Intrinsics.checkNotNullExpressionValue(axisAlignedBB, "getEntityBoundingBox(...)");
                    AxisAlignedBB axisAlignedBB2 = MathExtensionsKt.offset(axisAlignedBB, MathExtensionsKt.plus(MathExtensionsKt.unaryMinus(PlayerExtensionKt.getCurrPos($this$onRender3D_u24lambda_u2441_u24lambda_u2440)), new Vec3(x, y, z)));
                    Intrinsics.checkNotNull(axisAlignedBB2);
                    RenderUtils.INSTANCE.drawBacktrackBox(axisAlignedBB2, INSTANCE.getColor());
                    return Unit.INSTANCE;
                }
                case "model": {
                    GL11.glPushMatrix();
                    GL11.glPushAttrib(1048575);
                    GlStateManager.color(0.6f, 0.6f, 0.6f, 1.0f);
                    manager.doRenderEntity($this$onRender3D_u24lambda_u2441_u24lambda_u2440, x, y, z, $this$onRender3D_u24lambda_u2441_u24lambda_u2440.prevRotationYaw + ($this$onRender3D_u24lambda_u2441_u24lambda_u2440.rotationYaw - $this$onRender3D_u24lambda_u2441_u24lambda_u2440.prevRotationYaw) * event2.getPartialTicks(), event2.getPartialTicks(), true);
                    GL11.glPopAttrib();
                    GL11.glPopMatrix();
                    return Unit.INSTANCE;
                }
                case "wireframe": {
                    GL11.glPushMatrix();
                    GL11.glPushAttrib(1048575);
                    GL11.glPolygonMode(1032, 6913);
                    GL11.glDisable(3553);
                    GL11.glDisable(2896);
                    GL11.glDisable(2929);
                    GL11.glEnable(2848);
                    GL11.glEnable(3042);
                    GL11.glBlendFunc(770, 771);
                    GL11.glLineWidth(INSTANCE.getWireframeWidth());
                    RenderUtils.INSTANCE.glColor(INSTANCE.getColor());
                    manager.doRenderEntity($this$onRender3D_u24lambda_u2441_u24lambda_u2440, x, y, z, $this$onRender3D_u24lambda_u2441_u24lambda_u2440.prevRotationYaw + ($this$onRender3D_u24lambda_u2441_u24lambda_u2440.rotationYaw - $this$onRender3D_u24lambda_u2441_u24lambda_u2440.prevRotationYaw) * event2.getPartialTicks(), event2.getPartialTicks(), true);
                    RenderUtils.INSTANCE.glColor(INSTANCE.getColor());
                    manager.doRenderEntity($this$onRender3D_u24lambda_u2441_u24lambda_u2440, x, y, z, $this$onRender3D_u24lambda_u2441_u24lambda_u2440.prevRotationYaw + ($this$onRender3D_u24lambda_u2441_u24lambda_u2440.rotationYaw - $this$onRender3D_u24lambda_u2441_u24lambda_u2440.prevRotationYaw) * event2.getPartialTicks(), event2.getPartialTicks(), true);
                    GL11.glPopAttrib();
                    GL11.glPopMatrix();
                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onEntityMove$lambda$42(EntityMovementEvent event2) {
        Entity entity;
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Legacy") && Intrinsics.areEqual(INSTANCE.getLegacyPos(), "ClientPos") && (entity = event2.getMovedEntity()) instanceof EntityPlayer) {
            UUID uUID = ((EntityPlayer)entity).getUniqueID();
            Intrinsics.checkNotNullExpressionValue(uUID, "getUniqueID(...)");
            INSTANCE.addBacktrackData(uUID, entity.posX, entity.posY, entity.posZ, System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$43(WorldEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        if (Intrinsics.areEqual(INSTANCE.getMode(), "Modern")) {
            if (event2.getWorldClient() == null) {
                Backtrack.clearPackets$default(INSTANCE, false, false, 2, null);
            }
            target = null;
        } else if (Intrinsics.areEqual(INSTANCE.getMode(), "Intave")) {
            if (event2.getWorldClient() == null) {
                Backtrack.clearIntavePackets$default(INSTANCE, false, false, 2, null);
            }
            target = null;
        }
        return Unit.INSTANCE;
    }

    private static final boolean handlePackets$lambda$45(QueueData queueData) {
        boolean bl;
        Packet<?> packet = queueData.component1();
        long timestamp = queueData.component2();
        if (timestamp <= System.currentTimeMillis() - (long)INSTANCE.getSupposedDelay()) {
            PacketUtils.INSTANCE.schedulePacketProcess(packet);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    private static final boolean handlePackets$lambda$46(Pair pair) {
        long timestamp = ((Number)pair.component2()).longValue();
        return timestamp < System.currentTimeMillis() - (long)INSTANCE.getSupposedDelay();
    }

    private static final boolean handlePacketsRange$lambda$47(long $time, QueueData queueData) {
        boolean bl;
        Packet<?> packet = queueData.component1();
        long timestamp = queueData.component2();
        if (timestamp <= $time) {
            PacketUtils.INSTANCE.schedulePacketProcess(packet);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    private static final boolean handlePacketsRange$lambda$48(long $time, Pair pair) {
        long timestamp = ((Number)pair.component2()).longValue();
        return timestamp < $time;
    }

    private static final boolean clearPackets$lambda$49(boolean $handlePackets, QueueData it) {
        if ($handlePackets) {
            PacketUtils.INSTANCE.schedulePacketProcess(it.getPacket());
        }
        return true;
    }

    private static final boolean clearIntavePackets$lambda$50(boolean $handlePackets, QueueData it) {
        if ($handlePackets) {
            PacketUtils.INSTANCE.schedulePacketProcess(it.getPacket());
        }
        return true;
    }

    private static final boolean getNearestTrackedDistance$lambda$51(Entity $entity, Ref.DoubleRef $nearestRange) {
        EntityPlayerSP entityPlayerSP = Backtrack.INSTANCE.getMc().thePlayer;
        Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
        double range = PlayerExtensionKt.getDistanceToEntityBox($entity, entityPlayerSP);
        if (range < $nearestRange.element || $nearestRange.element == 0.0) {
            $nearestRange.element = range;
        }
        return false;
    }

    private static final Object runWithNearestTrackedDistance$lambda$53(Function0 $f) {
        return $f.invoke();
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Backtrack.class, "nextBacktrackDelay", "getNextBacktrackDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "mode", "getMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "legacyPos", "getLegacyPos()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "style", "getStyle()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "distance", "getDistance()Lkotlin/ranges/ClosedFloatingPointRange;", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "smart", "getSmart()Z", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "intaveMaxDist", "getIntaveMaxDist()F", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "intaveSmart", "getIntaveSmart()Z", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "intaveMaxPackets", "getIntaveMaxPackets()I", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "intaveDelayJitter", "getIntaveDelayJitter()I", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "zoneMinDelay", "getZoneMinDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "zoneMaxDelay", "getZoneMaxDelay()I", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "zoneRange", "getZoneRange()F", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "espMode", "getEspMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "wireframeWidth", "getWireframeWidth()F", 0)), Reflection.property1(new PropertyReference1Impl(Backtrack.class, "maximumCachedPositions", "getMaximumCachedPositions()I", 0))};
        $$delegatedProperties = object;
        INSTANCE = new Backtrack();
        nextBacktrackDelay$delegate = Configurable.int$default(INSTANCE, "NextBacktrackDelay", 0, new IntRange(0, 2000), null, Backtrack::nextBacktrackDelay_delegate$lambda$0, 8, null);
        maxDelay = Configurable.int$default(INSTANCE, "MaxDelay", 80, new IntRange(0, 2000), null, Backtrack::maxDelay$lambda$1, 8, null).onChange(Backtrack::maxDelay$lambda$2);
        minDelay = Configurable.int$default(INSTANCE, "MinDelay", 80, new IntRange(0, 2000), null, Backtrack::minDelay$lambda$3, 8, null).onChange(Backtrack::minDelay$lambda$4);
        object = new String[]{"Legacy", "Modern", "Intave", "Zone"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Modern", null, 8, null).onChanged(Backtrack::mode_delegate$lambda$5);
        object = new String[]{"ClientPos", "ServerPos"};
        legacyPos$delegate = INSTANCE.choices("Caching mode", (String[])object, "ClientPos", Backtrack::legacyPos_delegate$lambda$6);
        object = new String[]{"Pulse", "Smooth"};
        style$delegate = INSTANCE.choices("Style", (String[])object, "Smooth", Backtrack::style_delegate$lambda$7);
        distance$delegate = Configurable.floatRange$default(INSTANCE, "Distance", RangesKt.rangeTo(2.0f, 3.0f), RangesKt.rangeTo(0.0f, 6.0f), null, Backtrack::distance_delegate$lambda$8, 8, null);
        smart$delegate = INSTANCE.boolean("Smart", true, Backtrack::smart_delegate$lambda$9);
        intaveMaxDelay = Configurable.int$default(INSTANCE, "Intave-MaxDelay", 120, new IntRange(50, 400), null, Backtrack::intaveMaxDelay$lambda$10, 8, null).onChange(Backtrack::intaveMaxDelay$lambda$11);
        intaveMinDelay = Configurable.int$default(INSTANCE, "Intave-MinDelay", 80, new IntRange(20, 300), null, Backtrack::intaveMinDelay$lambda$12, 8, null).onChange(Backtrack::intaveMinDelay$lambda$13);
        intaveMaxDist$delegate = Configurable.float$default(INSTANCE, "Intave-MaxDist", 6.0f, RangesKt.rangeTo(3.0f, 8.0f), null, Backtrack::intaveMaxDist_delegate$lambda$14, 8, null);
        intaveSmart$delegate = INSTANCE.boolean("Intave-Smart", true, Backtrack::intaveSmart_delegate$lambda$15);
        intaveMaxPackets$delegate = Configurable.int$default(INSTANCE, "Intave-MaxPackets", 20, new IntRange(5, 50), null, Backtrack::intaveMaxPackets_delegate$lambda$16, 8, null);
        intaveDelayJitter$delegate = Configurable.int$default(INSTANCE, "Intave-DelayJitter", 15, new IntRange(0, 50), null, Backtrack::intaveDelayJitter_delegate$lambda$17, 8, null);
        zoneMinDelay$delegate = Configurable.int$default(INSTANCE, "ZoneMinDelay", 100, new IntRange(0, 1000), null, Backtrack::zoneMinDelay_delegate$lambda$18, 8, null);
        zoneMaxDelay$delegate = Configurable.int$default(INSTANCE, "ZoneMaxDelay", 200, new IntRange(0, 1000), null, Backtrack::zoneMaxDelay_delegate$lambda$19, 8, null);
        zoneRange$delegate = Configurable.float$default(INSTANCE, "ZoneRange", 3.0f, RangesKt.rangeTo(0.0f, 10.0f), null, Backtrack::zoneRange_delegate$lambda$20, 8, null);
        zonePackets = Collections.synchronizedList(new ArrayList());
        zoneSkipPackets = new ArrayList();
        zoneLastFlush = System.currentTimeMillis();
        object = new String[]{"None", "Box", "Model", "Wireframe"};
        espMode$delegate = INSTANCE.choices("ESP-Mode", (String[])object, "Box", Backtrack::espMode_delegate$lambda$21).subjective();
        wireframeWidth$delegate = Configurable.float$default(INSTANCE, "WireFrame-Width", 1.0f, RangesKt.rangeTo(0.5f, 5.0f), null, Backtrack::wireframeWidth_delegate$lambda$22, 8, null);
        espColor = ColorSettingsInteger.with$default(new ColorSettingsInteger(INSTANCE, "ESPColor", null, false, Backtrack::espColor$lambda$23, 12, null), 255, 255, 255, 0, 8, null);
        packetQueue = new ConcurrentLinkedQueue();
        positions = new ConcurrentLinkedQueue();
        globalTimer = new MSTimer();
        shouldRender = true;
        modernDelay = TuplesKt.to(TimeUtils.INSTANCE.randomDelay(((Number)minDelay.get()).intValue(), ((Number)maxDelay.get()).intValue()), false);
        intavePacketQueue = new ConcurrentLinkedQueue();
        intavePositions = new ConcurrentLinkedQueue();
        maximumCachedPositions$delegate = Configurable.int$default(INSTANCE, "MaxCachedPositions", 10, new IntRange(1, 20), null, Backtrack::maximumCachedPositions_delegate$lambda$24, 8, null);
        backtrackedPlayer = new ConcurrentHashMap();
        object = new String[]{"game.player.hurt", "game.player.die"};
        nonDelayedSoundSubstrings = object;
        object = INSTANCE;
        Function1<Event, Unit> action$iv = Backtrack::onPacket$lambda$30;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Backtrack::onGameLoop$lambda$35;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onGameLoop = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        priority$iv = -6;
        action$iv = Backtrack::onQueuePacketClear$lambda$36;
        always$iv = false;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(GameLoopEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onQueuePacketClear = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Backtrack::onAttack$lambda$37;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Backtrack::onRender3D$lambda$41;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render3DEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender3D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Backtrack::onEntityMove$lambda$42;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(EntityMovementEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onEntityMove = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = Backtrack::onWorld$lambda$43;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<PacketEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

