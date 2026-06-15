/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0017\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0014\u00a2\u0006\u0002\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0014\u00a2\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0002J\u0006\u0010\u0012\u001a\u00020\u0002J$\u0010\u0013\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0096\u0002\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/config/BoolValue;", "Lnet/ccbluex/avocado/config/Value;", "", "name", "", "value", "<init>", "(Ljava/lang/String;Z)V", "toJson", "Lcom/google/gson/JsonPrimitive;", "fromJsonF", "element", "Lcom/google/gson/JsonElement;", "(Lcom/google/gson/JsonElement;)Ljava/lang/Boolean;", "fromTextF", "text", "(Ljava/lang/String;)Ljava/lang/Boolean;", "toggle", "isActive", "getValue", "thisRef", "", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Boolean;", "Avocado"})
public final class BoolValue
extends Value<Boolean> {
    public BoolValue(@NotNull String name, boolean value) {
        Intrinsics.checkNotNullParameter(name, "name");
        super(name, value, null, null, 12, null);
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((Boolean)this.getValue());
    }

    @Override
    @Nullable
    protected Boolean fromJsonF(@NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return element.isJsonPrimitive() ? Boolean.valueOf(element.getAsBoolean() || StringsKt.equals(element.getAsString(), "true", true)) : null;
    }

    @Override
    @Nullable
    protected Boolean fromTextF(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        return switch (string) {
            case "t", "yes", "true", "y" -> true;
            case "no", "f", "false", "n" -> false;
            default -> null;
        };
    }

    public final boolean toggle() {
        return Value.set$default(this, (Boolean)this.getValue() == false, false, 2, null);
    }

    public final boolean isActive() {
        return (Boolean)this.getValue() != false && this.shouldRender();
    }

    @Override
    @NotNull
    public Boolean getValue(@Nullable Object thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return (Boolean)super.getValue(thisRef, property) != false && (this.shouldRender() || this.getHidden());
    }
}

