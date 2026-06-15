/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.font.FontInfo;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.io.JsonObjectBuilder;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0014J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013R\u0011\u0010\u000f\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/config/FontValue;", "Lnet/ccbluex/avocado/config/Value;", "Lnet/minecraft/client/gui/FontRenderer;", "name", "", "value", "<init>", "(Ljava/lang/String;Lnet/minecraft/client/gui/FontRenderer;)V", "toJson", "Lcom/google/gson/JsonElement;", "fromJsonF", "element", "toText", "fromTextF", "text", "displayName", "getDisplayName", "()Ljava/lang/String;", "next", "", "previous", "Avocado"})
@SourceDebugExtension(value={"SMAP\nValues.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/FontValue\n+ 2 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n*L\n1#1,457:1\n71#2:458\n*S KotlinDebug\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/FontValue\n*L\n236#1:458\n*E\n"})
public final class FontValue
extends Value<FontRenderer> {
    public FontValue(@NotNull String name, @NotNull FontRenderer value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        super(name, value, null, null, 12, null);
    }

    @Override
    @Nullable
    public JsonElement toJson() {
        JsonObjectBuilder jsonObjectBuilder;
        FontInfo fontInfo = Fonts.INSTANCE.getFontDetails((FontRenderer)this.getValue());
        if (fontInfo == null) {
            return null;
        }
        FontInfo fontDetails = fontInfo;
        boolean $i$f$json = false;
        JsonObjectBuilder $this$toJson_u24lambda_u240 = jsonObjectBuilder = new JsonObjectBuilder();
        boolean bl = false;
        $this$toJson_u24lambda_u240.to("fontName", fontDetails.getName());
        $this$toJson_u24lambda_u240.to("fontSize", fontDetails.getSize());
        return jsonObjectBuilder.build();
    }

    @Override
    @Nullable
    protected FontRenderer fromJsonF(@NotNull JsonElement element) {
        FontRenderer fontRenderer;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element instanceof JsonObject) {
            String string = ((JsonObject)element).get("fontName").getAsString();
            Intrinsics.checkNotNullExpressionValue(string, "getAsString(...)");
            fontRenderer = Fonts.INSTANCE.getFontRenderer(string, ((JsonObject)element).get("fontSize").getAsInt());
        } else {
            fontRenderer = null;
        }
        return fontRenderer;
    }

    @Override
    @NotNull
    public String toText() {
        return this.getDisplayName();
    }

    @Override
    @Nullable
    protected FontRenderer fromTextF(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return null;
    }

    @NotNull
    public final String getDisplayName() {
        Object object;
        block3: {
            block5: {
                FontRenderer cur;
                block4: {
                    block2: {
                        cur = (FontRenderer)this.getValue();
                        if (!(cur instanceof GameFontRenderer)) break block2;
                        object = ((GameFontRenderer)cur).getDefaultFont().getFont().getName() + " - " + ((GameFontRenderer)cur).getDefaultFont().getFont().getSize();
                        break block3;
                    }
                    if (!Intrinsics.areEqual(cur, Fonts.INSTANCE.getMinecraftFont())) break block4;
                    object = "Minecraft";
                    break block3;
                }
                FontInfo fontInfo = Fonts.INSTANCE.getFontDetails(cur);
                object = fontInfo;
                if (object == null) break block5;
                Object it = object;
                boolean bl = false;
                String string = ((FontInfo)it).getName() + (String)(((FontInfo)it).getSize() != -1 ? " - " + ((FontInfo)it).getSize() : "");
                object = string;
                if (string != null) break block3;
            }
            object = "Unknown";
        }
        return "Font: " + (String)object;
    }

    public final void next() {
        List<FontRenderer> fonts = Fonts.INSTANCE.getFonts();
        this.setValue(fonts.get((fonts.indexOf(this.getValue()) + 1) % fonts.size()));
    }

    public final void previous() {
        List<FontRenderer> fonts = Fonts.INSTANCE.getFonts();
        this.setValue(fonts.get((fonts.indexOf(this.getValue()) - 1 + fonts.size()) % fonts.size()));
    }
}

