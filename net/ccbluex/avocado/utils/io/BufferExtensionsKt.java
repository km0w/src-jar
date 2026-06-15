/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"flipSafely", "", "Ljava/nio/ByteBuffer;", "Avocado"})
public final class BufferExtensionsKt {
    public static final void flipSafely(@NotNull ByteBuffer $this$flipSafely) {
        Intrinsics.checkNotNullParameter($this$flipSafely, "<this>");
        try {
            $this$flipSafely.flip();
        }
        catch (Exception ex) {
            try {
                Buffer buffer = ((Buffer)$this$flipSafely).flip();
            }
            catch (Exception any2) {
                any2.printStackTrace();
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}

