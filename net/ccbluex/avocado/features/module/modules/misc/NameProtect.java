/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntRangeValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.PacketEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.FriendsConfig;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S40PacketDisconnect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u000202H\u0016J\b\u00108\u001a\u000202H\u0002J\u000e\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000eJ\u0010\u0010;\u001a\u0002022\u0006\u0010<\u001a\u00020*H\u0002J\u0010\u0010=\u001a\u0002022\u0006\u0010<\u001a\u00020*H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R&\u0010(\u001a\u001a\u0012\u0004\u0012\u00020*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001a0+0)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u00104\u001a\u000202\u00a2\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106\u00a8\u0006>"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/NameProtect;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "allPlayers", "", "getAllPlayers", "()Z", "allPlayers$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "skinProtect", "getSkinProtect", "skinProtect$delegate", "fakeName", "", "getFakeName", "()Ljava/lang/String;", "fakeName$delegate", "Lnet/ccbluex/avocado/config/TextValue;", "randomNames", "getRandomNames", "randomNames$delegate", "randomNameLength", "getRandomNameLength", "randomNameLength$delegate", "<set-?>", "", "nameLength", "getNameLength", "()I", "setNameLength", "(I)V", "nameLength$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "nameLengthRange", "Lkotlin/ranges/IntRange;", "getNameLengthRange", "()Lkotlin/ranges/IntRange;", "nameLengthRange$delegate", "Lnet/ccbluex/avocado/config/IntRangeValue;", "playerRandomNames", "", "Ljava/util/UUID;", "Lkotlin/Pair;", "characters", "", "", "savedName", "savedLength", "onEnable", "", "onDisable", "onPacket", "getOnPacket", "()Lkotlin/Unit;", "Lkotlin/Unit;", "generateRandomNames", "handleTextMessage", "text", "handleNewPlayer", "playerUUID", "handlePlayerLeave", "Avocado"})
@SourceDebugExtension(value={"SMAP\nNameProtect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NameProtect.kt\nnet/ccbluex/avocado/features/module/modules/misc/NameProtect\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,185:1\n381#2,7:186\n22#3,7:193\n*S KotlinDebug\n*F\n+ 1 NameProtect.kt\nnet/ccbluex/avocado/features/module/modules/misc/NameProtect\n*L\n142#1:186,7\n64#1:193,7\n*E\n"})
public final class NameProtect
extends Module {
    @NotNull
    public static final NameProtect INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue allPlayers$delegate;
    @NotNull
    private static final BoolValue skinProtect$delegate;
    @NotNull
    private static final TextValue fakeName$delegate;
    @NotNull
    private static final BoolValue randomNames$delegate;
    @NotNull
    private static final BoolValue randomNameLength$delegate;
    @NotNull
    private static final IntValue nameLength$delegate;
    @NotNull
    private static final IntRangeValue nameLengthRange$delegate;
    @NotNull
    private static final Map<UUID, Pair<String, Integer>> playerRandomNames;
    @NotNull
    private static final List<Object> characters;
    private static int savedName;
    @Nullable
    private static IntRange savedLength;
    @NotNull
    private static final Unit onPacket;

    private NameProtect() {
        super("NameProtect", Category.MISC, 0, false, null, null, true, false, false, false, 828, null);
    }

    public final boolean getAllPlayers() {
        return (Boolean)allPlayers$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    public final boolean getSkinProtect() {
        return (Boolean)skinProtect$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final String getFakeName() {
        return (String)fakeName$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final boolean getRandomNames() {
        return (Boolean)randomNames$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getRandomNameLength() {
        return (Boolean)randomNameLength$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final int getNameLength() {
        return ((Number)nameLength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).intValue();
    }

    private final void setNameLength(int n) {
        nameLength$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[5], n);
    }

    private final IntRange getNameLengthRange() {
        return (IntRange)nameLengthRange$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6]);
    }

    @Override
    public void onEnable() {
        if (!this.getAllPlayers()) {
            return;
        }
        this.generateRandomNames();
        if (this.getRandomNames()) {
            savedName = this.getNameLength();
        }
        if (this.getRandomNameLength()) {
            savedLength = this.getNameLengthRange();
        }
    }

    @Override
    public void onDisable() {
        playerRandomNames.clear();
    }

    @NotNull
    public final Unit getOnPacket() {
        return onPacket;
    }

    private final void generateRandomNames() {
        UUID playerUUID;
        playerRandomNames.clear();
        if (this.getRandomNames()) {
            for (NetworkPlayerInfo playerInfo : this.getMc().getNetHandler().getPlayerInfoMap()) {
                playerUUID = playerInfo.getGameProfile().getId();
                String randomizeName = CollectionsKt.joinToString$default(new IntRange(1, this.getNameLength()), "", null, null, 0, null, NameProtect::generateRandomNames$lambda$5, 30, null);
                playerRandomNames.put(playerUUID, TuplesKt.to(randomizeName, this.getNameLength()));
            }
        }
        if (this.getRandomNameLength()) {
            for (NetworkPlayerInfo playerInfo : this.getMc().getNetHandler().getPlayerInfoMap()) {
                playerUUID = playerInfo.getGameProfile().getId();
                int randomLength = RangesKt.random(this.getNameLengthRange(), (Random)Random.Default);
                String randomizeName = CollectionsKt.joinToString$default(new IntRange(1, randomLength), "", null, null, 0, null, NameProtect::generateRandomNames$lambda$6, 30, null);
                playerRandomNames.put(playerUUID, TuplesKt.to(randomizeName, randomLength));
            }
        }
    }

    @NotNull
    public final String handleTextMessage(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return text;
        }
        EntityPlayerSP p = entityPlayerSP;
        if (StringsKt.contains$default((CharSequence)text, "\u00a78[\u00a79\u00a7lAvocado\u00a78] \u00a73", false, 2, null)) {
            return text;
        }
        String newText = text;
        for (FriendsConfig.Friend friend : FileManager.INSTANCE.getFriendsConfig().getFriends()) {
            newText = StringsKt.replace$default(newText, friend.getPlayerName(), ColorUtils.INSTANCE.translateAlternateColorCodes(friend.getAlias()) + "\u00a7f", false, 4, null);
        }
        if (!this.getState()) {
            return newText;
        }
        String string = p.getName();
        Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
        newText = StringsKt.replace$default(newText, string, ColorUtils.INSTANCE.translateAlternateColorCodes(this.getFakeName()) + "\u00a7f", false, 4, null);
        for (NetworkPlayerInfo playerInfo : this.getMc().getNetHandler().getPlayerInfoMap()) {
            UUID playerUUID = playerInfo.getGameProfile().getId();
            if (!this.getAllPlayers()) continue;
            if (this.getRandomNames()) {
                Pair<String, Integer> pair;
                Map<UUID, Pair<String, Integer>> $this$getOrPut$iv = playerRandomNames;
                boolean $i$f$getOrPut = false;
                Pair<String, Integer> value$iv = $this$getOrPut$iv.get(playerUUID);
                if (value$iv == null) {
                    boolean bl = false;
                    String randomizeName = CollectionsKt.joinToString$default(new IntRange(1, INSTANCE.getNameLength()), "", null, null, 0, null, NameProtect::handleTextMessage$lambda$8$lambda$7, 30, null);
                    Pair<String, Integer> answer$iv = TuplesKt.to(randomizeName, INSTANCE.getNameLength());
                    $this$getOrPut$iv.put(playerUUID, answer$iv);
                    pair = answer$iv;
                } else {
                    pair = value$iv;
                }
                String protectedUsername = pair.component1();
                String string2 = playerInfo.getGameProfile().getName();
                Intrinsics.checkNotNullExpressionValue(string2, "getName(...)");
                String escapedName = Regex.Companion.escape(string2);
                CharSequence charSequence = newText;
                newText = new Regex(escapedName).replace(charSequence, protectedUsername);
                if (savedName == this.getNameLength() && Intrinsics.areEqual(savedLength, this.getNameLengthRange())) continue;
                this.generateRandomNames();
                savedName = this.getNameLength();
                savedLength = this.getNameLengthRange();
                continue;
            }
            String string3 = playerInfo.getGameProfile().getName();
            Intrinsics.checkNotNullExpressionValue(string3, "getName(...)");
            newText = StringsKt.replace$default(newText, string3, "Protected User", false, 4, null);
        }
        return newText;
    }

    private final void handleNewPlayer(UUID playerUUID) {
        if (this.getAllPlayers() && this.getRandomNames()) {
            int length = this.getRandomNameLength() ? RangesKt.random(this.getNameLengthRange(), (Random)Random.Default) : this.getNameLength();
            String randomizeName = CollectionsKt.joinToString$default(new IntRange(1, length), "", null, null, 0, null, NameProtect::handleNewPlayer$lambda$9, 30, null);
            playerRandomNames.put(playerUUID, TuplesKt.to(randomizeName, length));
        }
    }

    private final void handlePlayerLeave(UUID playerUUID) {
        playerRandomNames.remove(playerUUID);
    }

    private static final boolean randomNames_delegate$lambda$0() {
        return INSTANCE.getAllPlayers();
    }

    private static final boolean randomNameLength_delegate$lambda$1() {
        return INSTANCE.getAllPlayers() && INSTANCE.getRandomNames();
    }

    private static final boolean nameLength_delegate$lambda$2() {
        return INSTANCE.getRandomNames() && INSTANCE.getAllPlayers() && !INSTANCE.getRandomNameLength();
    }

    private static final boolean nameLengthRange_delegate$lambda$3() {
        return INSTANCE.getAllPlayers() && INSTANCE.getRandomNames() && INSTANCE.getRandomNameLength();
    }

    private static final Unit onPacket$lambda$4(PacketEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Packet<?> packet = event2.getPacket();
        if (NameProtect.INSTANCE.getMc().thePlayer == null || NameProtect.INSTANCE.getMc().theWorld == null) {
            return Unit.INSTANCE;
        }
        if (packet instanceof S01PacketJoinGame) {
            for (NetworkPlayerInfo playerInfo : INSTANCE.getMc().getNetHandler().getPlayerInfoMap()) {
                UUID uUID = playerInfo.getGameProfile().getId();
                Intrinsics.checkNotNullExpressionValue(uUID, "getId(...)");
                INSTANCE.handleNewPlayer(uUID);
            }
        }
        if (packet instanceof S40PacketDisconnect) {
            for (NetworkPlayerInfo playerInfo : INSTANCE.getMc().getNetHandler().getPlayerInfoMap()) {
                UUID uUID = playerInfo.getGameProfile().getId();
                Intrinsics.checkNotNullExpressionValue(uUID, "getId(...)");
                INSTANCE.handlePlayerLeave(uUID);
            }
        }
        return Unit.INSTANCE;
    }

    private static final CharSequence generateRandomNames$lambda$5(int it) {
        return CollectionsKt.random((Collection)characters, Random.Default).toString();
    }

    private static final CharSequence generateRandomNames$lambda$6(int it) {
        return CollectionsKt.random((Collection)characters, Random.Default).toString();
    }

    private static final CharSequence handleTextMessage$lambda$8$lambda$7(int it) {
        return CollectionsKt.random((Collection)characters, Random.Default).toString();
    }

    private static final CharSequence handleNewPlayer$lambda$9(int it) {
        return CollectionsKt.random((Collection)characters, Random.Default).toString();
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(NameProtect.class, "allPlayers", "getAllPlayers()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameProtect.class, "skinProtect", "getSkinProtect()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameProtect.class, "fakeName", "getFakeName()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(NameProtect.class, "randomNames", "getRandomNames()Z", 0)), Reflection.property1(new PropertyReference1Impl(NameProtect.class, "randomNameLength", "getRandomNameLength()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(NameProtect.class, "nameLength", "getNameLength()I", 0)), Reflection.property1(new PropertyReference1Impl(NameProtect.class, "nameLengthRange", "getNameLengthRange()Lkotlin/ranges/IntRange;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new NameProtect();
        allPlayers$delegate = Configurable.boolean$default(INSTANCE, "AllPlayers", false, null, 4, null);
        skinProtect$delegate = Configurable.boolean$default(INSTANCE, "SkinProtect", true, null, 4, null);
        fakeName$delegate = Configurable.text$default(INSTANCE, "FakeName", "&cMe", null, 4, null);
        randomNames$delegate = INSTANCE.boolean("RandomNames", false, NameProtect::randomNames_delegate$lambda$0);
        randomNameLength$delegate = INSTANCE.boolean("RandomNameLength", false, NameProtect::randomNameLength_delegate$lambda$1);
        nameLength$delegate = Configurable.int$default(INSTANCE, "NameLength", 6, new IntRange(6, 16), null, NameProtect::nameLength_delegate$lambda$2, 8, null);
        nameLengthRange$delegate = Configurable.intRange$default(INSTANCE, "NameLengthRange", new IntRange(6, 14), new IntRange(6, 16), null, NameProtect::nameLengthRange_delegate$lambda$3, 8, null);
        playerRandomNames = new LinkedHashMap();
        characters = CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.plus((Iterable)new CharRange('a', 'z'), (Iterable)new CharRange('0', '9')), (Iterable)new CharRange('A', 'Z')), "_");
        savedName = -1;
        object = INSTANCE;
        Function1<PacketEvent, Unit> action$iv = NameProtect::onPacket$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(PacketEvent.class, new EventHook<PacketEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onPacket = Unit.INSTANCE;
    }
}

