/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.config.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0014\u00a8\u0006\u000e"}, d2={"Lnet/ccbluex/avocado/config/TextValue;", "Lnet/ccbluex/avocado/config/Value;", "", "name", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toJson", "Lcom/google/gson/JsonPrimitive;", "fromJsonF", "element", "Lcom/google/gson/JsonElement;", "fromTextF", "text", "Avocado"})
public final class TextValue
extends Value<String> {
    public TextValue(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        super(name, value, null, null, 12, null);
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((String)this.getValue());
    }

    @Override
    @Nullable
    protected String fromJsonF(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return element.isJsonPrimitive() ? element.getAsString() : null;
    }

    @Override
    @NotNull
    protected String fromTextF(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return text;
    }
}

