/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0013\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0086\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0014J\u0019\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u00a2\u0006\u0002\u0010\fR\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\""}, d2={"Lnet/ccbluex/avocado/config/ListValue;", "Lnet/ccbluex/avocado/config/Value;", "", "name", "values", "", "value", "<init>", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)V", "getValues", "()[Ljava/lang/String;", "setValues", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "validate", "newValue", "openList", "", "getOpenList", "()Z", "setOpenList", "(Z)V", "contains", "string", "toJson", "Lcom/google/gson/JsonPrimitive;", "fromJsonF", "element", "Lcom/google/gson/JsonElement;", "fromTextF", "text", "updateValues", "", "newValues", "Avocado"})
@SourceDebugExtension(value={"SMAP\nValues.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/ListValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,457:1\n1#2:458\n12574#3,2:459\n*S KotlinDebug\n*F\n+ 1 Values.kt\nnet/ccbluex/avocado/config/ListValue\n*L\n319#1:459,2\n*E\n"})
public final class ListValue
extends Value<String> {
    @NotNull
    private String[] values;
    private boolean openList;

    public ListValue(@NotNull String name, @NotNull String[] values2, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values2, "values");
        Intrinsics.checkNotNullParameter(value, "value");
        super(name, value, null, null, 12, null);
        this.values = values2;
    }

    @NotNull
    public final String[] getValues() {
        return this.values;
    }

    public final void setValues(@NotNull String[] stringArray) {
        Intrinsics.checkNotNullParameter(stringArray, "<set-?>");
        this.values = stringArray;
    }

    @Override
    @NotNull
    public String validate(@NotNull String newValue) {
        String string;
        String string2;
        block2: {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            String[] stringArray = this.values;
            int n = stringArray.length;
            for (int j = 0; j < n; ++j) {
                String string3;
                String it = string3 = stringArray[j];
                boolean bl = false;
                if (!StringsKt.equals(it, newValue, true)) continue;
                string2 = string3;
                break block2;
            }
            string2 = string = null;
        }
        if (string2 == null) {
            string = (String)this.getDefault();
        }
        return string;
    }

    public final boolean getOpenList() {
        return this.openList;
    }

    public final void setOpenList(boolean bl) {
        this.openList = bl;
    }

    public final boolean contains(@Nullable String string) {
        boolean bl;
        block1: {
            String[] $this$any$iv = this.values;
            boolean $i$f$any = false;
            int n = $this$any$iv.length;
            for (int j = 0; j < n; ++j) {
                String element$iv;
                String it = element$iv = $this$any$iv[j];
                boolean bl2 = false;
                if (!StringsKt.equals(it, string, true)) continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    @NotNull
    public JsonPrimitive toJson() {
        return new JsonPrimitive((String)this.getValue());
    }

    @Override
    @Nullable
    protected String fromJsonF(@NotNull JsonElement element) {
        String string;
        Intrinsics.checkNotNullParameter(element, "element");
        if (element.isJsonPrimitive()) {
            String string2 = element.getAsString();
            Intrinsics.checkNotNullExpressionValue(string2, "getAsString(...)");
            string = this.validate(string2);
        } else {
            string = null;
        }
        return string;
    }

    @Override
    @Nullable
    protected String fromTextF(@NotNull String text) {
        String string;
        block1: {
            Intrinsics.checkNotNullParameter(text, "text");
            String[] stringArray = this.values;
            int n = stringArray.length;
            for (int j = 0; j < n; ++j) {
                String string2;
                String it = string2 = stringArray[j];
                boolean bl = false;
                if (!StringsKt.equals(it, text, true)) continue;
                string = string2;
                break block1;
            }
            string = null;
        }
        return string;
    }

    public final void updateValues(@NotNull String[] newValues) {
        Intrinsics.checkNotNullParameter(newValues, "newValues");
        this.values = newValues;
    }
}

