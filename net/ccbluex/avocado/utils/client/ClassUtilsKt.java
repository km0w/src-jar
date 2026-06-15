/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2={"debugString", "", "", "getDebugString", "(Ljava/lang/Object;)Ljava/lang/String;", "Avocado"})
public final class ClassUtilsKt {
    @NotNull
    public static final String getDebugString(@NotNull Object $this$debugString) {
        Intrinsics.checkNotNullParameter($this$debugString, "<this>");
        Field[] fieldArray = $this$debugString.getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(fieldArray, "getDeclaredFields(...)");
        return ArraysKt.joinToString$default(fieldArray, (CharSequence)", ", (CharSequence)($this$debugString.getClass().getSimpleName() + "("), (CharSequence)")", 0, null, arg_0 -> ClassUtilsKt._get_debugString_$lambda$0($this$debugString, arg_0), 24, null);
    }

    private static final CharSequence _get_debugString_$lambda$0(Object $this_debugString, Field property) {
        property.setAccessible(true);
        String name = property.getName();
        Object value = property.get($this_debugString);
        return name + "=" + value;
    }
}

