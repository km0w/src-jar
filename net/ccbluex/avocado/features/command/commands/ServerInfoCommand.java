/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.ServerUtils;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/command/commands/ServerInfoCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
public final class ServerInfoCommand
extends Command
implements Listenable {
    @NotNull
    public static final ServerInfoCommand INSTANCE = new ServerInfoCommand();

    private ServerInfoCommand() {
        super("serverinfo", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (this.getMc().getCurrentServerData() == null || this.getMc().isSingleplayer()) {
            this.chat("This command does not work in single player.");
            return;
        }
        ServerData serverData = ServerUtils.INSTANCE.getServerData();
        ServerAddress serverAddress = ServerAddress.fromString(serverData != null ? serverData.serverIP : null);
        if (serverAddress == null) {
            return;
        }
        ServerAddress serverAddress2 = serverAddress;
        ServerData serverData2 = this.getMc().getCurrentServerData();
        if (serverData2 == null) {
            return;
        }
        ServerData data = serverData2;
        this.chat("Server info:");
        this.chat("\u00a77Name: \u00a78" + data.serverName);
        this.chat("\u00a77IP: \u00a78" + serverAddress2.getIP() + ":" + serverAddress2.getPort());
        this.chat("\u00a77Players: \u00a78" + data.populationInfo);
        this.chat("\u00a77MOTD: \u00a78" + data.serverMOTD);
        this.chat("\u00a77ServerVersion: \u00a78" + data.gameVersion);
        this.chat("\u00a77ProtocolVersion: \u00a78" + data.version);
        this.chat("\u00a77Ping: \u00a78" + data.pingToServer);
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
}

