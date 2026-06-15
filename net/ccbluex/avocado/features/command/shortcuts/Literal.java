/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.shortcuts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.command.shortcuts.Token;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/features/command/shortcuts/Literal;", "Lnet/ccbluex/avocado/features/command/shortcuts/Token;", "literal", "", "<init>", "(Ljava/lang/String;)V", "getLiteral", "()Ljava/lang/String;", "Avocado"})
public final class Literal
extends Token {
    @NotNull
    private final String literal;

    public Literal(@NotNull String literal) {
        Intrinsics.checkNotNullParameter(literal, "literal");
        this.literal = literal;
    }

    @NotNull
    public final String getLiteral() {
        return this.literal;
    }
}

