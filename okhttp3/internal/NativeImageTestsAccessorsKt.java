/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Dispatcher;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okio.FileSystem;
import okio.Path;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a\u0018\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\n\u0010\u001a\u001a\u00060\u001bR\u00020\u001cH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u00068@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"(\u0010\u000b\u001a\u00020\n*\u00020\u00012\u0006\u0010\t\u001a\u00020\n8@@@X\u0080\u000e\u00a2\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001d"}, d2={"connectionAccessor", "Lokhttp3/internal/connection/RealConnection;", "Lokhttp3/internal/connection/Exchange;", "getConnectionAccessor", "(Lokhttp3/internal/connection/Exchange;)Lokhttp3/internal/connection/RealConnection;", "exchangeAccessor", "Lokhttp3/Response;", "getExchangeAccessor", "(Lokhttp3/Response;)Lokhttp3/internal/connection/Exchange;", "value", "", "idleAtNsAccessor", "getIdleAtNsAccessor", "(Lokhttp3/internal/connection/RealConnection;)J", "setIdleAtNsAccessor", "(Lokhttp3/internal/connection/RealConnection;J)V", "buildCache", "Lokhttp3/Cache;", "file", "Lokio/Path;", "maxSize", "fileSystem", "Lokio/FileSystem;", "finishedAccessor", "", "Lokhttp3/Dispatcher;", "call", "Lokhttp3/internal/connection/RealCall$AsyncCall;", "Lokhttp3/internal/connection/RealCall;", "okhttp"})
public final class NativeImageTestsAccessorsKt {
    @NotNull
    public static final Cache buildCache(@NotNull Path file, long maxSize, @NotNull FileSystem fileSystem2) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(fileSystem2, "fileSystem");
        return new Cache(fileSystem2, file, maxSize);
    }

    public static final long getIdleAtNsAccessor(@NotNull RealConnection $this$idleAtNsAccessor) {
        Intrinsics.checkNotNullParameter($this$idleAtNsAccessor, "<this>");
        return $this$idleAtNsAccessor.getIdleAtNs();
    }

    public static final void setIdleAtNsAccessor(@NotNull RealConnection $this$idleAtNsAccessor, long value) {
        Intrinsics.checkNotNullParameter($this$idleAtNsAccessor, "<this>");
        $this$idleAtNsAccessor.setIdleAtNs(value);
    }

    @Nullable
    public static final Exchange getExchangeAccessor(@NotNull Response $this$exchangeAccessor) {
        Intrinsics.checkNotNullParameter($this$exchangeAccessor, "<this>");
        return $this$exchangeAccessor.exchange();
    }

    @NotNull
    public static final RealConnection getConnectionAccessor(@NotNull Exchange $this$connectionAccessor) {
        Intrinsics.checkNotNullParameter($this$connectionAccessor, "<this>");
        return $this$connectionAccessor.getConnection$okhttp();
    }

    public static final void finishedAccessor(@NotNull Dispatcher $this$finishedAccessor, @NotNull RealCall.AsyncCall call) {
        Intrinsics.checkNotNullParameter($this$finishedAccessor, "<this>");
        Intrinsics.checkNotNullParameter(call, "call");
        $this$finishedAccessor.finished$okhttp(call);
    }
}

