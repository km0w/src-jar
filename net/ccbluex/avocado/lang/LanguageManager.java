/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.lang;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.models.ClientConfiguration;
import net.ccbluex.avocado.lang.Language;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J'\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\n\"\u00020\u0017\u00a2\u0006\u0002\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR*\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/lang/LanguageManager;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "language", "", "getLanguage", "()Ljava/lang/String;", "COMMON_UNDERSTOOD_LANGUAGE", "knownLanguages", "", "getKnownLanguages", "()[Ljava/lang/String;", "[Ljava/lang/String;", "languageMap", "Ljava/util/HashMap;", "Lnet/ccbluex/avocado/lang/Language;", "Lkotlin/collections/HashMap;", "loadLanguages", "", "getTranslation", "key", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLanguage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Language.kt\nnet/ccbluex/avocado/lang/LanguageManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n*L\n1#1,68:1\n1#2:69\n82#3:70\n*S KotlinDebug\n*F\n+ 1 Language.kt\nnet/ccbluex/avocado/lang/LanguageManager\n*L\n43#1:70\n*E\n"})
public final class LanguageManager
implements MinecraftInstance {
    @NotNull
    public static final LanguageManager INSTANCE = new LanguageManager();
    @NotNull
    private static final String COMMON_UNDERSTOOD_LANGUAGE = "en_US";
    @NotNull
    private static final String[] knownLanguages;
    @NotNull
    private static final HashMap<String, Language> languageMap;

    private LanguageManager() {
    }

    private final String getLanguage() {
        CharSequence charSequence;
        CharSequence charSequence2 = ClientConfiguration.INSTANCE.getOverrideLanguage();
        if (StringsKt.isBlank(charSequence2)) {
            boolean bl = false;
            String string = LanguageManager.INSTANCE.getMc().gameSettings.language;
            charSequence = string;
            Intrinsics.checkNotNullExpressionValue(string, "language");
        } else {
            charSequence = charSequence2;
        }
        return (String)charSequence;
    }

    @NotNull
    public final String[] getKnownLanguages() {
        return knownLanguages;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void loadLanguages() {
        for (String language : knownLanguages) {
            Throwable throwable;
            Object $this$loadLanguages_u24lambda_u242;
            Object object = this;
            try {
                $this$loadLanguages_u24lambda_u242 = object;
                boolean bl = false;
                Map map2 = languageMap;
                InputStream inputStream2 = $this$loadLanguages_u24lambda_u242.getClass().getResourceAsStream("/assets/minecraft/avocado/lang/" + language + ".json");
                Intrinsics.checkNotNull(inputStream2);
                Object object2 = inputStream2;
                Object object3 = Charsets.UTF_8;
                Object object4 = new InputStreamReader((InputStream)object2, (Charset)object3);
                int n = 8192;
                object2 = object4 instanceof BufferedReader ? (BufferedReader)object4 : new BufferedReader((Reader)object4, n);
                object3 = null;
                try {
                    BufferedReader it = (BufferedReader)object2;
                    boolean bl2 = false;
                    Reader $this$decodeJson_u24default$iv = it;
                    Gson gson$iv = FileManager.INSTANCE.getPRETTY_GSON();
                    boolean $i$f$decodeJson = false;
                    object4 = (Language)gson$iv.fromJson($this$decodeJson_u24default$iv, new TypeToken<Language>(){}.getType());
                }
                catch (Throwable throwable2) {
                    object3 = throwable2;
                    throw throwable2;
                }
                finally {
                    CloseableKt.closeFinally((Closeable)object2, (Throwable)object3);
                }
                object2 = object4;
                map2.put(language, object2);
                $this$loadLanguages_u24lambda_u242 = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (Throwable bl) {
                $this$loadLanguages_u24lambda_u242 = Result.constructor-impl(ResultKt.createFailure(bl));
            }
            object = $this$loadLanguages_u24lambda_u242;
            if (Result.isSuccess-impl(object)) {
                Unit it = (Unit)object;
                boolean bl = false;
                ClientUtils.INSTANCE.getLOGGER().info("Loaded language " + language);
            }
            if (Result.exceptionOrNull-impl(object) == null) continue;
            Throwable it = throwable;
            boolean bl = false;
            ClientUtils.INSTANCE.getLOGGER().error("Failed to load language " + language, it);
        }
    }

    @NotNull
    public final String getTranslation(@NotNull String key, Object ... args2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(args2, "args");
        Object object = languageMap.get(this.getLanguage());
        if (object == null || (object = ((Language)object).getTranslation(key, Arrays.copyOf(args2, args2.length))) == null) {
            Language language = languageMap.get(COMMON_UNDERSTOOD_LANGUAGE);
            object = language != null ? language.getTranslation(key, Arrays.copyOf(args2, args2.length)) : null;
            if (object == null) {
                object = key;
            }
        }
        return object;
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    static {
        String[] stringArray = new String[]{COMMON_UNDERSTOOD_LANGUAGE};
        knownLanguages = stringArray;
        languageMap = new HashMap();
    }
}

