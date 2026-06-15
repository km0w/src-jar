/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.io.JsonArrayBuilder;
import net.ccbluex.avocado.utils.io.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0006\u0010\u0004\u001a\u00020\u0003\u001a%\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\u0002\b\tH\u0086\b\u00f8\u0001\u0000\u001a\u0006\u0010\n\u001a\u00020\u0001\u001a%\u0010\n\u001a\u00020\u00012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\u0002\b\tH\u0086\b\u00f8\u0001\u0000\u001a$\u0010\f\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086\b\u00a2\u0006\u0002\u0010\u0011\u001a$\u0010\u0012\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086\b\u00a2\u0006\u0002\u0010\u0014\u001a$\u0010\u0012\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u00152\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0086\b\u00a2\u0006\u0002\u0010\u0016\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0017"}, d2={"EMPTY_JSON_ARRAY", "Lcom/google/gson/JsonArray;", "EMPTY_JSON_OBJECT", "Lcom/google/gson/JsonObject;", "json", "builderAction", "Lkotlin/Function1;", "Lnet/ccbluex/avocado/utils/io/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "jsonArray", "Lnet/ccbluex/avocado/utils/io/JsonArrayBuilder;", "decode", "T", "Lcom/google/gson/JsonElement;", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/JsonElement;Lcom/google/gson/Gson;)Ljava/lang/Object;", "decodeJson", "Ljava/io/Reader;", "(Ljava/io/Reader;Lcom/google/gson/Gson;)Ljava/lang/Object;", "", "(Ljava/lang/String;Lcom/google/gson/Gson;)Ljava/lang/Object;", "Avocado"})
public final class GsonExtensionsKt {
    @NotNull
    private static final JsonArray EMPTY_JSON_ARRAY = new JsonArray();
    @NotNull
    private static final JsonObject EMPTY_JSON_OBJECT = new JsonObject();

    @NotNull
    public static final JsonObject json() {
        return EMPTY_JSON_OBJECT;
    }

    @NotNull
    public static final JsonObject json(@NotNull Function1<? super JsonObjectBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        boolean $i$f$json = false;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        builderAction.invoke(jsonObjectBuilder);
        return jsonObjectBuilder.build();
    }

    @NotNull
    public static final JsonArray jsonArray() {
        return EMPTY_JSON_ARRAY;
    }

    @NotNull
    public static final JsonArray jsonArray(@NotNull Function1<? super JsonArrayBuilder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        boolean $i$f$jsonArray = false;
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        builderAction.invoke(jsonArrayBuilder);
        return jsonArrayBuilder.build();
    }

    public static final /* synthetic */ <T> T decode(JsonElement $this$decode, Gson gson) {
        Intrinsics.checkNotNullParameter($this$decode, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        boolean $i$f$decode = false;
        Intrinsics.needClassReification();
        return gson.fromJson($this$decode, new TypeToken<T>(){}.getType());
    }

    public static /* synthetic */ Object decode$default(JsonElement $this$decode_u24default, Gson gson, int n, Object object) {
        if ((n & 1) != 0) {
            gson = FileManager.INSTANCE.getPRETTY_GSON();
        }
        Intrinsics.checkNotNullParameter($this$decode_u24default, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        boolean $i$f$decode = false;
        Intrinsics.needClassReification();
        return gson.fromJson($this$decode_u24default, new /* invalid duplicate definition of identical inner class */.getType());
    }

    public static final /* synthetic */ <T> T decodeJson(Reader $this$decodeJson, Gson gson) {
        Intrinsics.checkNotNullParameter($this$decodeJson, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        boolean $i$f$decodeJson = false;
        Intrinsics.needClassReification();
        return gson.fromJson($this$decodeJson, new TypeToken<T>(){}.getType());
    }

    public static /* synthetic */ Object decodeJson$default(Reader $this$decodeJson_u24default, Gson gson, int n, Object object) {
        if ((n & 1) != 0) {
            gson = FileManager.INSTANCE.getPRETTY_GSON();
        }
        Intrinsics.checkNotNullParameter($this$decodeJson_u24default, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        boolean $i$f$decodeJson = false;
        Intrinsics.needClassReification();
        return gson.fromJson($this$decodeJson_u24default, new /* invalid duplicate definition of identical inner class */.getType());
    }

    public static final /* synthetic */ <T> T decodeJson(String $this$decodeJson, Gson gson) {
        Intrinsics.checkNotNullParameter($this$decodeJson, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        boolean $i$f$decodeJson = false;
        Intrinsics.needClassReification();
        return gson.fromJson($this$decodeJson, new TypeToken<T>(){}.getType());
    }

    public static /* synthetic */ Object decodeJson$default(String $this$decodeJson_u24default, Gson gson, int n, Object object) {
        if ((n & 1) != 0) {
            gson = FileManager.INSTANCE.getPRETTY_GSON();
        }
        Intrinsics.checkNotNullParameter($this$decodeJson_u24default, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        boolean $i$f$decodeJson = false;
        Intrinsics.needClassReification();
        return gson.fromJson($this$decodeJson_u24default, new /* invalid duplicate definition of identical inner class */.getType());
    }
}

