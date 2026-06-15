/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u00a8\u0006\u0002"}, d2={"toLowerCamelCase", "", "Avocado"})
public final class TextExtensionsKt {
    @NotNull
    public static final String toLowerCamelCase(@NotNull String $this$toLowerCamelCase) {
        char[] cArray;
        Intrinsics.checkNotNullParameter($this$toLowerCamelCase, "<this>");
        char[] cArray2 = $this$toLowerCamelCase.toCharArray();
        Intrinsics.checkNotNullExpressionValue(cArray2, "toCharArray(...)");
        char[] $this$toLowerCamelCase_u24lambda_u240 = cArray = cArray2;
        boolean bl = false;
        $this$toLowerCamelCase_u24lambda_u240[0] = Character.toLowerCase($this$toLowerCamelCase_u24lambda_u240[0]);
        return new String(cArray);
    }
}

