/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.login;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.Charset;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.login.UserUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/utils/login/LoginUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "loginSessionId", "Lnet/ccbluex/avocado/utils/login/LoginUtils$LoginResult;", "sessionToken", "", "LoginResult", "Avocado"})
public final class LoginUtils
implements MinecraftInstance {
    @NotNull
    public static final LoginUtils INSTANCE = new LoginUtils();

    private LoginUtils() {
    }

    @NotNull
    public final LoginResult loginSessionId(@NotNull String sessionToken) {
        JsonObject e22;
        String base64Payload;
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        try {
            Object[] objectArray = new String[]{"."};
            base64Payload = (String)StringsKt.split$default((CharSequence)sessionToken, objectArray, false, 0, 6, null).get(1);
            byte[] byArray = Base64.getDecoder().decode(base64Payload);
            Intrinsics.checkNotNullExpressionValue(byArray, "decode(...)");
            objectArray = byArray;
            Charset charset = Charsets.UTF_8;
            base64Payload = new String((byte[])objectArray, charset);
        }
        catch (Exception e22) {
            return LoginResult.FAILED_PARSE_TOKEN;
        }
        String payload = base64Payload;
        try {
            e22 = new JsonParser().parse(payload).getAsJsonObject();
        }
        catch (Exception e3) {
            return LoginResult.FAILED_PARSE_TOKEN;
        }
        JsonObject sessionObject = e22;
        Object object = sessionObject.get("profiles");
        if (object == null || (object = ((JsonElement)object).getAsJsonObject()) == null || (object = ((JsonObject)object).get("mc")) == null || (object = ((JsonElement)object).getAsString()) == null) {
            return LoginResult.FAILED_PARSE_TOKEN;
        }
        Object uuid = object;
        if (StringsKt.contains$default((CharSequence)sessionToken, ":", false, 2, null)) {
            return LoginResult.FAILED_PARSE_TOKEN;
        }
        String string = UserUtils.INSTANCE.getUsername((String)uuid);
        if (string == null) {
            return LoginResult.INVALID_ACCOUNT_DATA;
        }
        String username = string;
        try {
            this.getMc().session = new Session(username, (String)uuid, sessionToken, "microsoft");
        }
        catch (Exception e4) {
            return LoginResult.INVALID_ACCOUNT_DATA;
        }
        EventManager.INSTANCE.call((Event)SessionUpdateEvent.INSTANCE);
        return LoginResult.LOGGED;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lnet/ccbluex/avocado/utils/login/LoginUtils$LoginResult;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID_ACCOUNT_DATA", "LOGGED", "FAILED_PARSE_TOKEN", "Avocado"})
    public static final class LoginResult
    extends Enum<LoginResult> {
        public static final /* enum */ LoginResult INVALID_ACCOUNT_DATA = new LoginResult();
        public static final /* enum */ LoginResult LOGGED = new LoginResult();
        public static final /* enum */ LoginResult FAILED_PARSE_TOKEN = new LoginResult();
        private static final /* synthetic */ LoginResult[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static LoginResult[] values() {
            return (LoginResult[])$VALUES.clone();
        }

        public static LoginResult valueOf(String value) {
            return Enum.valueOf(LoginResult.class, value);
        }

        @NotNull
        public static EnumEntries<LoginResult> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = loginResultArray = new LoginResult[]{LoginResult.INVALID_ACCOUNT_DATA, LoginResult.LOGGED, LoginResult.FAILED_PARSE_TOKEN};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

