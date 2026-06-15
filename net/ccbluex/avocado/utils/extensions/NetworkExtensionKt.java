/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"getFullName", "", "Lnet/minecraft/client/network/NetworkPlayerInfo;", "Avocado"})
public final class NetworkExtensionKt {
    @NotNull
    public static final String getFullName(@NotNull NetworkPlayerInfo $this$getFullName) {
        Intrinsics.checkNotNullParameter($this$getFullName, "<this>");
        if ($this$getFullName.getDisplayName() != null) {
            String string = $this$getFullName.getDisplayName().getFormattedText();
            Intrinsics.checkNotNullExpressionValue(string, "getFormattedText(...)");
            return string;
        }
        ScorePlayerTeam team = $this$getFullName.getPlayerTeam();
        String name = $this$getFullName.getGameProfile().getName();
        Object object = team;
        if (object == null || (object = ((ScorePlayerTeam)object).formatString(name)) == null) {
            Intrinsics.checkNotNull(name);
            object = name;
        }
        return object;
    }
}

