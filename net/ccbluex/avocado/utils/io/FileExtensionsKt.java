/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import net.ccbluex.avocado.file.FileManager;
import org.apache.commons.codec.digest.DigestUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\n\u0010\n\u001a\u00020\u0006*\u00020\u0004\u001a\n\u0010\u000b\u001a\u00020\u0006*\u00020\f\u001a\n\u0010\n\u001a\u00020\u0006*\u00020\r\u001a\n\u0010\u000e\u001a\u00020\f*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0015\u0010\u000f\u001a\u00020\u0010*\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011\u00a8\u0006\u0012"}, d2={"parser", "Lcom/google/gson/JsonParser;", "writeJson", "", "Ljava/io/File;", "content", "Lcom/google/gson/JsonElement;", "gson", "Lcom/google/gson/Gson;", "", "readJson", "parseJson", "", "Ljava/io/Reader;", "sha256", "isEmpty", "", "(Ljava/io/File;)Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFileExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileExtensions.kt\nnet/ccbluex/avocado/utils/io/FileExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class FileExtensionsKt {
    @NotNull
    private static final JsonParser parser = new JsonParser();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void writeJson(@NotNull File $this$writeJson, @NotNull JsonElement content, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter($this$writeJson, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object object = $this$writeJson;
        Object object2 = Charsets.UTF_8;
        int n = 8192;
        Object object3 = object;
        object3 = new OutputStreamWriter((OutputStream)new FileOutputStream((File)object3), (Charset)object2);
        object = object3 instanceof BufferedWriter ? (BufferedWriter)object3 : new BufferedWriter((Writer)object3, n);
        object2 = null;
        try {
            BufferedWriter it = (BufferedWriter)object;
            boolean bl = false;
            gson.toJson(content, (Appendable)it);
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable) {
            object2 = throwable;
            throw throwable;
        }
        finally {
            CloseableKt.closeFinally((Closeable)object, (Throwable)object2);
        }
    }

    public static /* synthetic */ void writeJson$default(File file, JsonElement jsonElement, Gson gson, int n, Object object) {
        if ((n & 2) != 0) {
            gson = FileManager.INSTANCE.getPRETTY_GSON();
        }
        FileExtensionsKt.writeJson(file, jsonElement, gson);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void writeJson(@NotNull File $this$writeJson, @Nullable Object content, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter($this$writeJson, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object object = $this$writeJson;
        Object object2 = Charsets.UTF_8;
        int n = 8192;
        Object object3 = object;
        object3 = new OutputStreamWriter((OutputStream)new FileOutputStream((File)object3), (Charset)object2);
        object = object3 instanceof BufferedWriter ? (BufferedWriter)object3 : new BufferedWriter((Writer)object3, n);
        object2 = null;
        try {
            BufferedWriter it = (BufferedWriter)object;
            boolean bl = false;
            gson.toJson(content, (Appendable)it);
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable) {
            object2 = throwable;
            throw throwable;
        }
        finally {
            CloseableKt.closeFinally((Closeable)object, (Throwable)object2);
        }
    }

    public static /* synthetic */ void writeJson$default(File file, Object object, Gson gson, int n, Object object2) {
        if ((n & 2) != 0) {
            gson = FileManager.INSTANCE.getPRETTY_GSON();
        }
        FileExtensionsKt.writeJson(file, object, gson);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public static final JsonElement readJson(@NotNull File $this$readJson) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter($this$readJson, "<this>");
        Object object = $this$readJson;
        Object object2 = Charsets.UTF_8;
        int n = 8192;
        Object object3 = object;
        object3 = new InputStreamReader((InputStream)new FileInputStream((File)object3), (Charset)object2);
        object = object3 instanceof BufferedReader ? (BufferedReader)object3 : new BufferedReader((Reader)object3, n);
        object2 = null;
        try {
            BufferedReader it = (BufferedReader)object;
            boolean bl = false;
            JsonElement jsonElement2 = parser.parse(it);
            jsonElement = jsonElement2;
        }
        catch (Throwable throwable) {
            object2 = throwable;
            throw throwable;
        }
        finally {
            CloseableKt.closeFinally((Closeable)object, (Throwable)object2);
        }
        Intrinsics.checkNotNullExpressionValue(jsonElement, "use(...)");
        return jsonElement;
    }

    @NotNull
    public static final JsonElement parseJson(@NotNull String $this$parseJson) {
        Intrinsics.checkNotNullParameter($this$parseJson, "<this>");
        JsonElement jsonElement = parser.parse($this$parseJson);
        Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
        return jsonElement;
    }

    @NotNull
    public static final JsonElement readJson(@NotNull Reader $this$readJson) {
        Intrinsics.checkNotNullParameter($this$readJson, "<this>");
        JsonElement jsonElement = parser.parse($this$readJson);
        Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
        return jsonElement;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public static final String sha256(@NotNull File $this$sha256) {
        String string;
        Intrinsics.checkNotNullParameter($this$sha256, "<this>");
        Closeable closeable = new FileInputStream($this$sha256);
        Throwable throwable = null;
        try {
            FileInputStream it = (FileInputStream)closeable;
            boolean bl = false;
            String string2 = DigestUtils.sha256Hex(it);
            string = string2;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        Intrinsics.checkNotNullExpressionValue(string, "use(...)");
        return string;
    }

    public static final boolean isEmpty(@NotNull File $this$isEmpty) {
        Intrinsics.checkNotNullParameter($this$isEmpty, "<this>");
        return $this$isEmpty.length() == 0L;
    }
}

