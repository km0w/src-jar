/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.lang.reflect.Field;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.client.C01PacketEncryptionResponse;
import net.minecraft.network.login.server.S01PacketEncryptionRequest;
import net.minecraft.util.ChatComponentText;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006#"}, d2={"Lnet/ccbluex/avocado/utils/client/ClientUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "fastRenderField", "Ljava/lang/reflect/Field;", "runTimeTicks", "", "getRunTimeTicks", "()I", "setRunTimeTicks", "(I)V", "profilerName", "", "getProfilerName", "()Ljava/lang/String;", "setProfilerName", "(Ljava/lang/String;)V", "LOGGER", "Lorg/apache/logging/log4j/Logger;", "getLOGGER", "()Lorg/apache/logging/log4j/Logger;", "disableFastRender", "", "sendEncryption", "networkManager", "Lnet/minecraft/network/NetworkManager;", "secretKey", "Ljavax/crypto/SecretKey;", "publicKey", "Ljava/security/PublicKey;", "encryptionRequest", "Lnet/minecraft/network/login/server/S01PacketEncryptionRequest;", "displayChatMessage", "message", "Avocado"})
public final class ClientUtils
implements MinecraftInstance {
    @NotNull
    public static final ClientUtils INSTANCE;
    @Nullable
    private static Field fastRenderField;
    private static int runTimeTicks;
    @NotNull
    private static String profilerName;
    @NotNull
    private static final Logger LOGGER;

    private ClientUtils() {
    }

    public final int getRunTimeTicks() {
        return runTimeTicks;
    }

    public final void setRunTimeTicks(int n) {
        runTimeTicks = n;
    }

    @NotNull
    public final String getProfilerName() {
        return profilerName;
    }

    public final void setProfilerName(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        profilerName = string;
    }

    @NotNull
    public final Logger getLOGGER() {
        return LOGGER;
    }

    public final void disableFastRender() {
        block1: {
            Field field = fastRenderField;
            if (field == null) break block1;
            Field it = field;
            boolean bl = false;
            if (!it.isAccessible()) {
                it.setAccessible(true);
            }
            it.setBoolean(ClientUtils.INSTANCE.getMc().gameSettings, false);
        }
    }

    public final void sendEncryption(@NotNull NetworkManager networkManager, @Nullable SecretKey secretKey, @Nullable PublicKey publicKey, @NotNull S01PacketEncryptionRequest encryptionRequest) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(encryptionRequest, "encryptionRequest");
        networkManager.sendPacket(new C01PacketEncryptionResponse(secretKey, publicKey, encryptionRequest.getVerifyToken()), arg_0 -> ClientUtils.sendEncryption$lambda$2(networkManager, secretKey, arg_0), new GenericFutureListener[0]);
    }

    public final void displayChatMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP != null) {
            entityPlayerSP.addChatMessage(new ChatComponentText("\u00a78[\u00a79\u00a7lAvocado\u00a78]\u00a7r " + message));
        } else {
            LOGGER.info("(MCChat) " + message);
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final void sendEncryption$lambda$2(NetworkManager $networkManager, SecretKey $secretKey, Future it) {
        $networkManager.enableEncryption($secretKey);
    }

    static {
        Object object;
        INSTANCE = new ClientUtils();
        Object object2 = INSTANCE;
        try {
            ClientUtils $this$fastRenderField_u24lambda_u240 = object2;
            boolean bl = false;
            object = Result.constructor-impl(GameSettings.class.getDeclaredField("ofFastRender"));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        fastRenderField = (Field)(Result.isFailure-impl(object2) ? null : object2);
        profilerName = "";
        Logger logger = LogManager.getLogger("Avocado");
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        LOGGER = logger;
    }
}

