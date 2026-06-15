/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002\u00a2\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a)\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\f"}, d2={"CompletableDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "T", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/CompletableDeferred;", "parent", "Lkotlinx/coroutines/Job;", "completeWith", "", "result", "Lkotlin/Result;", "(Lkotlinx/coroutines/CompletableDeferred;Ljava/lang/Object;)Z", "kotlinx-coroutines-core"})
@SourceDebugExtension(value={"SMAP\nCompletableDeferred.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletableDeferred.kt\nkotlinx/coroutines/CompletableDeferredKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class CompletableDeferredKt {
    public static final <T> boolean completeWith(@NotNull CompletableDeferred<T> $this$completeWith, @NotNull Object result2) {
        boolean bl;
        Object object = result2;
        Throwable throwable = Result.exceptionOrNull-impl(object);
        if (throwable == null) {
            Object it = object;
            boolean bl2 = false;
            bl = $this$completeWith.complete(it);
        } else {
            Throwable it = throwable;
            boolean bl3 = false;
            bl = $this$completeWith.completeExceptionally(it);
        }
        return bl;
    }

    @NotNull
    public static final <T> CompletableDeferred<T> CompletableDeferred(@Nullable Job parent) {
        return new CompletableDeferredImpl(parent);
    }

    public static /* synthetic */ CompletableDeferred CompletableDeferred$default(Job job, int n, Object object) {
        if ((n & 1) != 0) {
            job = null;
        }
        return CompletableDeferredKt.CompletableDeferred(job);
    }

    @NotNull
    public static final <T> CompletableDeferred<T> CompletableDeferred(T value) {
        CompletableDeferredImpl<T> completableDeferredImpl;
        CompletableDeferredImpl<T> $this$CompletableDeferred_u24lambda_u242 = completableDeferredImpl = new CompletableDeferredImpl<T>(null);
        boolean bl = false;
        $this$CompletableDeferred_u24lambda_u242.complete(value);
        return completableDeferredImpl;
    }
}

