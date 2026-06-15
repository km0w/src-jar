/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.api.Status;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/api/ReportResponse;", "", "status", "Lnet/ccbluex/avocado/api/Status;", "message", "", "<init>", "(Lnet/ccbluex/avocado/api/Status;Ljava/lang/String;)V", "getStatus", "()Lnet/ccbluex/avocado/api/Status;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Avocado"})
public final class ReportResponse {
    @NotNull
    private final Status status;
    @NotNull
    private final String message;

    public ReportResponse(@NotNull Status status, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        this.status = status;
        this.message = message;
    }

    @NotNull
    public final Status getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Status component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final ReportResponse copy(@NotNull Status status, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        return new ReportResponse(status, message);
    }

    public static /* synthetic */ ReportResponse copy$default(ReportResponse reportResponse, Status status, String string, int n, Object object) {
        if ((n & 1) != 0) {
            status = reportResponse.status;
        }
        if ((n & 2) != 0) {
            string = reportResponse.message;
        }
        return reportResponse.copy(status, string);
    }

    @NotNull
    public String toString() {
        return "ReportResponse(status=" + this.status + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = this.status.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportResponse)) {
            return false;
        }
        ReportResponse reportResponse = (ReportResponse)other;
        if (this.status != reportResponse.status) {
            return false;
        }
        return Intrinsics.areEqual(this.message, reportResponse.message);
    }
}

