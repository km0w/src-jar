/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module;

import kotlin.Metadata;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0002"}, d2={"SPLIT_REGEX", "Lkotlin/text/Regex;", "Avocado"})
public final class ModuleKt {
    @NotNull
    private static final Regex SPLIT_REGEX = new Regex("(?<=[a-z])(?=[A-Z])");

    public static final /* synthetic */ Regex access$getSPLIT_REGEX$p() {
        return SPLIT_REGEX;
    }
}

