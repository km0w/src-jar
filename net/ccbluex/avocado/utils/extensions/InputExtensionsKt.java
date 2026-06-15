/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.MovementInput;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\"\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005\"\u0015\u0010\u0006\u001a\u00020\u0004*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005\u00a8\u0006\u0007"}, d2={"reset", "", "Lnet/minecraft/util/MovementInput;", "isSideways", "", "(Lnet/minecraft/util/MovementInput;)Z", "isMoving", "Avocado"})
public final class InputExtensionsKt {
    public static final void reset(@NotNull MovementInput $this$reset) {
        Intrinsics.checkNotNullParameter($this$reset, "<this>");
        $this$reset.moveForward = 0.0f;
        $this$reset.moveStrafe = 0.0f;
        $this$reset.jump = false;
        $this$reset.sneak = false;
    }

    public static final boolean isSideways(@NotNull MovementInput $this$isSideways) {
        Intrinsics.checkNotNullParameter($this$isSideways, "<this>");
        return !($this$isSideways.moveForward == 0.0f) && !($this$isSideways.moveStrafe == 0.0f);
    }

    public static final boolean isMoving(@NotNull MovementInput $this$isMoving) {
        Intrinsics.checkNotNullParameter($this$isMoving, "<this>");
        return !($this$isMoving.moveForward == 0.0f) || !($this$isMoving.moveStrafe == 0.0f);
    }
}

