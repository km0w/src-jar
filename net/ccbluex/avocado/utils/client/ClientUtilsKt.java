/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"chat", "", "message", "", "Avocado"})
public final class ClientUtilsKt {
    public static final void chat(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ClientUtils.INSTANCE.displayChatMessage(message);
    }
}

