/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.extensions.NetworkExtensionKt;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.ccbluex.avocado.utils.rotation.RotationUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.potion.Potion;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010}\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u007fJ\n\u0010\u008b\u0001\u001a\u00030\u0081\u0001H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u001b\u00104\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010\u0007R\u001b\u0010:\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b?\u0010\t\u001a\u0004\b>\u0010\u0007R\u001b\u0010@\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bA\u0010\u0007R\u001b\u0010C\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u001b\u0010L\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bM\u0010\u0007R\u001b\u0010O\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bQ\u0010\t\u001a\u0004\bP\u0010\u0007R\u001b\u0010R\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bT\u0010\t\u001a\u0004\bS\u0010\u0007R\u001b\u0010U\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\bW\u0010XR\u001b\u0010[\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b]\u0010!\u001a\u0004\b\\\u0010\u001fR\u001b\u0010^\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b`\u0010\t\u001a\u0004\b_\u0010\u0007R\u001b\u0010a\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bc\u0010Z\u001a\u0004\bb\u0010XR\u001b\u0010d\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bf\u0010Z\u001a\u0004\be\u0010XR\u0014\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0kX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010m\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001d0oX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010r\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010s\u001a\b\u0012\u0004\u0012\u00020\u001d0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010t\u001a\b\u0012\u0004\u0012\u00020\u000b0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010u\u001a\b\u0012\u0004\u0012\u00020\u000b0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010v\u001a\b\u0012\u0004\u0012\u00020\u000b0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010w\u001a\b\u0012\u0004\u0012\u00020\u000b0hX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0kX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020z0h\u00a2\u0006\b\n\u0000\u001a\u0004\b{\u0010|R\u0018\u0010\u0080\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0086\u0001\u0010\u0083\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u0088\u0001\u0010\u0083\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0081\u0001\u00a2\u0006\r\n\u0003\u0010\u0084\u0001\u001a\u0006\b\u008a\u0001\u0010\u0083\u0001\u00a8\u0006\u008c\u0001"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/AntiBot;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "tab", "", "getTab", "()Z", "tab$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "tabMode", "", "getTabMode", "()Ljava/lang/String;", "tabMode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "entityID", "getEntityID", "entityID$delegate", "invalidUUID", "getInvalidUUID", "invalidUUID$delegate", "color", "getColor", "color$delegate", "livingTime", "getLivingTime", "livingTime$delegate", "livingTimeTicks", "", "getLivingTimeTicks", "()I", "livingTimeTicks$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "capabilities", "getCapabilities", "capabilities$delegate", "ground", "getGround", "ground$delegate", "air", "getAir", "air$delegate", "invalidGround", "getInvalidGround", "invalidGround$delegate", "invalidSpeed", "getInvalidSpeed", "invalidSpeed$delegate", "swing", "getSwing", "swing$delegate", "health", "getHealth", "health$delegate", "derp", "getDerp", "derp$delegate", "wasInvisible", "getWasInvisible", "wasInvisible$delegate", "armor", "getArmor", "armor$delegate", "ping", "getPing", "ping$delegate", "needHit", "getNeedHit", "needHit$delegate", "duplicateInWorld", "getDuplicateInWorld", "duplicateInWorld$delegate", "duplicateInTab", "getDuplicateInTab", "duplicateInTab$delegate", "duplicateProfile", "getDuplicateProfile", "duplicateProfile$delegate", "properties", "getProperties", "properties$delegate", "alwaysInRadius", "getAlwaysInRadius", "alwaysInRadius$delegate", "alwaysRadius", "", "getAlwaysRadius", "()F", "alwaysRadius$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "alwaysRadiusTick", "getAlwaysRadiusTick", "alwaysRadiusTick$delegate", "alwaysBehind", "getAlwaysBehind", "alwaysBehind$delegate", "alwaysBehindRadius", "getAlwaysBehindRadius", "alwaysBehindRadius$delegate", "behindRotDiffToIgnore", "getBehindRotDiffToIgnore", "behindRotDiffToIgnore$delegate", "groundList", "", "airList", "invalidGroundList", "", "invalidSpeedList", "swingList", "invisibleList", "", "propertiesList", "hitList", "notAlwaysInRadiusList", "alwaysBehindList", "worldPlayerNames", "worldDuplicateNames", "tabPlayerNames", "tabDuplicateNames", "entityTickMap", "botList", "Ljava/util/UUID;", "getBotList", "()Ljava/util/Set;", "isBot", "entity", "Lnet/minecraft/entity/EntityLivingBase;", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onPacket", "getOnPacket", "onAttack", "getOnAttack", "onWorld", "getOnWorld", "clearAll", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAntiBot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AntiBot.kt\nnet/ccbluex/avocado/features/module/modules/misc/AntiBot\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,377:1\n1782#2,4:378\n1782#2,4:382\n1782#2,4:386\n1755#2,3:390\n1863#2,2:393\n22#3,7:395\n22#3,7:402\n22#3,7:409\n22#3,7:416\n*S KotlinDebug\n*F\n+ 1 AntiBot.kt\nnet/ccbluex/avocado/features/module/modules/misc/AntiBot\n*L\n162#1:378,4\n180#1:382,4\n196#1:386,4\n204#1:390,3\n221#1:393,2\n218#1:395,7\n238#1:402,7\n349#1:409,7\n356#1:416,7\n*E\n"})
public final class AntiBot
extends Module {
    @NotNull
    public static final AntiBot INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue tab$delegate;
    @NotNull
    private static final ListValue tabMode$delegate;
    @NotNull
    private static final BoolValue entityID$delegate;
    @NotNull
    private static final BoolValue invalidUUID$delegate;
    @NotNull
    private static final BoolValue color$delegate;
    @NotNull
    private static final BoolValue livingTime$delegate;
    @NotNull
    private static final IntValue livingTimeTicks$delegate;
    @NotNull
    private static final BoolValue capabilities$delegate;
    @NotNull
    private static final BoolValue ground$delegate;
    @NotNull
    private static final BoolValue air$delegate;
    @NotNull
    private static final BoolValue invalidGround$delegate;
    @NotNull
    private static final BoolValue invalidSpeed$delegate;
    @NotNull
    private static final BoolValue swing$delegate;
    @NotNull
    private static final BoolValue health$delegate;
    @NotNull
    private static final BoolValue derp$delegate;
    @NotNull
    private static final BoolValue wasInvisible$delegate;
    @NotNull
    private static final BoolValue armor$delegate;
    @NotNull
    private static final BoolValue ping$delegate;
    @NotNull
    private static final BoolValue needHit$delegate;
    @NotNull
    private static final BoolValue duplicateInWorld$delegate;
    @NotNull
    private static final BoolValue duplicateInTab$delegate;
    @NotNull
    private static final BoolValue duplicateProfile$delegate;
    @NotNull
    private static final BoolValue properties$delegate;
    @NotNull
    private static final BoolValue alwaysInRadius$delegate;
    @NotNull
    private static final FloatValue alwaysRadius$delegate;
    @NotNull
    private static final IntValue alwaysRadiusTick$delegate;
    @NotNull
    private static final BoolValue alwaysBehind$delegate;
    @NotNull
    private static final FloatValue alwaysBehindRadius$delegate;
    @NotNull
    private static final FloatValue behindRotDiffToIgnore$delegate;
    @NotNull
    private static final Set<Integer> groundList;
    @NotNull
    private static final Set<Integer> airList;
    @NotNull
    private static final Map<Integer, Integer> invalidGroundList;
    @NotNull
    private static final Set<Integer> invalidSpeedList;
    @NotNull
    private static final Set<Integer> swingList;
    @NotNull
    private static final List<Integer> invisibleList;
    @NotNull
    private static final Set<Integer> propertiesList;
    @NotNull
    private static final Set<Integer> hitList;
    @NotNull
    private static final Set<Integer> notAlwaysInRadiusList;
    @NotNull
    private static final Set<Integer> alwaysBehindList;
    @NotNull
    private static final Set<String> worldPlayerNames;
    @NotNull
    private static final Set<String> worldDuplicateNames;
    @NotNull
    private static final Set<String> tabPlayerNames;
    @NotNull
    private static final Set<String> tabDuplicateNames;
    @NotNull
    private static final Map<Integer, Integer> entityTickMap;
    @NotNull
    private static final Set<UUID> botList;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onPacket;
    @NotNull
    private static final Unit onAttack;
    @NotNull
    private static final Unit onWorld;

    private AntiBot() {
        super("AntiBot", Category.MISC, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getTab() {
        return (Boolean)tab$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final String getTabMode() {
        return (String)tabMode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1]);
    }

    private final boolean getEntityID() {
        return (Boolean)entityID$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getInvalidUUID() {
        return (Boolean)invalidUUID$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getColor() {
        return (Boolean)color$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getLivingTime() {
        return (Boolean)livingTime$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final int getLivingTimeTicks() {
        return ((Number)livingTimeTicks$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).intValue();
    }

    private final boolean getCapabilities() {
        return (Boolean)capabilities$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final boolean getGround() {
        return (Boolean)ground$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getAir() {
        return (Boolean)air$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    private final boolean getInvalidGround() {
        return (Boolean)invalidGround$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[10]);
    }

    private final boolean getInvalidSpeed() {
        return (Boolean)invalidSpeed$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[11]);
    }

    private final boolean getSwing() {
        return (Boolean)swing$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[12]);
    }

    private final boolean getHealth() {
        return (Boolean)health$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[13]);
    }

    private final boolean getDerp() {
        return (Boolean)derp$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[14]);
    }

    private final boolean getWasInvisible() {
        return (Boolean)wasInvisible$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[15]);
    }

    private final boolean getArmor() {
        return (Boolean)armor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[16]);
    }

    private final boolean getPing() {
        return (Boolean)ping$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[17]);
    }

    private final boolean getNeedHit() {
        return (Boolean)needHit$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[18]);
    }

    private final boolean getDuplicateInWorld() {
        return (Boolean)duplicateInWorld$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[19]);
    }

    private final boolean getDuplicateInTab() {
        return (Boolean)duplicateInTab$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[20]);
    }

    private final boolean getDuplicateProfile() {
        return (Boolean)duplicateProfile$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[21]);
    }

    private final boolean getProperties() {
        return (Boolean)properties$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[22]);
    }

    private final boolean getAlwaysInRadius() {
        return (Boolean)alwaysInRadius$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[23]);
    }

    private final float getAlwaysRadius() {
        return ((Number)alwaysRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[24])).floatValue();
    }

    private final int getAlwaysRadiusTick() {
        return ((Number)alwaysRadiusTick$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[25])).intValue();
    }

    private final boolean getAlwaysBehind() {
        return (Boolean)alwaysBehind$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[26]);
    }

    private final float getAlwaysBehindRadius() {
        return ((Number)alwaysBehindRadius$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[27])).floatValue();
    }

    private final float getBehindRotDiffToIgnore() {
        return ((Number)behindRotDiffToIgnore$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[28])).floatValue();
    }

    @NotNull
    public final Set<UUID> getBotList() {
        return botList;
    }

    public final boolean isBot(@NotNull EntityLivingBase entity) {
        Object $this$count$iv;
        String playerName;
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (!(entity instanceof EntityPlayer)) {
            return false;
        }
        if (!this.handleEvents()) {
            return false;
        }
        if (this.getColor()) {
            String string = ((EntityPlayer)entity).getDisplayName().getFormattedText();
            Intrinsics.checkNotNullExpressionValue(string, "getFormattedText(...)");
            if (!StringsKt.contains$default((CharSequence)StringsKt.replace$default(string, "\u00a7r", "", false, 4, null), "\u00a7", false, 2, null)) {
                return true;
            }
        }
        if (this.getLivingTime() && entity.ticksExisted < this.getLivingTimeTicks()) {
            return true;
        }
        if (this.getGround() && !groundList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getAir() && !airList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getSwing() && !swingList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getHealth() && (((EntityPlayer)entity).getHealth() > 20.0f || ((EntityPlayer)entity).getHealth() < 0.0f)) {
            return true;
        }
        if (this.getEntityID() && (((EntityPlayer)entity).getEntityId() >= 1000000000 || ((EntityPlayer)entity).getEntityId() <= 0)) {
            return true;
        }
        if (this.getDerp() && (entity.rotationPitch > 90.0f || entity.rotationPitch < -90.0f)) {
            return true;
        }
        if (this.getWasInvisible() && invisibleList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getProperties() && !propertiesList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getArmor() && ((EntityPlayer)entity).inventory.armorInventory[0] == null && ((EntityPlayer)entity).inventory.armorInventory[1] == null && ((EntityPlayer)entity).inventory.armorInventory[2] == null && ((EntityPlayer)entity).inventory.armorInventory[3] == null) {
            return true;
        }
        if (this.getPing() && PlayerExtensionKt.getPing((EntityPlayer)entity) == 0) {
            return true;
        }
        if (this.getInvalidUUID() && this.getMc().getNetHandler().getPlayerInfo(((EntityPlayer)entity).getUniqueID()) == null) {
            return true;
        }
        if (this.getCapabilities() && (((EntityPlayer)entity).isSpectator() || ((EntityPlayer)entity).capabilities.isFlying || ((EntityPlayer)entity).capabilities.allowFlying || ((EntityPlayer)entity).capabilities.disableDamage || ((EntityPlayer)entity).capabilities.isCreativeMode)) {
            return true;
        }
        if (this.getInvalidSpeed() && invalidSpeedList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getNeedHit() && !hitList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getInvalidGround() && ((Number)invalidGroundList.getOrDefault(((EntityPlayer)entity).getEntityId(), 0)).intValue() >= 10) {
            return true;
        }
        if (this.getAlwaysInRadius() && !notAlwaysInRadiusList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getAlwaysBehind() && alwaysBehindList.contains(((EntityPlayer)entity).getEntityId())) {
            return true;
        }
        if (this.getDuplicateProfile()) {
            int n;
            Collection<NetworkPlayerInfo> collection = this.getMc().getNetHandler().getPlayerInfoMap();
            Intrinsics.checkNotNullExpressionValue(collection, "getPlayerInfoMap(...)");
            Iterable $this$count$iv2 = collection;
            boolean $i$f$count = false;
            if (((Collection)$this$count$iv2).isEmpty()) {
                n = 0;
            } else {
                int count$iv = 0;
                for (Object element$iv : $this$count$iv2) {
                    NetworkPlayerInfo it = (NetworkPlayerInfo)element$iv;
                    boolean bl = false;
                    if (!(Intrinsics.areEqual(it.getGameProfile().getName(), ((EntityPlayer)entity).getGameProfile().getName()) && !Intrinsics.areEqual(it.getGameProfile().getId(), ((EntityPlayer)entity).getGameProfile().getId())) || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                n = count$iv;
            }
            return n == 1;
        }
        if (this.getDuplicateInWorld()) {
            List list = this.getMc().theWorld.playerEntities;
            Intrinsics.checkNotNullExpressionValue(list, "playerEntities");
            for (EntityPlayer player : CollectionsKt.filterNotNull(list)) {
                boolean bl;
                playerName = player.getName();
                if (worldPlayerNames.contains(playerName)) {
                    Intrinsics.checkNotNull(playerName);
                    bl = worldDuplicateNames.add(playerName);
                    continue;
                }
                Intrinsics.checkNotNull(playerName);
                bl = worldPlayerNames.add(playerName);
            }
            if (!((Collection)worldDuplicateNames).isEmpty()) {
                int n;
                List list2 = this.getMc().theWorld.playerEntities;
                Intrinsics.checkNotNullExpressionValue(list2, "playerEntities");
                $this$count$iv = list2;
                boolean $i$f$count = false;
                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                    n = 0;
                } else {
                    int count$iv = 0;
                    Iterator iterator2 = $this$count$iv.iterator();
                    while (iterator2.hasNext()) {
                        Object element$iv = iterator2.next();
                        EntityPlayer it = (EntityPlayer)element$iv;
                        boolean bl = false;
                        if (!worldDuplicateNames.contains(it.getName()) || ++count$iv >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    n = count$iv;
                }
                return n > 1;
            }
        }
        if (this.getDuplicateInTab()) {
            Collection<NetworkPlayerInfo> collection = this.getMc().getNetHandler().getPlayerInfoMap();
            Intrinsics.checkNotNullExpressionValue(collection, "getPlayerInfoMap(...)");
            for (NetworkPlayerInfo networkPlayerInfo : CollectionsKt.filterNotNull((Iterable)collection)) {
                playerName = ColorUtils.INSTANCE.stripColor(NetworkExtensionKt.getFullName(networkPlayerInfo));
                boolean bl = tabPlayerNames.contains(playerName) ? tabDuplicateNames.add(playerName) : tabPlayerNames.add(playerName);
            }
            if (!((Collection)tabDuplicateNames).isEmpty()) {
                int n;
                Collection<NetworkPlayerInfo> collection2 = this.getMc().getNetHandler().getPlayerInfoMap();
                Intrinsics.checkNotNullExpressionValue(collection2, "getPlayerInfoMap(...)");
                $this$count$iv = collection2;
                boolean $i$f$count = false;
                if (((Collection)$this$count$iv).isEmpty()) {
                    n = 0;
                } else {
                    int count$iv = 0;
                    Iterator iterator3 = $this$count$iv.iterator();
                    while (iterator3.hasNext()) {
                        Object element$iv = iterator3.next();
                        NetworkPlayerInfo it = (NetworkPlayerInfo)element$iv;
                        boolean bl = false;
                        Intrinsics.checkNotNull(it);
                        if (!tabDuplicateNames.contains(ColorUtils.INSTANCE.stripColor(NetworkExtensionKt.getFullName(it))) || ++count$iv >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    n = count$iv;
                }
                return n > 1;
            }
        }
        if (this.getTab()) {
            boolean bl;
            block43: {
                boolean equals = Intrinsics.areEqual(this.getTabMode(), "Equals");
                String string = ((EntityPlayer)entity).getDisplayName().getFormattedText();
                Intrinsics.checkNotNullExpressionValue(string, "getFormattedText(...)");
                String targetName = ColorUtils.INSTANCE.stripColor(string);
                Collection<NetworkPlayerInfo> collection = this.getMc().getNetHandler().getPlayerInfoMap();
                Intrinsics.checkNotNullExpressionValue(collection, "getPlayerInfoMap(...)");
                Iterable $this$any$iv = collection;
                boolean $i$f$any = false;
                if (((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        NetworkPlayerInfo networkPlayerInfo = (NetworkPlayerInfo)element$iv;
                        boolean bl2 = false;
                        Intrinsics.checkNotNull(networkPlayerInfo);
                        String networkName = ColorUtils.INSTANCE.stripColor(NetworkExtensionKt.getFullName(networkPlayerInfo));
                        boolean bl3 = equals ? Intrinsics.areEqual(targetName, networkName) : StringsKt.contains$default((CharSequence)targetName, networkName, false, 2, null);
                        if (!bl3) continue;
                        bl = true;
                        break block43;
                    }
                    bl = false;
                }
            }
            boolean shouldReturn = bl;
            return !shouldReturn;
        }
        String string = ((EntityPlayer)entity).getName();
        Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
        return ((CharSequence)string).length() == 0 || Intrinsics.areEqual(((EntityPlayer)entity).getName(), this.getMc().thePlayer.getName());
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private final void clearAll() {
        hitList.clear();
        swingList.clear();
        groundList.clear();
        invalidGroundList.clear();
        invalidSpeedList.clear();
        invisibleList.clear();
        notAlwaysInRadiusList.clear();
        worldPlayerNames.clear();
        worldDuplicateNames.clear();
        tabPlayerNames.clear();
        tabDuplicateNames.clear();
        alwaysBehindList.clear();
        entityTickMap.clear();
        botList.clear();
    }

    private static final boolean tabMode_delegate$lambda$0() {
        return INSTANCE.getTab();
    }

    private static final boolean livingTimeTicks_delegate$lambda$1() {
        return INSTANCE.getLivingTime();
    }

    private static final boolean alwaysRadius_delegate$lambda$2() {
        return INSTANCE.getAlwaysInRadius();
    }

    private static final boolean alwaysRadiusTick_delegate$lambda$3() {
        return INSTANCE.getAlwaysInRadius();
    }

    private static final boolean alwaysBehindRadius_delegate$lambda$4() {
        return INSTANCE.getAlwaysBehind();
    }

    private static final boolean behindRotDiffToIgnore_delegate$lambda$5() {
        return INSTANCE.getAlwaysBehind();
    }

    private static final Unit onUpdate$lambda$11(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WorldClient worldClient = AntiBot.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient world = worldClient;
        List list = world.loadedEntityList;
        Intrinsics.checkNotNullExpressionValue(list, "loadedEntityList");
        Iterable $this$forEach$iv = list;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            GameProfile profile;
            Entity entity = (Entity)element$iv;
            boolean bl = false;
            if (!(entity instanceof EntityPlayer) || ((EntityPlayer)entity).getGameProfile() == null) continue;
            if (INSTANCE.isBot((EntityLivingBase)entity)) {
                if (botList.contains(profile.getId())) continue;
                ((Collection)botList).add(profile.getId());
                continue;
            }
            if (!botList.contains(profile.getId())) continue;
            ((Collection)botList).remove(profile.getId());
        }
        return Unit.INSTANCE;
    }

    private static final Unit onPacket$lambda$12(PacketEvent event2) {
        Entity entity;
        Intrinsics.checkNotNullParameter(event2, "event");
        if (AntiBot.INSTANCE.getMc().thePlayer == null || AntiBot.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        Packet<?> packet = event2.getPacket();
        if (packet instanceof S14PacketEntity && (entity = ((S14PacketEntity)packet).getEntity(AntiBot.INSTANCE.getMc().theWorld)) instanceof EntityPlayer) {
            if (((EntityPlayer)entity).onGround && !groundList.contains(((EntityPlayer)entity).getEntityId())) {
                ((Collection)groundList).add(((EntityPlayer)entity).getEntityId());
            }
            if (!((EntityPlayer)entity).onGround && !airList.contains(((EntityPlayer)entity).getEntityId())) {
                ((Collection)airList).add(((EntityPlayer)entity).getEntityId());
            }
            if (((EntityPlayer)entity).onGround) {
                if ((double)((EntityPlayer)entity).fallDistance > 0.0 || ((EntityPlayer)entity).posY == ((EntityPlayer)entity).prevPosY || !((EntityPlayer)entity).isCollidedVertically) {
                    invalidGroundList.putIfAbsent(((EntityPlayer)entity).getEntityId(), ((Number)invalidGroundList.getOrDefault(((EntityPlayer)entity).getEntityId(), 0)).intValue() + 1);
                }
                v0 = Unit.INSTANCE;
            } else {
                int currentVL = ((Number)invalidGroundList.getOrDefault(((EntityPlayer)entity).getEntityId(), 0)).intValue();
                v0 = currentVL > 0 ? invalidGroundList.putIfAbsent(((EntityPlayer)entity).getEntityId(), currentVL - 1) : invalidGroundList.remove(((EntityPlayer)entity).getEntityId());
            }
            if ((((EntityPlayer)entity).isInvisible() || ((EntityPlayer)entity).isInvisibleToPlayer(AntiBot.INSTANCE.getMc().thePlayer)) && !invisibleList.contains(((EntityPlayer)entity).getEntityId())) {
                ((Collection)invisibleList).add(((EntityPlayer)entity).getEntityId());
            }
            if (INSTANCE.getAlwaysInRadius()) {
                float distance = AntiBot.INSTANCE.getMc().thePlayer.getDistanceToEntity(entity);
                int currentTicks = ((Number)entityTickMap.getOrDefault(((EntityPlayer)entity).getEntityId(), 0)).intValue();
                if (distance < INSTANCE.getAlwaysRadius()) {
                    entityTickMap.put(((EntityPlayer)entity).getEntityId(), currentTicks + 1);
                } else {
                    entityTickMap.put(((EntityPlayer)entity).getEntityId(), 0);
                }
                Integer n = entityTickMap.get(((EntityPlayer)entity).getEntityId());
                Intrinsics.checkNotNull(n);
                if (((Number)n).intValue() >= INSTANCE.getAlwaysRadiusTick()) {
                    ((Collection)notAlwaysInRadiusList).remove(((EntityPlayer)entity).getEntityId());
                } else if (!notAlwaysInRadiusList.contains(((EntityPlayer)entity).getEntityId())) {
                    ((Collection)notAlwaysInRadiusList).add(((EntityPlayer)entity).getEntityId());
                }
            }
            if (INSTANCE.getAlwaysBehind()) {
                float distance = AntiBot.INSTANCE.getMc().thePlayer.getDistanceToEntity(entity);
                Vec3 vec3 = MathExtensionsKt.getCenter(PlayerExtensionKt.getHitBox(entity));
                EntityPlayerSP entityPlayerSP = AntiBot.INSTANCE.getMc().thePlayer;
                Intrinsics.checkNotNullExpressionValue(entityPlayerSP, "thePlayer");
                float rotationToEntity = Rotation.fixedSensitivity$default(RotationUtils.INSTANCE.toRotation(vec3, false, entityPlayerSP), 0.0f, 1, null).getYaw();
                float angleDifferenceToEntity = Math.abs(RotationUtils.INSTANCE.angleDifference(rotationToEntity, RotationUtils.INSTANCE.getServerRotation().getYaw()));
                if (distance < INSTANCE.getAlwaysBehindRadius() && angleDifferenceToEntity > INSTANCE.getBehindRotDiffToIgnore()) {
                    ((Collection)alwaysBehindList).add(((EntityPlayer)entity).getEntityId());
                } else if (alwaysBehindList.contains(((EntityPlayer)entity).getEntityId())) {
                    ((Collection)alwaysBehindList).remove(((EntityPlayer)entity).getEntityId());
                }
            }
            if (INSTANCE.getInvalidSpeed()) {
                double deltaX = ((EntityPlayer)entity).posX - ((EntityPlayer)entity).prevPosX;
                double deltaZ = ((EntityPlayer)entity).posZ - ((EntityPlayer)entity).prevPosZ;
                double speed = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
                boolean bl = 0.45 <= speed ? speed <= 0.46 : false;
                if (!(!bl || ((EntityPlayer)entity).isSprinting() && PlayerExtensionKt.isMoving((EntityLivingBase)entity) && ((EntityPlayer)entity).getActivePotionEffect(Potion.moveSpeed) != null)) {
                    ((Collection)invalidSpeedList).add(((EntityPlayer)entity).getEntityId());
                }
            }
        }
        if (packet instanceof S0BPacketAnimation && (entity = AntiBot.INSTANCE.getMc().theWorld.getEntityByID(((S0BPacketAnimation)packet).getEntityID())) != null && entity instanceof EntityLivingBase && ((S0BPacketAnimation)packet).getAnimationType() == 0 && !swingList.contains(((EntityLivingBase)entity).getEntityId())) {
            ((Collection)swingList).add(((EntityLivingBase)entity).getEntityId());
        }
        if (packet instanceof S20PacketEntityProperties) {
            ((Collection)propertiesList).add(((S20PacketEntityProperties)packet).getEntityId());
        }
        if (packet instanceof S13PacketDestroyEntities) {
            for (int entityID : ((S13PacketDestroyEntities)packet).getEntityIDs()) {
                Integer n = entityID;
                ((Collection)groundList).remove(n);
                n = entityID;
                ((Collection)airList).remove(n);
                n = entityID;
                invalidGroundList.remove(n);
                n = entityID;
                ((Collection)swingList).remove(n);
                n = entityID;
                ((Collection)invisibleList).remove(n);
                n = entityID;
                ((Collection)notAlwaysInRadiusList).remove(n);
                n = entityID;
                ((Collection)propertiesList).remove(n);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onAttack$lambda$13(AttackEvent e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        Entity entity = e2.getTargetEntity();
        if (entity != null && entity instanceof EntityLivingBase && !hitList.contains(((EntityLivingBase)entity).getEntityId())) {
            ((Collection)hitList).add(((EntityLivingBase)entity).getEntityId());
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$14(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        INSTANCE.clearAll();
        return Unit.INSTANCE;
    }

    static {
        boolean always$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AntiBot.class, "tab", "getTab()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "tabMode", "getTabMode()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "entityID", "getEntityID()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "invalidUUID", "getInvalidUUID()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "color", "getColor()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "livingTime", "getLivingTime()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "livingTimeTicks", "getLivingTimeTicks()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "capabilities", "getCapabilities()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "ground", "getGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "air", "getAir()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "invalidGround", "getInvalidGround()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "invalidSpeed", "getInvalidSpeed()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "swing", "getSwing()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "health", "getHealth()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "derp", "getDerp()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "wasInvisible", "getWasInvisible()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "armor", "getArmor()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "ping", "getPing()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "needHit", "getNeedHit()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "duplicateInWorld", "getDuplicateInWorld()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "duplicateInTab", "getDuplicateInTab()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "duplicateProfile", "getDuplicateProfile()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "properties", "getProperties()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "alwaysInRadius", "getAlwaysInRadius()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "alwaysRadius", "getAlwaysRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "alwaysRadiusTick", "getAlwaysRadiusTick()I", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "alwaysBehind", "getAlwaysBehind()Z", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "alwaysBehindRadius", "getAlwaysBehindRadius()F", 0)), Reflection.property1(new PropertyReference1Impl(AntiBot.class, "behindRotDiffToIgnore", "getBehindRotDiffToIgnore()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AntiBot();
        tab$delegate = Configurable.boolean$default(INSTANCE, "Tab", true, null, 4, null);
        object = new String[]{"Equals", "Contains"};
        tabMode$delegate = INSTANCE.choices("TabMode", (String[])object, "Contains", AntiBot::tabMode_delegate$lambda$0);
        entityID$delegate = Configurable.boolean$default(INSTANCE, "EntityID", true, null, 4, null);
        invalidUUID$delegate = Configurable.boolean$default(INSTANCE, "InvalidUUID", true, null, 4, null);
        color$delegate = Configurable.boolean$default(INSTANCE, "Color", false, null, 4, null);
        livingTime$delegate = Configurable.boolean$default(INSTANCE, "LivingTime", false, null, 4, null);
        livingTimeTicks$delegate = Configurable.int$default(INSTANCE, "LivingTimeTicks", 40, new IntRange(1, 200), null, AntiBot::livingTimeTicks_delegate$lambda$1, 8, null);
        capabilities$delegate = Configurable.boolean$default(INSTANCE, "Capabilities", true, null, 4, null);
        ground$delegate = Configurable.boolean$default(INSTANCE, "Ground", true, null, 4, null);
        air$delegate = Configurable.boolean$default(INSTANCE, "Air", false, null, 4, null);
        invalidGround$delegate = Configurable.boolean$default(INSTANCE, "InvalidGround", true, null, 4, null);
        invalidSpeed$delegate = Configurable.boolean$default(INSTANCE, "InvalidSpeed", false, null, 4, null);
        swing$delegate = Configurable.boolean$default(INSTANCE, "Swing", false, null, 4, null);
        health$delegate = Configurable.boolean$default(INSTANCE, "Health", false, null, 4, null);
        derp$delegate = Configurable.boolean$default(INSTANCE, "Derp", true, null, 4, null);
        wasInvisible$delegate = Configurable.boolean$default(INSTANCE, "WasInvisible", false, null, 4, null);
        armor$delegate = Configurable.boolean$default(INSTANCE, "Armor", false, null, 4, null);
        ping$delegate = Configurable.boolean$default(INSTANCE, "Ping", false, null, 4, null);
        needHit$delegate = Configurable.boolean$default(INSTANCE, "NeedHit", false, null, 4, null);
        duplicateInWorld$delegate = Configurable.boolean$default(INSTANCE, "DuplicateInWorld", false, null, 4, null);
        duplicateInTab$delegate = Configurable.boolean$default(INSTANCE, "DuplicateInTab", false, null, 4, null);
        duplicateProfile$delegate = Configurable.boolean$default(INSTANCE, "DuplicateProfile", false, null, 4, null);
        properties$delegate = Configurable.boolean$default(INSTANCE, "Properties", false, null, 4, null);
        alwaysInRadius$delegate = Configurable.boolean$default(INSTANCE, "AlwaysInRadius", false, null, 4, null);
        alwaysRadius$delegate = Configurable.float$default(INSTANCE, "AlwaysInRadiusBlocks", 20.0f, RangesKt.rangeTo(3.0f, 30.0f), null, AntiBot::alwaysRadius_delegate$lambda$2, 8, null);
        alwaysRadiusTick$delegate = Configurable.int$default(INSTANCE, "AlwaysInRadiusTick", 50, new IntRange(1, 100), null, AntiBot::alwaysRadiusTick_delegate$lambda$3, 8, null);
        alwaysBehind$delegate = Configurable.boolean$default(INSTANCE, "AlwaysBehind", false, null, 4, null);
        alwaysBehindRadius$delegate = Configurable.float$default(INSTANCE, "AlwaysBehindInRadiusBlocks", 10.0f, RangesKt.rangeTo(3.0f, 30.0f), null, AntiBot::alwaysBehindRadius_delegate$lambda$4, 8, null);
        behindRotDiffToIgnore$delegate = Configurable.float$default(INSTANCE, "BehindRotationDiffToIgnore", 90.0f, RangesKt.rangeTo(1.0f, 180.0f), null, AntiBot::behindRotDiffToIgnore_delegate$lambda$5, 8, null);
        groundList = new LinkedHashSet();
        airList = new LinkedHashSet();
        invalidGroundList = new LinkedHashMap();
        invalidSpeedList = new LinkedHashSet();
        swingList = new LinkedHashSet();
        invisibleList = new ArrayList();
        propertiesList = new LinkedHashSet();
        hitList = new LinkedHashSet();
        notAlwaysInRadiusList = new LinkedHashSet();
        alwaysBehindList = new LinkedHashSet();
        worldPlayerNames = new LinkedHashSet();
        worldDuplicateNames = new LinkedHashSet();
        tabPlayerNames = new LinkedHashSet();
        tabDuplicateNames = new LinkedHashSet();
        entityTickMap = new LinkedHashMap();
        botList = new LinkedHashSet();
        object = INSTANCE;
        boolean bl = true;
        Function1<Event, Unit> action$iv = AntiBot::onUpdate$lambda$11;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = AntiBot::onPacket$lambda$12;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = AntiBot::onAttack$lambda$13;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        always$iv = true;
        action$iv = AntiBot::onWorld$lambda$14;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

