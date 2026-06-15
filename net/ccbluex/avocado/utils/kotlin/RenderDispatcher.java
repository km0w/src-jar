/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.kotlin;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.util.IThreadListener;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\rj\u0002`\u000eH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/utils/kotlin/RenderDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "mc", "Lnet/minecraft/util/IThreadListener;", "getMc", "()Lnet/minecraft/util/IThreadListener;", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Avocado"})
final class RenderDispatcher
extends CoroutineDispatcher {
    @NotNull
    public static final RenderDispatcher INSTANCE = new RenderDispatcher();
    @NotNull
    private static final IThreadListener mc;

    private RenderDispatcher() {
    }

    @NotNull
    public final IThreadListener getMc() {
        return mc;
    }

    @Override
    public void dispatch(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            if (mc.isCallingFromMinecraftThread()) {
                block.run();
            } else {
                mc.addScheduledTask(block);
            }
        }
        catch (Throwable e2) {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler)context.get(CoroutineExceptionHandler.Key);
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(context, e2);
            }
            throw e2;
        }
    }

    static {
        Minecraft minecraft = Minecraft.getMinecraft();
        Intrinsics.checkNotNullExpressionValue(minecraft, "getMinecraft(...)");
        mc = minecraft;
    }
}

