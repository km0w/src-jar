/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.font;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Font;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.font.CustomFontInfo;
import net.ccbluex.avocado.ui.font.FontInfo;
import net.ccbluex.avocado.ui.font.FontsKt;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J'\u0010N\u001a\u0002HO\"\b\b\u0000\u0010O*\u00020\u00132\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u0002HOH\u0002\u00a2\u0006\u0002\u0010RJ\u0018\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0002J\u001a\u0010Y\u001a\u0004\u0018\u00010\u00192\u0006\u0010Z\u001a\u00020\b2\b\b\u0002\u0010[\u001a\u00020\\J\u0006\u0010]\u001a\u00020^J\b\u0010_\u001a\u00020^H\u0002J\u0016\u0010`\u001a\u00020\u00132\u0006\u0010a\u001a\u00020V2\u0006\u0010W\u001a\u00020XJ\u0010\u0010b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010Q\u001a\u00020\u0013J\u0010\u0010i\u001a\u0004\u0018\u00010\b2\u0006\u0010P\u001a\u00020\u000fJ\u001a\u0010j\u001a\u0004\u0018\u00010T2\u0006\u0010k\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0002J\u0018\u0010l\u001a\u00020T2\u0006\u0010k\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0002J\f\u0010m\u001a\u00020\u0019*\u00020TH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R0\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078B@BX\u0082\u000e\u00a2\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001a\u0010!\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010$\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001a\u0010'\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR\u001a\u0010*\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u001a\u0010-\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR\u001a\u00100\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\u001a\u00103\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001dR\u001a\u00106\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001a\u00109\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010\u001dR\u001a\u0010<\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001b\"\u0004\b>\u0010\u001dR\u001a\u0010?\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010\u001dR\u001a\u0010B\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u001b\"\u0004\bD\u0010\u001dR\u001a\u0010E\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001b\"\u0004\bG\u0010\u001dR\u001a\u0010H\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u001b\"\u0004\bJ\u0010\u001dR\u001a\u0010K\u001a\u00020\u0019X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u001b\"\u0004\bM\u0010\u001dR\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00078F\u00a2\u0006\u0006\u001a\u0004\bd\u0010\u000bR\u001d\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130f8F\u00a2\u0006\u0006\u001a\u0004\bg\u0010h\u00a8\u0006n"}, d2={"Lnet/ccbluex/avocado/ui/font/Fonts;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "configFile", "Ljava/io/File;", "value", "", "Lnet/ccbluex/avocado/ui/font/CustomFontInfo;", "customFontInfoList", "getCustomFontInfoList", "()Ljava/util/List;", "setCustomFontInfoList", "(Ljava/util/List;)V", "minecraftFontInfo", "Lnet/ccbluex/avocado/ui/font/FontInfo;", "getMinecraftFontInfo", "()Lnet/ccbluex/avocado/ui/font/FontInfo;", "minecraftFont", "Lnet/minecraft/client/gui/FontRenderer;", "getMinecraftFont", "()Lnet/minecraft/client/gui/FontRenderer;", "minecraftFont$delegate", "Lkotlin/Lazy;", "fontExtraBold35", "Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "getFontExtraBold35", "()Lnet/ccbluex/avocado/ui/font/GameFontRenderer;", "setFontExtraBold35", "(Lnet/ccbluex/avocado/ui/font/GameFontRenderer;)V", "fontExtraBold40", "getFontExtraBold40", "setFontExtraBold40", "fontSemibold35", "getFontSemibold35", "setFontSemibold35", "fontSemibold40", "getFontSemibold40", "setFontSemibold40", "fontRegular40", "getFontRegular40", "setFontRegular40", "fontRegular45", "getFontRegular45", "setFontRegular45", "fontRegular35", "getFontRegular35", "setFontRegular35", "fontRegular30", "getFontRegular30", "setFontRegular30", "fontBold180", "getFontBold180", "setFontBold180", "googleSansBold35", "getGoogleSansBold35", "setGoogleSansBold35", "googleSansBold40", "getGoogleSansBold40", "setGoogleSansBold40", "googleSansBold180", "getGoogleSansBold180", "setGoogleSansBold180", "fontProductSans35", "getFontProductSans35", "setFontProductSans35", "fontProductSans40", "getFontProductSans40", "setFontProductSans40", "fontProductSans45", "getFontProductSans45", "setFontProductSans45", "fontAugustus40", "getFontAugustus40", "setFontAugustus40", "fontAugustus64", "getFontAugustus64", "setFontAugustus64", "register", "T", "fontInfo", "fontRenderer", "(Lnet/ccbluex/avocado/ui/font/FontInfo;Lnet/minecraft/client/gui/FontRenderer;)Lnet/minecraft/client/gui/FontRenderer;", "getFontFromResource", "Ljava/awt/Font;", "resourcePath", "", "size", "", "registerCustomAWTFont", "customFontInfo", "save", "", "loadFonts", "", "loadCustomFonts", "getFontRenderer", "name", "getFontDetails", "fonts", "getFonts", "customFonts", "", "getCustomFonts", "()Ljava/util/Map;", "removeCustomFont", "getFontFromFileOrNull", "file", "getFontFromFile", "asGameFontRenderer", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFonts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Fonts.kt\nnet/ccbluex/avocado/ui/font/Fonts\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,265:1\n1557#2:266\n1628#2,3:267\n1863#2,2:276\n295#2,2:278\n295#2,2:280\n295#2,2:289\n17#3,6:270\n487#4,7:282\n*S KotlinDebug\n*F\n+ 1 Fonts.kt\nnet/ccbluex/avocado/ui/font/Fonts\n*L\n36#1:266\n36#1:267,3\n213#1:276,2\n221#1:278,2\n227#1:280,2\n242#1:289,2\n114#1:270,6\n234#1:282,7\n*E\n"})
public final class Fonts
implements MinecraftInstance {
    @NotNull
    public static final Fonts INSTANCE = new Fonts();
    @NotNull
    private static final File configFile = new File(FileManager.INSTANCE.getFontsDir(), "fonts.json");
    @NotNull
    private static final FontInfo minecraftFontInfo = new FontInfo("Minecraft Font", 0, false, 6, null);
    @NotNull
    private static final Lazy minecraftFont$delegate = LazyKt.lazy(Fonts::minecraftFont_delegate$lambda$2);
    public static GameFontRenderer fontExtraBold35;
    public static GameFontRenderer fontExtraBold40;
    public static GameFontRenderer fontSemibold35;
    public static GameFontRenderer fontSemibold40;
    public static GameFontRenderer fontRegular40;
    public static GameFontRenderer fontRegular45;
    public static GameFontRenderer fontRegular35;
    public static GameFontRenderer fontRegular30;
    public static GameFontRenderer fontBold180;
    public static GameFontRenderer googleSansBold35;
    public static GameFontRenderer googleSansBold40;
    public static GameFontRenderer googleSansBold180;
    public static GameFontRenderer fontProductSans35;
    public static GameFontRenderer fontProductSans40;
    public static GameFontRenderer fontProductSans45;
    public static GameFontRenderer fontAugustus40;
    public static GameFontRenderer fontAugustus64;

    private Fonts() {
    }

    /*
     * WARNING - void declaration
     */
    private final List<CustomFontInfo> getCustomFontInfoList() {
        List<CustomFontInfo> list;
        File $this$_get_customFontInfoList__u24lambda_u241 = configFile;
        boolean bl = false;
        if ($this$_get_customFontInfoList__u24lambda_u241.exists()) {
            List list2;
            try {
                void $this$mapTo$iv$iv;
                JsonArray jsonArray = FileExtensionsKt.readJson($this$_get_customFontInfoList__u24lambda_u241).getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(jsonArray, "getAsJsonArray(...)");
                Iterable $this$map$iv = jsonArray;
                boolean $i$f$map = false;
                Iterable iterable = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    JsonElement jsonElement = (JsonElement)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    boolean bl2 = false;
                    Intrinsics.checkNotNull(it, "null cannot be cast to non-null type com.google.gson.JsonObject");
                    JsonObject cfr_ignored_0 = (JsonObject)it;
                    String fontFile = ((JsonObject)it).get("fontFile").getAsString();
                    int fontSize = ((JsonObject)it).get("fontSize").getAsInt();
                    String name = ((JsonObject)it).has("name") ? ((JsonObject)it).get("name").getAsString() : fontFile;
                    Intrinsics.checkNotNull(name);
                    Intrinsics.checkNotNull(fontFile);
                    collection.add(new CustomFontInfo(name, fontFile, fontSize));
                }
                list2 = (List)destination$iv$iv;
            }
            catch (Exception e2) {
                ClientUtils.INSTANCE.getLOGGER().error("Failed to load fonts", (Throwable)e2);
                list2 = CollectionsKt.emptyList();
            }
            list = list2;
        } else {
            $this$_get_customFontInfoList__u24lambda_u241.createNewFile();
            FilesKt.writeText$default($this$_get_customFontInfoList__u24lambda_u241, "[]", null, 2, null);
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    private final void setCustomFontInfoList(List<CustomFontInfo> value) {
        FileExtensionsKt.writeJson$default(configFile, value, null, 2, null);
    }

    @NotNull
    public final FontInfo getMinecraftFontInfo() {
        return minecraftFontInfo;
    }

    @NotNull
    public final FontRenderer getMinecraftFont() {
        Lazy lazy = minecraftFont$delegate;
        Object t = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(t, "getValue(...)");
        return (FontRenderer)t;
    }

    @NotNull
    public final GameFontRenderer getFontExtraBold35() {
        GameFontRenderer gameFontRenderer = fontExtraBold35;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontExtraBold35");
        return null;
    }

    public final void setFontExtraBold35(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontExtraBold35 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontExtraBold40() {
        GameFontRenderer gameFontRenderer = fontExtraBold40;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontExtraBold40");
        return null;
    }

    public final void setFontExtraBold40(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontExtraBold40 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontSemibold35() {
        GameFontRenderer gameFontRenderer = fontSemibold35;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontSemibold35");
        return null;
    }

    public final void setFontSemibold35(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontSemibold35 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontSemibold40() {
        GameFontRenderer gameFontRenderer = fontSemibold40;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontSemibold40");
        return null;
    }

    public final void setFontSemibold40(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontSemibold40 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontRegular40() {
        GameFontRenderer gameFontRenderer = fontRegular40;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontRegular40");
        return null;
    }

    public final void setFontRegular40(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontRegular40 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontRegular45() {
        GameFontRenderer gameFontRenderer = fontRegular45;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontRegular45");
        return null;
    }

    public final void setFontRegular45(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontRegular45 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontRegular35() {
        GameFontRenderer gameFontRenderer = fontRegular35;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontRegular35");
        return null;
    }

    public final void setFontRegular35(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontRegular35 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontRegular30() {
        GameFontRenderer gameFontRenderer = fontRegular30;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontRegular30");
        return null;
    }

    public final void setFontRegular30(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontRegular30 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontBold180() {
        GameFontRenderer gameFontRenderer = fontBold180;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontBold180");
        return null;
    }

    public final void setFontBold180(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontBold180 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getGoogleSansBold35() {
        GameFontRenderer gameFontRenderer = googleSansBold35;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("googleSansBold35");
        return null;
    }

    public final void setGoogleSansBold35(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        googleSansBold35 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getGoogleSansBold40() {
        GameFontRenderer gameFontRenderer = googleSansBold40;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("googleSansBold40");
        return null;
    }

    public final void setGoogleSansBold40(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        googleSansBold40 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getGoogleSansBold180() {
        GameFontRenderer gameFontRenderer = googleSansBold180;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("googleSansBold180");
        return null;
    }

    public final void setGoogleSansBold180(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        googleSansBold180 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontProductSans35() {
        GameFontRenderer gameFontRenderer = fontProductSans35;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontProductSans35");
        return null;
    }

    public final void setFontProductSans35(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontProductSans35 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontProductSans40() {
        GameFontRenderer gameFontRenderer = fontProductSans40;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontProductSans40");
        return null;
    }

    public final void setFontProductSans40(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontProductSans40 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontProductSans45() {
        GameFontRenderer gameFontRenderer = fontProductSans45;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontProductSans45");
        return null;
    }

    public final void setFontProductSans45(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontProductSans45 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontAugustus40() {
        GameFontRenderer gameFontRenderer = fontAugustus40;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontAugustus40");
        return null;
    }

    public final void setFontAugustus40(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontAugustus40 = gameFontRenderer;
    }

    @NotNull
    public final GameFontRenderer getFontAugustus64() {
        GameFontRenderer gameFontRenderer = fontAugustus64;
        if (gameFontRenderer != null) {
            return gameFontRenderer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontAugustus64");
        return null;
    }

    public final void setFontAugustus64(@NotNull GameFontRenderer gameFontRenderer) {
        Intrinsics.checkNotNullParameter(gameFontRenderer, "<set-?>");
        fontAugustus64 = gameFontRenderer;
    }

    private final <T extends FontRenderer> T register(FontInfo fontInfo, T fontRenderer) {
        ((Map)FontsKt.access$getFONT_REGISTRY$p()).put(fontInfo, fontRenderer);
        return fontRenderer;
    }

    private final Font getFontFromResource(String resourcePath, int size) {
        Font font;
        try {
            InputStream inputStream2 = Fonts.class.getClassLoader().getResourceAsStream("assets/minecraft/avocado/fonts/" + resourcePath);
            if (inputStream2 == null) {
                throw new IllegalStateException(("Font resource not found: " + resourcePath).toString());
            }
            InputStream inputStream3 = inputStream2;
            font = Font.createFont(0, inputStream3).deriveFont(0, size);
        }
        catch (Exception e2) {
            ClientUtils.INSTANCE.getLOGGER().warn("Failed to load font resource: " + resourcePath, (Throwable)e2);
            font = new Font("default", 0, size);
        }
        return font;
    }

    @Nullable
    public final GameFontRenderer registerCustomAWTFont(@NotNull CustomFontInfo customFontInfo, boolean save) {
        Intrinsics.checkNotNullParameter(customFontInfo, "customFontInfo");
        Font font = this.getFontFromFileOrNull(customFontInfo.getFontFile(), customFontInfo.getFontSize());
        if (font == null) {
            return null;
        }
        Font font2 = font;
        GameFontRenderer result2 = (GameFontRenderer)this.register(new FontInfo(customFontInfo.getName(), customFontInfo.getFontSize(), true), (FontRenderer)this.asGameFontRenderer(font2));
        if (save) {
            this.setCustomFontInfoList(CollectionsKt.plus((Collection)this.getCustomFontInfoList(), customFontInfo));
        }
        return result2;
    }

    public static /* synthetic */ GameFontRenderer registerCustomAWTFont$default(Fonts fonts, CustomFontInfo customFontInfo, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        return fonts.registerCustomAWTFont(customFontInfo, bl);
    }

    public final void loadFonts() {
        ClientUtils.INSTANCE.getLOGGER().info("Start to load fonts.");
        boolean $i$f$measureTimeMillis = false;
        long start$iv = System.currentTimeMillis();
        boolean bl = false;
        INSTANCE.register(minecraftFontInfo, INSTANCE.getMinecraftFont());
        INSTANCE.setFontRegular30((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Regular", 30, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-Regular.ttf", 30))));
        INSTANCE.setFontSemibold35((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Semibold", 35, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-SemiBold.ttf", 35))));
        INSTANCE.setFontRegular35((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Regular", 35, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-Regular.ttf", 35))));
        INSTANCE.setFontRegular40((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Regular", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-Regular.ttf", 40))));
        INSTANCE.setFontSemibold40((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Semibold", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-SemiBold.ttf", 40))));
        INSTANCE.setFontRegular45((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Regular", 45, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-Regular.ttf", 45))));
        INSTANCE.setFontSemibold40((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Semibold", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-SemiBold.ttf", 40))));
        INSTANCE.setFontExtraBold35((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Extrabold", 35, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-ExtraBold.ttf", 35))));
        INSTANCE.setFontExtraBold40((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Extrabold", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-ExtraBold.ttf", 40))));
        INSTANCE.setFontBold180((GameFontRenderer)INSTANCE.register(new FontInfo("Outfit Bold", 180, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Outfit-Bold.ttf", 180))));
        INSTANCE.setGoogleSansBold35((GameFontRenderer)INSTANCE.register(new FontInfo("Google Sans Bold", 35, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Google_Sans_Bold.otf", 35))));
        INSTANCE.setGoogleSansBold40((GameFontRenderer)INSTANCE.register(new FontInfo("Google Sans Bold", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Google_Sans_Bold.otf", 40))));
        INSTANCE.setGoogleSansBold180((GameFontRenderer)INSTANCE.register(new FontInfo("Google Sans Bold", 180, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("Google_Sans_Bold.otf", 180))));
        INSTANCE.setFontProductSans35((GameFontRenderer)INSTANCE.register(new FontInfo("ProductSans", 35, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("ProductSans-Bold.ttf", 35))));
        INSTANCE.setFontProductSans40((GameFontRenderer)INSTANCE.register(new FontInfo("ProductSans", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("ProductSans-Bold.ttf", 40))));
        INSTANCE.setFontProductSans45((GameFontRenderer)INSTANCE.register(new FontInfo("ProductSans", 45, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("ProductSans-Bold.ttf", 45))));
        INSTANCE.setFontAugustus40((GameFontRenderer)INSTANCE.register(new FontInfo("Augustus", 40, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("augs.ttf", 40))));
        INSTANCE.setFontAugustus64((GameFontRenderer)INSTANCE.register(new FontInfo("Augustus", 64, false, 4, null), (FontRenderer)INSTANCE.asGameFontRenderer(INSTANCE.getFontFromResource("augs.ttf", 64))));
        INSTANCE.loadCustomFonts();
        long time = System.currentTimeMillis() - start$iv;
        ClientUtils.INSTANCE.getLOGGER().info("Loaded " + FontsKt.access$getFONT_REGISTRY$p().size() + " fonts in " + time + "ms");
    }

    private final void loadCustomFonts() {
        FontsKt.access$getFONT_REGISTRY$p().keySet().removeIf(arg_0 -> Fonts.loadCustomFonts$lambda$5(Fonts::loadCustomFonts$lambda$4, arg_0));
        Iterable $this$forEach$iv = this.getCustomFontInfoList();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            CustomFontInfo it = (CustomFontInfo)element$iv;
            boolean bl = false;
            INSTANCE.registerCustomAWTFont(it, false);
        }
    }

    @NotNull
    public final FontRenderer getFontRenderer(@NotNull String name, int size) {
        FontRenderer fontRenderer;
        Object v2;
        block1: {
            Intrinsics.checkNotNullParameter(name, "name");
            Set set = FontsKt.access$getFONT_REGISTRY$p().entrySet();
            Intrinsics.checkNotNullExpressionValue(set, "<get-entries>(...)");
            Iterable $this$firstOrNull$iv = set;
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                Map.Entry entry = (Map.Entry)element$iv;
                boolean bl = false;
                Intrinsics.checkNotNull(entry);
                Object k = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(k, "component1(...)");
                FontInfo fontInfo = (FontInfo)k;
                if (!(fontInfo.getSize() == size && StringsKt.equals(fontInfo.getName(), name, true))) continue;
                v2 = element$iv;
                break block1;
            }
            v2 = null;
        }
        Map.Entry entry = v2;
        return entry != null && (fontRenderer = (FontRenderer)entry.getValue()) != null ? fontRenderer : this.getMinecraftFont();
    }

    @Nullable
    public final FontInfo getFontDetails(@NotNull FontRenderer fontRenderer) {
        Object v1;
        block1: {
            Intrinsics.checkNotNullParameter(fontRenderer, "fontRenderer");
            Set set = FontsKt.access$getFONT_REGISTRY$p().keySet();
            Intrinsics.checkNotNullExpressionValue(set, "<get-keys>(...)");
            Iterable $this$firstOrNull$iv = set;
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                FontInfo it = (FontInfo)element$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual(FontsKt.access$getFONT_REGISTRY$p().get(it), fontRenderer)) continue;
                v1 = element$iv;
                break block1;
            }
            v1 = null;
        }
        return v1;
    }

    @NotNull
    public final List<FontRenderer> getFonts() {
        Collection collection = FontsKt.access$getFONT_REGISTRY$p().values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        return CollectionsKt.toList(collection);
    }

    @NotNull
    public final Map<FontInfo, FontRenderer> getCustomFonts() {
        Map $this$filterKeys$iv = FontsKt.access$getFONT_REGISTRY$p();
        boolean $i$f$filterKeys = false;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $this$filterKeys$iv.entrySet()) {
            FontInfo it = (FontInfo)entry$iv.getKey();
            boolean bl = false;
            if (!it.isCustom()) continue;
            result$iv.put(entry$iv.getKey(), entry$iv.getValue());
        }
        return result$iv;
    }

    @Nullable
    public final CustomFontInfo removeCustomFont(@NotNull FontInfo fontInfo) {
        CustomFontInfo customFontInfo;
        Object v0;
        block4: {
            Intrinsics.checkNotNullParameter(fontInfo, "fontInfo");
            if (!fontInfo.isCustom()) {
                return null;
            }
            FontsKt.access$getFONT_REGISTRY$p().remove(fontInfo);
            Iterable $this$firstOrNull$iv = this.getCustomFontInfoList();
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                CustomFontInfo it = (CustomFontInfo)element$iv;
                boolean bl = false;
                if (!(Intrinsics.areEqual(it.getName(), fontInfo.getName()) && it.getFontSize() == fontInfo.getSize())) continue;
                v0 = element$iv;
                break block4;
            }
            v0 = null;
        }
        CustomFontInfo customFontInfo2 = v0;
        if (customFontInfo2 != null) {
            CustomFontInfo customFontInfo3;
            CustomFontInfo it = customFontInfo3 = customFontInfo2;
            boolean bl = false;
            INSTANCE.setCustomFontInfoList(CollectionsKt.minus((Iterable)INSTANCE.getCustomFontInfoList(), it));
            customFontInfo = customFontInfo3;
        } else {
            customFontInfo = null;
        }
        return customFontInfo;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final Font getFontFromFileOrNull(String file, int size) {
        Object object;
        try {
            Font font;
            object = new FileInputStream(new File(FileManager.INSTANCE.getFontsDir(), file));
            Throwable throwable = null;
            try {
                FileInputStream inputStream2 = (FileInputStream)object;
                boolean bl = false;
                font = Font.createFont(0, inputStream2).deriveFont(0, size);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally((Closeable)object, throwable);
            }
            object = font;
        }
        catch (Exception e2) {
            ClientUtils.INSTANCE.getLOGGER().warn("Exception during loading font[name=" + file + ", size=" + size + "]", (Throwable)e2);
            object = null;
        }
        return object;
    }

    private final Font getFontFromFile(String file, int size) {
        Font font = this.getFontFromFileOrNull(file, size);
        if (font == null) {
            font = new Font("default", 0, size);
        }
        return font;
    }

    private final GameFontRenderer asGameFontRenderer(Font $this$asGameFontRenderer) {
        return new GameFontRenderer($this$asGameFontRenderer);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final FontRenderer minecraftFont_delegate$lambda$2() {
        return Fonts.INSTANCE.getMc().fontRendererObj;
    }

    private static final boolean loadCustomFonts$lambda$4(FontInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isCustom();
    }

    private static final boolean loadCustomFonts$lambda$5(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }
}

