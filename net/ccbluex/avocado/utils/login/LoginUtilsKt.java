/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.login;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"intoMinecraftSession", "Lnet/minecraft/util/Session;", "Lme/liuli/elixir/compat/Session;", "Avocado"})
public final class LoginUtilsKt {
    @NotNull
    public static final Session intoMinecraftSession(@NotNull me.liuli.elixir.compat.Session $this$intoMinecraftSession) {
        Intrinsics.checkNotNullParameter($this$intoMinecraftSession, "<this>");
        return new Session($this$intoMinecraftSession.getUsername(), $this$intoMinecraftSession.getUuid(), $this$intoMinecraftSession.getToken(), $this$intoMinecraftSession.getType());
    }
}

