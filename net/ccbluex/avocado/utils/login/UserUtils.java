/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.login;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Closeable;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.HttpUtilsKt;
import net.ccbluex.avocado.utils.login.Profile;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0006R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/login/UserUtils;", "", "<init>", "()V", "uuidCache", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "usernameCache", "isValidTokenOffline", "", "token", "getUsername", "uuid", "getUUID", "username", "Avocado"})
@SourceDebugExtension(value={"SMAP\nUserUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserUtils.kt\nnet/ccbluex/avocado/utils/login/UserUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 HttpUtils.kt\nnet/ccbluex/avocado/utils/io/HttpUtilsKt\n+ 4 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n*L\n1#1,50:1\n1#2:51\n86#3,3:52\n89#3,4:56\n86#3,3:60\n89#3,4:64\n82#4:55\n82#4:63\n*S KotlinDebug\n*F\n+ 1 UserUtils.kt\nnet/ccbluex/avocado/utils/login/UserUtils\n*L\n31#1:52,3\n31#1:56,4\n44#1:60,3\n44#1:64,4\n31#1:55\n44#1:63\n*E\n"})
public final class UserUtils {
    @NotNull
    public static final UserUtils INSTANCE = new UserUtils();
    @NotNull
    private static final HashMap<String, String> uuidCache = new HashMap();
    @NotNull
    private static final HashMap<String, String> usernameCache = new HashMap();

    private UserUtils() {
    }

    public final boolean isValidTokenOffline(@NotNull String token2) {
        Intrinsics.checkNotNullParameter(token2, "token");
        return token2.length() >= 32;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final String getUsername(@NotNull String uuid) {
        String string;
        String string2;
        Object object;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Object object2 = uuidCache.get(uuid);
        if (object2 != null) {
            String it = object2;
            boolean bl = false;
            return it;
        }
        Response $this$jsonBody$iv = HttpUtilsKt.get(HttpUtilsKt.getHttpClient(), "https://api.minecraftservices.com/minecraft/profile/lookup/" + uuid);
        boolean $i$f$jsonBody = false;
        Closeable bl = $this$jsonBody$iv;
        Throwable throwable = null;
        try {
            Object object3;
            Response it$iv = (Response)bl;
            boolean bl2 = false;
            Object object4 = $this$jsonBody$iv;
            try {
                Response $this$jsonBody_u24lambda_u249_u24lambda_u247$iv = object4;
                boolean bl3 = false;
                Reader $this$decodeJson_u24default$iv$iv = $this$jsonBody_u24lambda_u249_u24lambda_u247$iv.body().charStream();
                Gson gson$iv$iv = FileManager.INSTANCE.getPRETTY_GSON();
                boolean $i$f$decodeJson = false;
                object3 = Result.constructor-impl(gson$iv$iv.fromJson($this$decodeJson_u24default$iv$iv, new TypeToken<Profile>(){}.getType()));
            }
            catch (Throwable bl3) {
                object3 = Result.constructor-impl(ResultKt.createFailure(bl3));
            }
            object4 = object3;
            Throwable throwable2 = Result.exceptionOrNull-impl(object4);
            if (throwable2 != null) {
                Object it$iv2 = object3 = throwable2;
                boolean bl4 = false;
                ClientUtils.INSTANCE.getLOGGER().error("[HTTP] Failed to parse JSON body (" + Profile.class.getSimpleName() + ")", (Throwable)it$iv2);
            }
            object = Result.isFailure-impl(object4) ? null : object4;
        }
        catch (Throwable throwable3) {
            throwable = throwable3;
            throw throwable3;
        }
        finally {
            CloseableKt.closeFinally(bl, throwable);
        }
        object2 = (Profile)object;
        if (object2 != null && (string2 = ((Profile)object2).getName()) != null) {
            String string3;
            String it = string3 = string2;
            boolean bl5 = false;
            ((Map)usernameCache).put(uuid, it);
            string = string3;
        } else {
            string = null;
        }
        return string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public final String getUUID(@NotNull String username) {
        String string;
        String string2;
        Object object;
        Intrinsics.checkNotNullParameter(username, "username");
        Object object2 = usernameCache.get(username);
        if (object2 != null) {
            String it = object2;
            boolean bl = false;
            return it;
        }
        Response $this$jsonBody$iv = HttpUtilsKt.get(HttpUtilsKt.getHttpClient(), "https://api.minecraftservices.com/minecraft/profile/lookup/name/" + username);
        boolean $i$f$jsonBody = false;
        Closeable bl = $this$jsonBody$iv;
        Throwable throwable = null;
        try {
            Object object3;
            Response it$iv = (Response)bl;
            boolean bl2 = false;
            Object object4 = $this$jsonBody$iv;
            try {
                Response $this$jsonBody_u24lambda_u249_u24lambda_u247$iv = object4;
                boolean bl3 = false;
                Reader $this$decodeJson_u24default$iv$iv = $this$jsonBody_u24lambda_u249_u24lambda_u247$iv.body().charStream();
                Gson gson$iv$iv = FileManager.INSTANCE.getPRETTY_GSON();
                boolean $i$f$decodeJson = false;
                object3 = Result.constructor-impl(gson$iv$iv.fromJson($this$decodeJson_u24default$iv$iv, new TypeToken<Profile>(){}.getType()));
            }
            catch (Throwable bl3) {
                object3 = Result.constructor-impl(ResultKt.createFailure(bl3));
            }
            object4 = object3;
            Throwable throwable2 = Result.exceptionOrNull-impl(object4);
            if (throwable2 != null) {
                Object it$iv2 = object3 = throwable2;
                boolean bl4 = false;
                ClientUtils.INSTANCE.getLOGGER().error("[HTTP] Failed to parse JSON body (" + Profile.class.getSimpleName() + ")", (Throwable)it$iv2);
            }
            object = Result.isFailure-impl(object4) ? null : object4;
        }
        catch (Throwable throwable3) {
            throwable = throwable3;
            throw throwable3;
        }
        finally {
            CloseableKt.closeFinally(bl, throwable);
        }
        object2 = (Profile)object;
        if (object2 != null && (string2 = ((Profile)object2).getId()) != null) {
            String string3;
            String it = string3 = string2;
            boolean bl5 = false;
            ((Map)usernameCache).put(username, it);
            string = string3;
        } else {
            string = null;
        }
        return string;
    }
}

