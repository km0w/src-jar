/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002\u00a8\u0006\u0002"}, d2={"repr", "", "kotlinx-coroutines-core"})
public final class DebugProbesImplKt {
    private static final String repr(String $this$repr) {
        StringBuilder stringBuilder;
        StringBuilder $this$repr_u24lambda_u240 = stringBuilder = new StringBuilder();
        boolean bl = false;
        $this$repr_u24lambda_u240.append('\"');
        int n = $this$repr.length();
        for (int j = 0; j < n; ++j) {
            char c2 = $this$repr.charAt(j);
            char c3 = c2;
            if (c3 == '\"') {
                $this$repr_u24lambda_u240.append("\\\"");
                continue;
            }
            if (c3 == '\\') {
                $this$repr_u24lambda_u240.append("\\\\");
                continue;
            }
            if (c3 == '\b') {
                $this$repr_u24lambda_u240.append("\\b");
                continue;
            }
            if (c3 == '\n') {
                $this$repr_u24lambda_u240.append("\\n");
                continue;
            }
            if (c3 == '\r') {
                $this$repr_u24lambda_u240.append("\\r");
                continue;
            }
            if (c3 == '\t') {
                $this$repr_u24lambda_u240.append("\\t");
                continue;
            }
            $this$repr_u24lambda_u240.append(c2);
        }
        $this$repr_u24lambda_u240.append('\"');
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final /* synthetic */ String access$repr(String $receiver) {
        return DebugProbesImplKt.repr($receiver);
    }
}

