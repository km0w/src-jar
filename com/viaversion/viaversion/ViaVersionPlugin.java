/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.block.Block
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.TabCompleter
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion;

import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.bukkit.commands.BukkitCommandHandler;
import com.viaversion.viaversion.bukkit.listeners.JoinListener;
import com.viaversion.viaversion.bukkit.platform.BukkitViaAPI;
import com.viaversion.viaversion.bukkit.platform.BukkitViaConfig;
import com.viaversion.viaversion.bukkit.platform.BukkitViaInjector;
import com.viaversion.viaversion.bukkit.platform.BukkitViaLoader;
import com.viaversion.viaversion.bukkit.platform.BukkitViaTask;
import com.viaversion.viaversion.bukkit.platform.BukkitViaTaskTask;
import com.viaversion.viaversion.bukkit.platform.FoliaViaTask;
import com.viaversion.viaversion.bukkit.platform.PaperViaInjector;
import com.viaversion.viaversion.dump.PluginInfo;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.util.GsonUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={1.class})
public class ViaVersionPlugin
extends JavaPlugin
implements ViaPlatform<Player> {
    private static final boolean FOLIA = PaperViaInjector.hasClass("io.papermc.paper.threadedregions.RegionizedServer");
    private static final Runnable DUMMY_RUNNABLE = () -> {};
    private static ViaVersionPlugin instance;
    private final BukkitCommandHandler commandHandler = new BukkitCommandHandler();
    private final BukkitViaConfig conf;
    private final ViaAPI<Player> api = new BukkitViaAPI();
    private boolean lateBind;

    public ViaVersionPlugin() {
        instance = this;
        this.conf = new BukkitViaConfig(this.getDataFolder(), this.getLogger());
        Via.init(ViaManagerImpl.builder().platform(this).commandHandler(this.commandHandler).injector(new BukkitViaInjector()).loader(new BukkitViaLoader(this)).build());
        this.conf.reload();
    }

    public void onLoad() {
        boolean bl = this.lateBind = !((BukkitViaInjector)Via.getManager().getInjector()).isBinded();
        if (!this.lateBind) {
            this.getLogger().info(ViaVersionPlugin.jvmdowngrader$concat$onLoad$1(this.getDescription().getVersion()));
            ((ViaManagerImpl)Via.getManager()).init();
        } else {
            this.getLogger().info(ViaVersionPlugin.jvmdowngrader$concat$onLoad$2(this.getDescription().getVersion()));
        }
    }

    public void onEnable() {
        ViaManagerImpl manager = (ViaManagerImpl)Via.getManager();
        if (this.lateBind) {
            this.getLogger().info("Registering protocol transformers and injecting...");
            manager.init();
        }
        if (Via.getConfig().shouldRegisterUserConnectionOnJoin()) {
            this.getServer().getPluginManager().registerEvents((Listener)new JoinListener(), (Plugin)this);
        }
        if (FOLIA) {
            Class<?> serverInitEventClass;
            try {
                serverInitEventClass = Class.forName("io.papermc.paper.threadedregions.RegionizedServerInitEvent");
            }
            catch (ReflectiveOperationException e2) {
                throw new RuntimeException(e2);
            }
            this.getServer().getPluginManager().registerEvent(serverInitEventClass, new Listener(){}, EventPriority.HIGHEST, (listener, event2) -> manager.onServerLoaded(), (Plugin)this);
        } else if (Via.getManager().getInjector().lateProtocolVersionSetting()) {
            this.runSync(manager::onServerLoaded);
        } else {
            manager.onServerLoaded();
        }
        this.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this, "vv:server_details");
        this.getCommand("viaversion").setExecutor((CommandExecutor)this.commandHandler);
        this.getCommand("viaversion").setTabCompleter((TabCompleter)this.commandHandler);
    }

    public void onDisable() {
        ((ViaManagerImpl)Via.getManager()).destroy();
    }

    @Override
    public String getPlatformName() {
        return Bukkit.getServer().getName();
    }

    @Override
    public String getPlatformVersion() {
        return Bukkit.getServer().getVersion();
    }

    @Override
    public PlatformTask runAsync(Runnable runnable2) {
        if (FOLIA) {
            return new BukkitViaTaskTask(Via.getManager().getScheduler().execute(runnable2));
        }
        return new BukkitViaTask(this.getServer().getScheduler().runTaskAsynchronously((Plugin)this, runnable2));
    }

    @Override
    public PlatformTask runRepeatingAsync(Runnable runnable2, long ticks) {
        if (FOLIA) {
            return new BukkitViaTaskTask(Via.getManager().getScheduler().scheduleRepeating(runnable2, 0L, ticks * 50L, TimeUnit.MILLISECONDS));
        }
        return new BukkitViaTask(this.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this, runnable2, 0L, ticks));
    }

    @Override
    public PlatformTask runSync(Runnable runnable2) {
        if (FOLIA) {
            return this.runAsync(runnable2);
        }
        return new BukkitViaTask(this.getServer().getScheduler().runTask((Plugin)this, runnable2));
    }

    @Override
    public PlatformTask runSync(Runnable runnable2, long delay) {
        if (FOLIA) {
            return new FoliaViaTask(this.getServer().getGlobalRegionScheduler().runDelayed((Plugin)this, e2 -> runnable2.run(), delay <= 0L ? 1L : delay));
        }
        return new BukkitViaTask(this.getServer().getScheduler().runTaskLater((Plugin)this, runnable2, delay));
    }

    public PlatformTask<?> runSyncAt(Runnable runnable2, Block block) {
        if (FOLIA) {
            return new FoliaViaTask(this.getServer().getRegionScheduler().run((Plugin)this, block.getLocation(), e2 -> runnable2.run()));
        }
        return this.runSync(runnable2);
    }

    public PlatformTask<?> runSyncFor(Runnable runnable2, Player player) {
        if (FOLIA) {
            return new FoliaViaTask(player.getScheduler().run((Plugin)this, e2 -> runnable2.run(), DUMMY_RUNNABLE));
        }
        return this.runSync(() -> {
            if (player.isOnline()) {
                runnable2.run();
            }
        });
    }

    @Override
    public PlatformTask runRepeatingSync(Runnable runnable2, long period) {
        if (FOLIA) {
            return new FoliaViaTask(this.getServer().getGlobalRegionScheduler().runAtFixedRate((Plugin)this, e2 -> runnable2.run(), 1L, period));
        }
        return new BukkitViaTask(this.getServer().getScheduler().runTaskTimer((Plugin)this, runnable2, 0L, period));
    }

    @Override
    public void sendMessage(UserConnection connection, String message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        Player player = Bukkit.getPlayer((UUID)uuid);
        if (player != null) {
            player.sendMessage(message);
        }
    }

    @Override
    public boolean kickPlayer(UserConnection connection, String message) {
        Player player;
        UUID uuid = connection.getProtocolInfo().getUuid();
        if (uuid != null && (player = Bukkit.getPlayer((UUID)uuid)) != null) {
            player.kickPlayer(message);
            return true;
        }
        return false;
    }

    @Override
    public void sendCustomPayload(UserConnection connection, String channel, byte[] message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        Player player = Bukkit.getPlayer((UUID)uuid);
        if (player != null) {
            Bukkit.getMessenger().dispatchIncomingMessage(player, channel, message);
        }
    }

    @Override
    public void sendCustomPayloadToClient(UserConnection connection, String channel, byte[] message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        Player player = Bukkit.getPlayer((UUID)uuid);
        if (player == null) {
            return;
        }
        try {
            String className = Bukkit.getServer().getClass().getName();
            String craftBukkitPackage = className.substring(0, className.lastIndexOf(46));
            Class.forName(ViaVersionPlugin.jvmdowngrader$concat$sendCustomPayloadToClient$1(craftBukkitPackage)).getMethod("addChannel", String.class).invoke(player, channel);
        }
        catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            this.getLogger().log(Level.SEVERE, ViaVersionPlugin.jvmdowngrader$concat$sendCustomPayloadToClient$1(channel, player.getName()), e2);
            return;
        }
        player.sendPluginMessage((Plugin)this, channel, message);
    }

    @Override
    public void onReload() {
        if (Bukkit.getPluginManager().getPlugin("ProtocolLib") != null) {
            this.getLogger().severe("ViaVersion is already loaded, we're going to kick all the players... because otherwise we'll crash because of ProtocolLib.");
            for (Player player : Bukkit.getOnlinePlayers()) {
                player.kickPlayer(ChatColor.translateAlternateColorCodes((char)'&', (String)this.conf.getReloadDisconnectMsg()));
            }
        } else {
            this.getLogger().severe("ViaVersion is already loaded, this should work fine. If you get any console errors, try rebooting.");
        }
    }

    @Override
    public JsonObject getDump() {
        JsonObject platformSpecific = new JsonObject();
        ArrayList<PluginInfo> plugins = new ArrayList<PluginInfo>();
        for (Plugin p : Bukkit.getPluginManager().getPlugins()) {
            plugins.add(new PluginInfo(p.isEnabled(), p.getDescription().getName(), p.getDescription().getVersion(), p.getDescription().getMain(), p.getDescription().getAuthors()));
        }
        platformSpecific.add("plugins", GsonUtil.getGson().toJsonTree(plugins));
        return platformSpecific;
    }

    @Override
    public BukkitViaConfig getConf() {
        return this.conf;
    }

    @Override
    public ViaAPI<Player> getApi() {
        return this.api;
    }

    @Override
    public boolean hasPlugin(String name) {
        return this.getServer().getPluginManager().getPlugin(name) != null;
    }

    @Override
    public boolean couldBeReloading() {
        return !PaperViaInjector.PAPER_IS_STOPPING_METHOD || !Bukkit.isStopping();
    }

    public boolean isLateBind() {
        return this.lateBind;
    }

    @Deprecated(forRemoval=true)
    public static ViaVersionPlugin getInstance() {
        return instance;
    }

    private static /* synthetic */ String jvmdowngrader$concat$onLoad$1(String string) {
        return "ViaVersion " + string + " is now loaded. Registering protocol transformers and injecting...";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onLoad$2(String string) {
        return "ViaVersion " + string + " is now loaded. Waiting for boot (late-bind).";
    }

    private static /* synthetic */ String jvmdowngrader$concat$sendCustomPayloadToClient$1(String string) {
        return string + ".entity.CraftPlayer";
    }

    private static /* synthetic */ String jvmdowngrader$concat$sendCustomPayloadToClient$1(String string, String string2) {
        return "Failed to register custom payload channel " + string + " for player " + string2;
    }
}

