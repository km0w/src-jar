/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import java.net.InetAddress;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.ui.client.GuiMainMenu;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0011\u0010\u0011\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/utils/client/ServerUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "serverData", "Lnet/minecraft/client/multiplayer/ServerData;", "getServerData", "()Lnet/minecraft/client/multiplayer/ServerData;", "setServerData", "(Lnet/minecraft/client/multiplayer/ServerData;)V", "connectToLastServer", "", "noGLContext", "", "hideSensitiveInformation", "", "address", "remoteIp", "getRemoteIp", "()Ljava/lang/String;", "Avocado"})
public final class ServerUtils
implements MinecraftInstance {
    @NotNull
    public static final ServerUtils INSTANCE = new ServerUtils();
    @Nullable
    private static ServerData serverData;

    private ServerUtils() {
    }

    @Nullable
    public final ServerData getServerData() {
        return serverData;
    }

    public final void setServerData(@Nullable ServerData serverData) {
        ServerUtils.serverData = serverData;
    }

    @JvmOverloads
    public final void connectToLastServer(boolean noGLContext) {
        if (serverData == null) {
            return;
        }
        if (noGLContext) {
            BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                int label;

                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure(object);
                            ServerData serverData = ServerUtils.INSTANCE.getServerData();
                            Intrinsics.checkNotNull(serverData);
                            ServerAddress serverAddress = ServerAddress.fromString(serverData.serverIP);
                            ServerUtils.INSTANCE.getMc().theWorld = null;
                            ServerUtils.INSTANCE.getMc().setServerData(ServerUtils.INSTANCE.getServerData());
                            InetAddress inetAddress = InetAddress.getByName(serverAddress.getIP());
                            NetworkManager networkManager = NetworkManager.createNetworkManagerAndConnect(inetAddress, serverAddress.getPort(), ServerUtils.INSTANCE.getMc().gameSettings.isUsingNativeTransport());
                            networkManager.setNetHandler(new NetHandlerLoginClient(networkManager, ServerUtils.INSTANCE.getMc(), new GuiMainMenu()));
                            networkManager.sendPacket(new C00Handshake(47, serverAddress.getIP(), serverAddress.getPort(), EnumConnectionState.LOGIN));
                            networkManager.sendPacket(new C00PacketLoginStart(ServerUtils.INSTANCE.getMc().session.getProfile()));
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }, 3, null);
        } else {
            this.getMc().displayGuiScreen(new GuiConnecting(new GuiMultiplayer(new GuiMainMenu()), this.getMc(), serverData));
        }
    }

    public static /* synthetic */ void connectToLastServer$default(ServerUtils serverUtils, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = false;
        }
        serverUtils.connectToLastServer(bl);
    }

    @NotNull
    public final String hideSensitiveInformation(@NotNull String address) {
        String string;
        Intrinsics.checkNotNullParameter(address, "address");
        if (StringsKt.contains$default((CharSequence)address, ".avocado.net", false, 2, null)) {
            string = "<redacted>.avocado.net";
        } else if (StringsKt.contains$default((CharSequence)address, ".liquidproxy.net", false, 2, null)) {
            string = "<redacted>.liquidproxy.net";
        } else {
            String[] stringArray = new String[]{":"};
            string = (String)StringsKt.split$default((CharSequence)address, stringArray, false, 0, 6, null).get(0);
        }
        return string;
    }

    @NotNull
    public final String getRemoteIp() {
        ServerData serverData;
        String serverIp = "Singleplayer";
        WorldClient worldClient = this.getMc().theWorld;
        boolean bl = worldClient != null ? worldClient.isRemote : false;
        if (bl && (serverData = this.getMc().getCurrentServerData()) != null) {
            serverIp = serverData.serverIP;
        }
        return serverIp;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @JvmOverloads
    public final void connectToLastServer() {
        ServerUtils.connectToLastServer$default(this, false, 1, null);
    }
}

