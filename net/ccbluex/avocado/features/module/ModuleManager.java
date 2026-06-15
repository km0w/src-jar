/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Predicate;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.KeyEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.command.CommandManager;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleCommand;
import net.ccbluex.avocado.features.module.ModuleManagerKt;
import net.ccbluex.avocado.features.module.modules.combat.Aimbot;
import net.ccbluex.avocado.features.module.modules.combat.AugsVelocity;
import net.ccbluex.avocado.features.module.modules.combat.AutoArmor;
import net.ccbluex.avocado.features.module.modules.combat.AutoBow;
import net.ccbluex.avocado.features.module.modules.combat.AutoClicker;
import net.ccbluex.avocado.features.module.modules.combat.AutoLeave;
import net.ccbluex.avocado.features.module.modules.combat.AutoPot;
import net.ccbluex.avocado.features.module.modules.combat.AutoProjectile;
import net.ccbluex.avocado.features.module.modules.combat.AutoRod;
import net.ccbluex.avocado.features.module.modules.combat.AutoSoup;
import net.ccbluex.avocado.features.module.modules.combat.AutoWeapon;
import net.ccbluex.avocado.features.module.modules.combat.AvocadoKillAura;
import net.ccbluex.avocado.features.module.modules.combat.Backtrack;
import net.ccbluex.avocado.features.module.modules.combat.Criticals;
import net.ccbluex.avocado.features.module.modules.combat.FakeLag;
import net.ccbluex.avocado.features.module.modules.combat.FastBow;
import net.ccbluex.avocado.features.module.modules.combat.ForwardTrack;
import net.ccbluex.avocado.features.module.modules.combat.HitBox;
import net.ccbluex.avocado.features.module.modules.combat.Ignite;
import net.ccbluex.avocado.features.module.modules.combat.KeepSprint;
import net.ccbluex.avocado.features.module.modules.combat.KillAura;
import net.ccbluex.avocado.features.module.modules.combat.LagRange;
import net.ccbluex.avocado.features.module.modules.combat.NoClickDelay;
import net.ccbluex.avocado.features.module.modules.combat.NoFriends;
import net.ccbluex.avocado.features.module.modules.combat.ProjectileAimbot;
import net.ccbluex.avocado.features.module.modules.combat.SuperKnockback;
import net.ccbluex.avocado.features.module.modules.combat.TNTBlock;
import net.ccbluex.avocado.features.module.modules.combat.TeleportHit;
import net.ccbluex.avocado.features.module.modules.combat.TickBase;
import net.ccbluex.avocado.features.module.modules.combat.TimerRange;
import net.ccbluex.avocado.features.module.modules.combat.Velocity;
import net.ccbluex.avocado.features.module.modules.exploit.AbortBreaking;
import net.ccbluex.avocado.features.module.modules.exploit.AntiExploit;
import net.ccbluex.avocado.features.module.modules.exploit.AntiHunger;
import net.ccbluex.avocado.features.module.modules.exploit.BedGodMode;
import net.ccbluex.avocado.features.module.modules.exploit.Clip;
import net.ccbluex.avocado.features.module.modules.exploit.ConsoleSpammer;
import net.ccbluex.avocado.features.module.modules.exploit.Damage;
import net.ccbluex.avocado.features.module.modules.exploit.Disabler;
import net.ccbluex.avocado.features.module.modules.exploit.ForceUnicodeChat;
import net.ccbluex.avocado.features.module.modules.exploit.Ghost;
import net.ccbluex.avocado.features.module.modules.exploit.GhostHand;
import net.ccbluex.avocado.features.module.modules.exploit.GodMode;
import net.ccbluex.avocado.features.module.modules.exploit.ItemTeleport;
import net.ccbluex.avocado.features.module.modules.exploit.KeepContainer;
import net.ccbluex.avocado.features.module.modules.exploit.Kick;
import net.ccbluex.avocado.features.module.modules.exploit.MoreCarry;
import net.ccbluex.avocado.features.module.modules.exploit.MultiActions;
import net.ccbluex.avocado.features.module.modules.exploit.NoPitchLimit;
import net.ccbluex.avocado.features.module.modules.exploit.Phase;
import net.ccbluex.avocado.features.module.modules.exploit.PingSpoof;
import net.ccbluex.avocado.features.module.modules.exploit.Plugins;
import net.ccbluex.avocado.features.module.modules.exploit.PortalMenu;
import net.ccbluex.avocado.features.module.modules.exploit.ServerCrasher;
import net.ccbluex.avocado.features.module.modules.exploit.Teleport;
import net.ccbluex.avocado.features.module.modules.exploit.VehicleOneHit;
import net.ccbluex.avocado.features.module.modules.fun.Derp;
import net.ccbluex.avocado.features.module.modules.fun.SkinDerp;
import net.ccbluex.avocado.features.module.modules.fun.SnakeGame;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.misc.AnticheatDetector;
import net.ccbluex.avocado.features.module.modules.misc.AtAllProvider;
import net.ccbluex.avocado.features.module.modules.misc.AutoAccount;
import net.ccbluex.avocado.features.module.modules.misc.AutoDisable;
import net.ccbluex.avocado.features.module.modules.misc.ClickRecorder;
import net.ccbluex.avocado.features.module.modules.misc.ComponentOnHover;
import net.ccbluex.avocado.features.module.modules.misc.FlagCheck;
import net.ccbluex.avocado.features.module.modules.misc.GameDetector;
import net.ccbluex.avocado.features.module.modules.misc.MidClick;
import net.ccbluex.avocado.features.module.modules.misc.NameProtect;
import net.ccbluex.avocado.features.module.modules.misc.NoRotateSet;
import net.ccbluex.avocado.features.module.modules.misc.NoSlotSet;
import net.ccbluex.avocado.features.module.modules.misc.Notifier;
import net.ccbluex.avocado.features.module.modules.misc.OverrideRaycast;
import net.ccbluex.avocado.features.module.modules.misc.PacketDebugger;
import net.ccbluex.avocado.features.module.modules.misc.ResourcePackSpoof;
import net.ccbluex.avocado.features.module.modules.misc.RotationRecorder;
import net.ccbluex.avocado.features.module.modules.misc.Spammer;
import net.ccbluex.avocado.features.module.modules.misc.Teams;
import net.ccbluex.avocado.features.module.modules.movement.AntiBounce;
import net.ccbluex.avocado.features.module.modules.movement.AntiVoid;
import net.ccbluex.avocado.features.module.modules.movement.AutoWalk;
import net.ccbluex.avocado.features.module.modules.movement.BufferSpeed;
import net.ccbluex.avocado.features.module.modules.movement.FastClimb;
import net.ccbluex.avocado.features.module.modules.movement.FastStairs;
import net.ccbluex.avocado.features.module.modules.movement.Fly;
import net.ccbluex.avocado.features.module.modules.movement.Freeze;
import net.ccbluex.avocado.features.module.modules.movement.GrimFly;
import net.ccbluex.avocado.features.module.modules.movement.HighJump;
import net.ccbluex.avocado.features.module.modules.movement.IceSpeed;
import net.ccbluex.avocado.features.module.modules.movement.InventoryMove;
import net.ccbluex.avocado.features.module.modules.movement.LiquidWalk;
import net.ccbluex.avocado.features.module.modules.movement.LongJump;
import net.ccbluex.avocado.features.module.modules.movement.NoClip;
import net.ccbluex.avocado.features.module.modules.movement.NoFluid;
import net.ccbluex.avocado.features.module.modules.movement.NoJumpDelay;
import net.ccbluex.avocado.features.module.modules.movement.NoSlow;
import net.ccbluex.avocado.features.module.modules.movement.NoWeb;
import net.ccbluex.avocado.features.module.modules.movement.Parkour;
import net.ccbluex.avocado.features.module.modules.movement.PerfectHorseJump;
import net.ccbluex.avocado.features.module.modules.movement.ReverseStep;
import net.ccbluex.avocado.features.module.modules.movement.SafeWalk;
import net.ccbluex.avocado.features.module.modules.movement.SlimeJump;
import net.ccbluex.avocado.features.module.modules.movement.Sneak;
import net.ccbluex.avocado.features.module.modules.movement.Speed;
import net.ccbluex.avocado.features.module.modules.movement.Sprint;
import net.ccbluex.avocado.features.module.modules.movement.Step;
import net.ccbluex.avocado.features.module.modules.movement.Strafe;
import net.ccbluex.avocado.features.module.modules.movement.StrafeFix;
import net.ccbluex.avocado.features.module.modules.movement.WallClimb;
import net.ccbluex.avocado.features.module.modules.player.AntiAFK;
import net.ccbluex.avocado.features.module.modules.player.AntiCactus;
import net.ccbluex.avocado.features.module.modules.player.AntiFireball;
import net.ccbluex.avocado.features.module.modules.player.AutoFish;
import net.ccbluex.avocado.features.module.modules.player.AutoPlay;
import net.ccbluex.avocado.features.module.modules.player.AutoRespawn;
import net.ccbluex.avocado.features.module.modules.player.AutoTool;
import net.ccbluex.avocado.features.module.modules.player.AvoidHazards;
import net.ccbluex.avocado.features.module.modules.player.Blink;
import net.ccbluex.avocado.features.module.modules.player.Eagle;
import net.ccbluex.avocado.features.module.modules.player.FastUse;
import net.ccbluex.avocado.features.module.modules.player.InventoryCleaner;
import net.ccbluex.avocado.features.module.modules.player.KeepAlive;
import net.ccbluex.avocado.features.module.modules.player.KeyPearl;
import net.ccbluex.avocado.features.module.modules.player.NoFall;
import net.ccbluex.avocado.features.module.modules.player.PotionSaver;
import net.ccbluex.avocado.features.module.modules.player.PotionSpoof;
import net.ccbluex.avocado.features.module.modules.player.Reach;
import net.ccbluex.avocado.features.module.modules.player.Refill;
import net.ccbluex.avocado.features.module.modules.player.Regen;
import net.ccbluex.avocado.features.module.modules.player.Zoot;
import net.ccbluex.avocado.features.module.modules.render.Ambience;
import net.ccbluex.avocado.features.module.modules.render.Animations;
import net.ccbluex.avocado.features.module.modules.render.AntiBlind;
import net.ccbluex.avocado.features.module.modules.render.AttackEffects;
import net.ccbluex.avocado.features.module.modules.render.BedPlates;
import net.ccbluex.avocado.features.module.modules.render.BedProtectionESP;
import net.ccbluex.avocado.features.module.modules.render.BlockESP;
import net.ccbluex.avocado.features.module.modules.render.BlockOverlay;
import net.ccbluex.avocado.features.module.modules.render.Breadcrumbs;
import net.ccbluex.avocado.features.module.modules.render.CameraClip;
import net.ccbluex.avocado.features.module.modules.render.CameraView;
import net.ccbluex.avocado.features.module.modules.render.Chams;
import net.ccbluex.avocado.features.module.modules.render.ChineseHat;
import net.ccbluex.avocado.features.module.modules.render.ClickGUI;
import net.ccbluex.avocado.features.module.modules.render.ESP;
import net.ccbluex.avocado.features.module.modules.render.FreeCam;
import net.ccbluex.avocado.features.module.modules.render.FreeLook;
import net.ccbluex.avocado.features.module.modules.render.Fullbright;
import net.ccbluex.avocado.features.module.modules.render.HUD;
import net.ccbluex.avocado.features.module.modules.render.ItemESP;
import net.ccbluex.avocado.features.module.modules.render.ItemPhysics;
import net.ccbluex.avocado.features.module.modules.render.JumpCircle;
import net.ccbluex.avocado.features.module.modules.render.KeepTabList;
import net.ccbluex.avocado.features.module.modules.render.NameTags;
import net.ccbluex.avocado.features.module.modules.render.NoBob;
import net.ccbluex.avocado.features.module.modules.render.NoFOV;
import net.ccbluex.avocado.features.module.modules.render.NoHurtCam;
import net.ccbluex.avocado.features.module.modules.render.NoSwing;
import net.ccbluex.avocado.features.module.modules.render.PointerESP;
import net.ccbluex.avocado.features.module.modules.render.Projectiles;
import net.ccbluex.avocado.features.module.modules.render.ProphuntESP;
import net.ccbluex.avocado.features.module.modules.render.RiseNameTags;
import net.ccbluex.avocado.features.module.modules.render.Rotations;
import net.ccbluex.avocado.features.module.modules.render.SilentHotbarModule;
import net.ccbluex.avocado.features.module.modules.render.StorageESP;
import net.ccbluex.avocado.features.module.modules.render.TNTESP;
import net.ccbluex.avocado.features.module.modules.render.TNTTimer;
import net.ccbluex.avocado.features.module.modules.render.Tracers;
import net.ccbluex.avocado.features.module.modules.render.TrueSight;
import net.ccbluex.avocado.features.module.modules.render.XRay;
import net.ccbluex.avocado.features.module.modules.world.AutoBreak;
import net.ccbluex.avocado.features.module.modules.world.BedDefender;
import net.ccbluex.avocado.features.module.modules.world.ChestAura;
import net.ccbluex.avocado.features.module.modules.world.ChestStealer;
import net.ccbluex.avocado.features.module.modules.world.CivBreak;
import net.ccbluex.avocado.features.module.modules.world.FastBreak;
import net.ccbluex.avocado.features.module.modules.world.FastPlace;
import net.ccbluex.avocado.features.module.modules.world.Fucker;
import net.ccbluex.avocado.features.module.modules.world.Liquids;
import net.ccbluex.avocado.features.module.modules.world.NoSlowBreak;
import net.ccbluex.avocado.features.module.modules.world.Nuker;
import net.ccbluex.avocado.features.module.modules.world.Timer;
import net.ccbluex.avocado.features.module.modules.world.scaffolds.Scaffold;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003J!\u0010\u0006\u001a\u00020\u00072\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000b\"\u00020\u0003H\u0007\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003J\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0000\u00a2\u0006\u0002\b\u000fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0012H\u0086\u0002J\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002J\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00030\u00030\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0012H\u0007J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0011\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0003H\u0096\u0003J\u0017\u0010\u001f\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096\u0001J\t\u0010!\u001a\u00020\u001dH\u0096\u0001J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#H\u0096\u0003R\u0010\u0010\u001a\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u001bR\u0012\u0010$\u001a\u00020%X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b&\u0010'\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/features/module/ModuleManager;", "Lnet/ccbluex/avocado/event/Listenable;", "", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "registerModules", "", "registerModule", "module", "modules", "", "([Lnet/ccbluex/avocado/features/module/Module;)V", "unregisterModule", "generateCommand", "generateCommand$Avocado", "get", "moduleClass", "Ljava/lang/Class;", "moduleName", "", "", "kotlin.jvm.PlatformType", "category", "Lnet/ccbluex/avocado/features/module/Category;", "getModule", "onKey", "Lkotlin/Unit;", "contains", "", "element", "containsAll", "elements", "isEmpty", "iterator", "", "size", "", "getSize", "()I", "Avocado"})
@SourceDebugExtension(value={"SMAP\nModuleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModuleManager.kt\nnet/ccbluex/avocado/features/module/ModuleManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,293:1\n13409#2,2:294\n1#3:296\n774#4:297\n865#4,2:298\n1863#4,2:300\n22#5,7:302\n*S KotlinDebug\n*F\n+ 1 ModuleManager.kt\nnet/ccbluex/avocado/features/module/ModuleManager\n*L\n242#1:294,2\n277#1:297\n277#1:298,2\n289#1:300,2\n288#1:302,7\n*E\n"})
public final class ModuleManager
implements Listenable,
Collection<Module>,
KMappedMarker {
    @NotNull
    public static final ModuleManager INSTANCE;
    private final /* synthetic */ TreeSet<Module> $$delegate_0;
    @NotNull
    private static final Unit onKey;

    private ModuleManager() {
        this.$$delegate_0 = ModuleManagerKt.access$getMODULE_REGISTRY$p();
    }

    public final void registerModules() {
        ClientUtils.INSTANCE.getLOGGER().info("[ModuleManager] Loading modules...");
        Module[] moduleArray = new Module[]{AbortBreaking.INSTANCE, Aimbot.INSTANCE, Ambience.INSTANCE, Animations.INSTANCE, AntiAFK.INSTANCE, AugsVelocity.INSTANCE, AntiBlind.INSTANCE, AntiBot.INSTANCE, AntiBounce.INSTANCE, AntiCactus.INSTANCE, AnticheatDetector.INSTANCE, AntiExploit.INSTANCE, AntiHunger.INSTANCE, AntiFireball.INSTANCE, AntiVoid.INSTANCE, AtAllProvider.INSTANCE, AttackEffects.INSTANCE, AutoAccount.INSTANCE, AutoArmor.INSTANCE, AutoBow.INSTANCE, AutoBreak.INSTANCE, AutoClicker.INSTANCE, AutoDisable.INSTANCE, AutoFish.INSTANCE, AutoProjectile.INSTANCE, AutoPlay.INSTANCE, AutoLeave.INSTANCE, AutoPot.INSTANCE, AutoRespawn.INSTANCE, AutoRod.INSTANCE, AutoSoup.INSTANCE, AutoTool.INSTANCE, AutoWalk.INSTANCE, AutoWeapon.INSTANCE, AvoidHazards.INSTANCE, Backtrack.INSTANCE, BedDefender.INSTANCE, BedGodMode.INSTANCE, BedPlates.INSTANCE, BedProtectionESP.INSTANCE, Blink.INSTANCE, BlockESP.INSTANCE, BlockOverlay.INSTANCE, PointerESP.INSTANCE, ProjectileAimbot.INSTANCE, Breadcrumbs.INSTANCE, BufferSpeed.INSTANCE, CameraClip.INSTANCE, CameraView.INSTANCE, Chams.INSTANCE, ChestAura.INSTANCE, ChestStealer.INSTANCE, CivBreak.INSTANCE, ClickGUI.INSTANCE, Clip.INSTANCE, ComponentOnHover.INSTANCE, ConsoleSpammer.INSTANCE, Criticals.INSTANCE, Damage.INSTANCE, Derp.INSTANCE, ESP.INSTANCE, Eagle.INSTANCE, FakeLag.INSTANCE, FastBow.INSTANCE, FastBreak.INSTANCE, FastClimb.INSTANCE, FastPlace.INSTANCE, FastStairs.INSTANCE, FastUse.INSTANCE, FlagCheck.INSTANCE, Fly.INSTANCE, ForceUnicodeChat.INSTANCE, FreeCam.INSTANCE, Freeze.INSTANCE, Fucker.INSTANCE, Fullbright.INSTANCE, GameDetector.INSTANCE, Ghost.INSTANCE, GhostHand.INSTANCE, GodMode.INSTANCE, HUD.INSTANCE, HighJump.INSTANCE, HitBox.INSTANCE, IceSpeed.INSTANCE, Ignite.INSTANCE, InventoryCleaner.INSTANCE, InventoryMove.INSTANCE, ItemESP.INSTANCE, ItemPhysics.INSTANCE, ItemTeleport.INSTANCE, JumpCircle.INSTANCE, KeepAlive.INSTANCE, KeepContainer.INSTANCE, KeepTabList.INSTANCE, KeyPearl.INSTANCE, Kick.INSTANCE, KillAura.INSTANCE, AvocadoKillAura.INSTANCE, LiquidWalk.INSTANCE, LagRange.INSTANCE, Liquids.INSTANCE, LongJump.INSTANCE, MidClick.INSTANCE, MoreCarry.INSTANCE, MultiActions.INSTANCE, NameProtect.INSTANCE, RiseNameTags.INSTANCE, NameTags.INSTANCE, NoBob.INSTANCE, NoClip.INSTANCE, NoFOV.INSTANCE, NoFall.INSTANCE, NoFluid.INSTANCE, NoClickDelay.INSTANCE, NoFriends.INSTANCE, NoHurtCam.INSTANCE, NoJumpDelay.INSTANCE, NoPitchLimit.INSTANCE, NoRotateSet.INSTANCE, NoSlotSet.INSTANCE, NoSlow.INSTANCE, NoSlowBreak.INSTANCE, NoSwing.INSTANCE, Notifier.INSTANCE, NoWeb.INSTANCE, Nuker.INSTANCE, GrimFly.INSTANCE, PacketDebugger.INSTANCE, Parkour.INSTANCE, PerfectHorseJump.INSTANCE, Phase.INSTANCE, PingSpoof.INSTANCE, Plugins.INSTANCE, PortalMenu.INSTANCE, PotionSaver.INSTANCE, PotionSpoof.INSTANCE, Projectiles.INSTANCE, ProphuntESP.INSTANCE, Reach.INSTANCE, Refill.INSTANCE, Regen.INSTANCE, ResourcePackSpoof.INSTANCE, ReverseStep.INSTANCE, Rotations.INSTANCE, SafeWalk.INSTANCE, Scaffold.INSTANCE, ServerCrasher.INSTANCE, SkinDerp.INSTANCE, SlimeJump.INSTANCE, Sneak.INSTANCE, Spammer.INSTANCE, Speed.INSTANCE, Sprint.INSTANCE, Step.INSTANCE, StorageESP.INSTANCE, Strafe.INSTANCE, StrafeFix.INSTANCE, SuperKnockback.INSTANCE, Teleport.INSTANCE, TeleportHit.INSTANCE, TNTBlock.INSTANCE, TNTESP.INSTANCE, TNTTimer.INSTANCE, Teams.INSTANCE, TimerRange.INSTANCE, Timer.INSTANCE, Tracers.INSTANCE, TrueSight.INSTANCE, VehicleOneHit.INSTANCE, Velocity.INSTANCE, WallClimb.INSTANCE, XRay.INSTANCE, Zoot.INSTANCE, KeepSprint.INSTANCE, Disabler.INSTANCE, OverrideRaycast.INSTANCE, TickBase.INSTANCE, RotationRecorder.INSTANCE, ForwardTrack.INSTANCE, FreeLook.INSTANCE, SilentHotbarModule.INSTANCE, ClickRecorder.INSTANCE, ChineseHat.INSTANCE, SnakeGame.INSTANCE};
        Module[] modules = moduleArray;
        this.registerModules(Arrays.copyOf(modules, modules.length));
        ClientUtils.INSTANCE.getLOGGER().info("[ModuleManager] Loaded " + modules.length + " modules.");
    }

    public final void registerModule(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        ((Collection)ModuleManagerKt.access$getMODULE_REGISTRY$p()).add(module);
        this.generateCommand$Avocado(module);
    }

    @SafeVarargs
    public final void registerModules(Module ... modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        Module[] $this$forEach$iv = modules;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            Module element$iv;
            Module p0 = element$iv = $this$forEach$iv[j];
            boolean $i$f$registerModules$stub_for_inlining = false;
            boolean bl = false;
            this.registerModule(p0);
        }
    }

    public final void unregisterModule(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        ModuleManagerKt.access$getMODULE_REGISTRY$p().remove(module);
        module.onUnregister();
    }

    public final void generateCommand$Avocado(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        List<Value<?>> values2 = module.getValues();
        if (values2.isEmpty()) {
            return;
        }
        CommandManager.INSTANCE.registerCommand(new ModuleCommand(module, (Collection)values2));
    }

    @Nullable
    public final Module get(@NotNull Class<? extends Module> moduleClass) {
        Object v0;
        block1: {
            Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
            Iterable iterable = ModuleManagerKt.access$getMODULE_REGISTRY$p();
            for (Object t : iterable) {
                Module it = (Module)t;
                boolean bl = false;
                if (!(it.getClass() == moduleClass)) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        return v0;
    }

    @Nullable
    public final Module get(@NotNull String moduleName) {
        Object v0;
        block1: {
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Iterable iterable = ModuleManagerKt.access$getMODULE_REGISTRY$p();
            for (Object t : iterable) {
                Module it = (Module)t;
                boolean bl = false;
                if (!StringsKt.equals(it.getName(), moduleName, true)) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        return v0;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<Module> get(@NotNull Category category) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)category, "category");
        Iterable $this$filter$iv = ModuleManagerKt.access$getMODULE_REGISTRY$p();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Module it = (Module)element$iv$iv;
            boolean bl = false;
            if (!(it.getCategory() == category)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    @Deprecated(message="Only for outdated scripts", replaceWith=@ReplaceWith(expression="get(moduleClass)", imports={}))
    @Nullable
    public final Module getModule(@NotNull Class<? extends Module> moduleClass) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        return this.get(moduleClass);
    }

    @Deprecated(message="Only for outdated scripts", replaceWith=@ReplaceWith(expression="get(moduleName)", imports={}))
    @Nullable
    public final Module getModule(@NotNull String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return this.get(moduleName);
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    public boolean contains(@NotNull Module element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.$$delegate_0.contains(element);
    }

    @Override
    public boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.$$delegate_0.containsAll(elements);
    }

    @Override
    public boolean isEmpty() {
        return this.$$delegate_0.isEmpty();
    }

    @Override
    @NotNull
    public Iterator<Module> iterator() {
        Iterator<Module> iterator2 = this.$$delegate_0.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        return iterator2;
    }

    public int getSize() {
        return this.$$delegate_0.size();
    }

    @Override
    public boolean add(Module element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection<? extends Module> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object element) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection<? extends Object> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection<? extends Object> elements) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeIf(Predicate<? super Module> p0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private static final Unit onKey$lambda$4(KeyEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Iterable $this$forEach$iv = ModuleManagerKt.access$getMODULE_REGISTRY$p();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Module it = (Module)element$iv;
            boolean bl = false;
            if (it.getKeyBind() != event2.getKey()) continue;
            it.toggle();
        }
        return Unit.INSTANCE;
    }

    @Override
    public <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return CollectionToArray.toArray(this, array);
    }

    @Override
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new ModuleManager();
        Listenable listenable = INSTANCE;
        Function1<KeyEvent, Unit> action$iv = ModuleManager::onKey$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(KeyEvent.class, new EventHook<KeyEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onKey = Unit.INSTANCE;
    }
}

