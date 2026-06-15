/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.event.WorldEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010.\u001a\u00020\u0005R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010+R\u000e\u0010,\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010+R\u0013\u0010/\u001a\u000200\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0013\u00104\u001a\u000200\u00a2\u0006\n\n\u0002\u00103\u001a\u0004\b5\u00102\u00a8\u00066"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/GameDetector;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "gameMode", "", "getGameMode", "()Z", "gameMode$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "capabilities", "getCapabilities", "capabilities$delegate", "tabList", "getTabList", "tabList$delegate", "teams", "getTeams", "teams$delegate", "invisibility", "getInvisibility", "invisibility$delegate", "compass", "getCompass", "compass$delegate", "checkAllSlots", "getCheckAllSlots", "checkAllSlots$delegate", "slot", "", "getSlot", "()I", "slot$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "entity", "getEntity", "entity$delegate", "scoreboard", "getScoreboard", "scoreboard$delegate", "WHITELISTED_SUBSTRINGS", "", "", "[Ljava/lang/String;", "isPlaying", "LOBBY_SUBSTRINGS", "isInGame", "onUpdate", "", "getOnUpdate", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onWorld", "getOnWorld", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGameDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GameDetector.kt\nnet/ccbluex/avocado/features/module/modules/misc/GameDetector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,121:1\n1755#2,3:122\n1755#2,3:125\n22#3,7:128\n22#3,7:135\n*S KotlinDebug\n*F\n+ 1 GameDetector.kt\nnet/ccbluex/avocado/features/module/modules/misc/GameDetector\n*L\n93#1:122,3\n96#1:125,3\n53#1:128,7\n116#1:135,7\n*E\n"})
public final class GameDetector
extends Module {
    @NotNull
    public static final GameDetector INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue gameMode$delegate;
    @NotNull
    private static final BoolValue capabilities$delegate;
    @NotNull
    private static final BoolValue tabList$delegate;
    @NotNull
    private static final BoolValue teams$delegate;
    @NotNull
    private static final BoolValue invisibility$delegate;
    @NotNull
    private static final BoolValue compass$delegate;
    @NotNull
    private static final BoolValue checkAllSlots$delegate;
    @NotNull
    private static final IntValue slot$delegate;
    @NotNull
    private static final BoolValue entity$delegate;
    @NotNull
    private static final BoolValue scoreboard$delegate;
    @NotNull
    private static final String[] WHITELISTED_SUBSTRINGS;
    private static boolean isPlaying;
    @NotNull
    private static final String[] LOBBY_SUBSTRINGS;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onWorld;

    private GameDetector() {
        super("GameDetector", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getGameMode() {
        return (Boolean)gameMode$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getCapabilities() {
        return (Boolean)capabilities$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getTabList() {
        return (Boolean)tabList$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getTeams() {
        return (Boolean)teams$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    private final boolean getInvisibility() {
        return (Boolean)invisibility$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final boolean getCompass() {
        return (Boolean)compass$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final boolean getCheckAllSlots() {
        return (Boolean)checkAllSlots$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[6]);
    }

    private final int getSlot() {
        return ((Number)slot$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[7])).intValue();
    }

    private final boolean getEntity() {
        return (Boolean)entity$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final boolean getScoreboard() {
        return (Boolean)scoreboard$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[9]);
    }

    public final boolean isInGame() {
        return !this.getState() || isPlaying;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnWorld() {
        return onWorld;
    }

    private static final boolean checkAllSlots_delegate$lambda$0() {
        return INSTANCE.getCompass();
    }

    private static final boolean slot_delegate$lambda$1() {
        return INSTANCE.getCompass() && !INSTANCE.getCheckAllSlots();
    }

    private static final Unit onUpdate$lambda$4(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        isPlaying = false;
        EntityPlayerSP entityPlayerSP = GameDetector.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        WorldClient worldClient = GameDetector.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient theWorld = worldClient;
        NetHandlerPlayClient netHandlerPlayClient = INSTANCE.getMc().getNetHandler();
        if (netHandlerPlayClient == null) {
            return Unit.INSTANCE;
        }
        NetHandlerPlayClient netHandler = netHandlerPlayClient;
        PlayerCapabilities capabilities = thePlayer.capabilities;
        int slots = INSTANCE.getSlot() - 1;
        ItemStack itemSlot = GameDetector.INSTANCE.getMc().thePlayer.inventory.getStackInSlot(slots);
        if (INSTANCE.getGameMode() && !GameDetector.INSTANCE.getMc().playerController.gameIsSurvivalOrAdventure()) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getCapabilities() && (!capabilities.allowEdit || capabilities.allowFlying || capabilities.isFlying || capabilities.disableDamage)) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getTabList() && netHandler.getPlayerInfoMap().size() <= 1) {
            return Unit.INSTANCE;
        }
        if (INSTANCE.getTeams()) {
            Team team = thePlayer.getTeam();
            boolean bl = team != null ? !team.getAllowFriendlyFire() : false;
            if (bl && theWorld.getScoreboard().getTeams().size() == 1) {
                return Unit.INSTANCE;
            }
        }
        if (INSTANCE.getInvisibility()) {
            PotionEffect potionEffect = thePlayer.getActivePotionEffect(Potion.invisibility);
            boolean bl = potionEffect != null ? potionEffect.getIsPotionDurationMax() : false;
            if (bl) {
                return Unit.INSTANCE;
            }
        }
        if (INSTANCE.getCompass()) {
            if (INSTANCE.getCheckAllSlots() && GameDetector.INSTANCE.getMc().thePlayer.inventory.hasItemStack(new ItemStack(Items.compass))) {
                return Unit.INSTANCE;
            }
            if (!INSTANCE.getCheckAllSlots()) {
                ItemStack itemStack = itemSlot;
                if (Intrinsics.areEqual(itemStack != null ? itemStack.getItem() : null, Items.compass)) {
                    return Unit.INSTANCE;
                }
            }
        }
        if (INSTANCE.getScoreboard()) {
            boolean bl;
            block27: {
                Object it2;
                boolean bl2;
                boolean $i$f$any;
                Iterable $this$any$iv;
                block26: {
                    ScoreObjective scoreObjective = theWorld.getScoreboard().getObjectiveInDisplaySlot(1);
                    if (StringUtils.INSTANCE.contains(scoreObjective != null ? scoreObjective.getDisplayName() : null, LOBBY_SUBSTRINGS)) {
                        return Unit.INSTANCE;
                    }
                    Collection<String> collection = theWorld.getScoreboard().getObjectiveNames();
                    Intrinsics.checkNotNullExpressionValue(collection, "getObjectiveNames(...)");
                    $this$any$iv = collection;
                    $i$f$any = false;
                    if (((Collection)$this$any$iv).isEmpty()) {
                        bl2 = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            it2 = (String)element$iv;
                            boolean bl3 = false;
                            if (!StringUtils.INSTANCE.contains((String)it2, LOBBY_SUBSTRINGS)) continue;
                            bl2 = true;
                            break block26;
                        }
                        bl2 = false;
                    }
                }
                if (bl2) {
                    return Unit.INSTANCE;
                }
                Collection<ScorePlayerTeam> collection = theWorld.getScoreboard().getTeams();
                Intrinsics.checkNotNullExpressionValue(collection, "getTeams(...)");
                $this$any$iv = collection;
                $i$f$any = false;
                if (((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        it2 = (ScorePlayerTeam)element$iv;
                        boolean bl4 = false;
                        if (!StringUtils.INSTANCE.contains(((ScorePlayerTeam)it2).getColorPrefix(), LOBBY_SUBSTRINGS)) continue;
                        bl = true;
                        break block27;
                    }
                    bl = false;
                }
            }
            if (bl) {
                return Unit.INSTANCE;
            }
        }
        if (INSTANCE.getEntity()) {
            for (Entity entity : theWorld.loadedEntityList) {
                if (!(entity instanceof IBossDisplayData) && !(entity instanceof EntityArmorStand)) continue;
                String string = entity.getCustomNameTag();
                if (string == null) continue;
                String name = string;
                if (StringUtils.INSTANCE.contains(name, WHITELISTED_SUBSTRINGS)) break;
                return Unit.INSTANCE;
            }
        }
        isPlaying = true;
        return Unit.INSTANCE;
    }

    private static final Unit onWorld$lambda$5(WorldEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        isPlaying = false;
        return Unit.INSTANCE;
    }

    static {
        byte priority$iv;
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(GameDetector.class, "gameMode", "getGameMode()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "capabilities", "getCapabilities()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "tabList", "getTabList()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "teams", "getTeams()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "invisibility", "getInvisibility()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "compass", "getCompass()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "checkAllSlots", "getCheckAllSlots()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "slot", "getSlot()I", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "entity", "getEntity()Z", 0)), Reflection.property1(new PropertyReference1Impl(GameDetector.class, "scoreboard", "getScoreboard()Z", 0))};
        $$delegatedProperties = object;
        INSTANCE = new GameDetector();
        gameMode$delegate = Configurable.boolean$default(INSTANCE, "GameModeCheck", true, null, 4, null);
        capabilities$delegate = Configurable.boolean$default(INSTANCE, "CapabilitiesCheck", true, null, 4, null);
        tabList$delegate = Configurable.boolean$default(INSTANCE, "TabListCheck", true, null, 4, null);
        teams$delegate = Configurable.boolean$default(INSTANCE, "TeamsCheck", true, null, 4, null);
        invisibility$delegate = Configurable.boolean$default(INSTANCE, "InvisibilityCheck", true, null, 4, null);
        compass$delegate = Configurable.boolean$default(INSTANCE, "CompassCheck", false, null, 4, null);
        checkAllSlots$delegate = INSTANCE.boolean("CheckAllSlots", true, GameDetector::checkAllSlots_delegate$lambda$0);
        slot$delegate = Configurable.int$default(INSTANCE, "Slot", 1, new IntRange(1, 9), null, GameDetector::slot_delegate$lambda$1, 8, null);
        entity$delegate = Configurable.boolean$default(INSTANCE, "EntityCheck", false, null, 4, null);
        scoreboard$delegate = Configurable.boolean$default(INSTANCE, "ScoreboardCheck", false, null, 4, null);
        object = new String[]{":", "Vazio!", "\u00a76\u00a7lRumble Box", "\u00a75\u00a7lDivine Drop"};
        WHITELISTED_SUBSTRINGS = object;
        object = new String[]{"lobby", "hub", "waiting", "loading", "starting"};
        LOBBY_SUBSTRINGS = object;
        object = INSTANCE;
        boolean bl = true;
        Function1<Event, Unit> action$iv = GameDetector::onUpdate$lambda$4;
        boolean always$iv = false;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = GameDetector::onWorld$lambda$5;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(WorldEvent.class, new EventHook<UpdateEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onWorld = Unit.INSTANCE;
    }
}

