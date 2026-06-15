/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.inject.Inject
 *  com.velocitypowered.api.command.Command
 *  com.velocitypowered.api.command.CommandManager
 *  com.velocitypowered.api.event.PostOrder
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.proxy.ProxyInitializeEvent
 *  com.velocitypowered.api.plugin.Plugin
 *  com.velocitypowered.api.plugin.PluginContainer
 *  com.velocitypowered.api.plugin.annotation.DataDirectory
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.ProxyServer
 *  com.velocitypowered.api.proxy.messages.ChannelIdentifier
 *  com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier
 *  net.kyori.adventure.text.Component
 *  net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
 */
package com.viaversion.viaversion;

import com.google.inject.Inject;
import com.velocitypowered.api.command.Command;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.PluginContainer;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.platform.ViaServerProxyPlatform;
import com.viaversion.viaversion.dump.PluginInfo;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.util.GsonUtil;
import com.viaversion.viaversion.velocity.command.VelocityCommandHandler;
import com.viaversion.viaversion.velocity.platform.VelocityViaAPI;
import com.viaversion.viaversion.velocity.platform.VelocityViaConfig;
import com.viaversion.viaversion.velocity.platform.VelocityViaInjector;
import com.viaversion.viaversion.velocity.platform.VelocityViaLoader;
import com.viaversion.viaversion.velocity.platform.VelocityViaTask;
import com.viaversion.viaversion.velocity.service.ProtocolDetectorService;
import com.viaversion.viaversion.velocity.util.LoggerWrapper;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.slf4j.Logger;

@Plugin(id="viaversion", name="ViaVersion", version="5.7.2", authors={"_MylesC", "creeper123123321", "Gerrygames", "kennytv", "Matsv", "EnZaXD", "RK_01"}, description="Allows the connection of newer clients to older server versions for Minecraft servers.", url="https://viaversion.com")
public class VelocityPlugin
implements ViaServerProxyPlatform<Player> {
    public static final LegacyComponentSerializer COMPONENT_SERIALIZER = LegacyComponentSerializer.builder().character('\u00a7').extractUrls().build();
    public static ProxyServer PROXY;
    @Inject
    private ProxyServer proxy;
    @Inject
    private Logger loggerslf4j;
    @Inject
    @DataDirectory
    private Path configDir;
    private final ProtocolDetectorService protocolDetectorService = new ProtocolDetectorService();
    private VelocityViaAPI api;
    private java.util.logging.Logger logger;
    private VelocityViaConfig conf;

    @Subscribe
    public void onProxyInit(ProxyInitializeEvent e2) {
        PROXY = this.proxy;
        VelocityCommandHandler commandHandler = new VelocityCommandHandler();
        CommandManager commandManager = PROXY.getCommandManager();
        commandManager.register(commandManager.metaBuilder("viaver").aliases(new String[]{"vvvelocity", "viaversion"}).plugin((Object)this).build(), (Command)commandHandler);
        this.api = new VelocityViaAPI();
        this.logger = new LoggerWrapper(this.loggerslf4j);
        this.conf = new VelocityViaConfig(this.configDir.toFile(), this.logger);
        Via.init(ViaManagerImpl.builder().platform(this).commandHandler(commandHandler).loader(new VelocityViaLoader()).injector(new VelocityViaInjector()).build());
        this.conf.reload();
    }

    @Subscribe(order=PostOrder.LAST)
    public void onProxyLateInit(ProxyInitializeEvent e2) {
        ViaManagerImpl manager = (ViaManagerImpl)Via.getManager();
        manager.init();
        manager.onServerLoaded();
    }

    @Override
    public String getPlatformName() {
        String proxyImpl = ProxyServer.class.getPackage().getImplementationTitle();
        return proxyImpl != null ? proxyImpl : "Velocity";
    }

    @Override
    public String getPlatformVersion() {
        String version = ProxyServer.class.getPackage().getImplementationVersion();
        return version != null ? version : "Unknown";
    }

    @Override
    public boolean isProxy() {
        return true;
    }

    @Override
    public PlatformTask runAsync(Runnable runnable2) {
        return this.runSync(runnable2);
    }

    @Override
    public PlatformTask runRepeatingAsync(Runnable runnable2, long ticks) {
        return new VelocityViaTask(PROXY.getScheduler().buildTask((Object)this, runnable2).repeat(ticks * 50L, TimeUnit.MILLISECONDS).schedule());
    }

    @Override
    public PlatformTask runSync(Runnable runnable2) {
        return this.runSync(runnable2, 0L);
    }

    @Override
    public PlatformTask runSync(Runnable runnable2, long delay) {
        return new VelocityViaTask(PROXY.getScheduler().buildTask((Object)this, runnable2).delay(delay * 50L, TimeUnit.MILLISECONDS).schedule());
    }

    @Override
    public PlatformTask runRepeatingSync(Runnable runnable2, long period) {
        return this.runRepeatingAsync(runnable2, period);
    }

    @Override
    public void sendMessage(UserConnection connection, String message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        PROXY.getPlayer(uuid).ifPresent(player -> player.sendMessage((Component)COMPONENT_SERIALIZER.deserialize(message)));
    }

    @Override
    public void sendCustomPayload(UserConnection connection, String channel, byte[] message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        PROXY.getPlayer(uuid).flatMap(Player::getCurrentServer).ifPresent(server -> server.sendPluginMessage((ChannelIdentifier)MinecraftChannelIdentifier.from((String)channel), message));
    }

    @Override
    public void sendCustomPayloadToClient(UserConnection connection, String channel, byte[] message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        PROXY.getPlayer(uuid).ifPresent(player -> player.sendPluginMessage((ChannelIdentifier)MinecraftChannelIdentifier.from((String)channel), message));
    }

    @Override
    public boolean kickPlayer(UserConnection connection, String message) {
        UUID uuid = connection.getProtocolInfo().getUuid();
        if (uuid == null) {
            return false;
        }
        return PROXY.getPlayer(uuid).map(it -> {
            it.disconnect((Component)LegacyComponentSerializer.legacySection().deserialize(message));
            return true;
        }).orElse(false);
    }

    @Override
    public File getDataFolder() {
        return this.configDir.toFile();
    }

    public VelocityViaAPI getApi() {
        return this.api;
    }

    @Override
    public VelocityViaConfig getConf() {
        return this.conf;
    }

    @Override
    public JsonObject getDump() {
        JsonObject extra = new JsonObject();
        ArrayList<PluginInfo> plugins = new ArrayList<PluginInfo>();
        for (PluginContainer p : PROXY.getPluginManager().getPlugins()) {
            plugins.add(new PluginInfo(true, p.getDescription().getName().orElse(p.getDescription().getId()), p.getDescription().getVersion().orElse("Unknown Version"), p.getInstance().map(instance -> instance.getClass().getCanonicalName()).orElse("Unknown"), p.getDescription().getAuthors()));
        }
        extra.add("plugins", GsonUtil.getGson().toJsonTree(plugins));
        extra.add("servers", GsonUtil.getGson().toJsonTree(this.protocolDetectorService.detectedProtocolVersions()));
        return extra;
    }

    @Override
    public boolean hasPlugin(String name) {
        return this.proxy.getPluginManager().getPlugin(name).isPresent();
    }

    @Override
    public java.util.logging.Logger getLogger() {
        return this.logger;
    }

    @Override
    public ProtocolDetectorService protocolDetectorService() {
        return this.protocolDetectorService;
    }
}

