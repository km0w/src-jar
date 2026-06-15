/*
 * Decompiled with CFR 0.152.
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\b"}, d2={"WhileSubscribed", "Lkotlinx/coroutines/flow/SharingStarted;", "Lkotlinx/coroutines/flow/SharingStarted$Companion;", "stopTimeout", "Lkotlin/time/Duration;", "replayExpiration", "WhileSubscribed-5qebJ5I", "(Lkotlinx/coroutines/flow/SharingStarted$Companion;JJ)Lkotlinx/coroutines/flow/SharingStarted;", "kotlinx-coroutines-core"})
public final class SharingStartedKt {
    @NotNull
    public static final SharingStarted WhileSubscribed-5qebJ5I(@NotNull SharingStarted.Companion $this$WhileSubscribed_u2d5qebJ5I, long stopTimeout, long replayExpiration) {
        return new StartedWhileSubscribed(Duration.getInWholeMilliseconds-impl(stopTimeout), Duration.getInWholeMilliseconds-impl(replayExpiration));
    }

    public static /* synthetic */ SharingStarted WhileSubscribed-5qebJ5I$default(SharingStarted.Companion companion, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            l = Duration.Companion.getZERO-UwyO8pc();
        }
        if ((n & 2) != 0) {
            l2 = Duration.Companion.getINFINITE-UwyO8pc();
        }
        return SharingStartedKt.WhileSubscribed-5qebJ5I(companion, l, l2);
    }
}

