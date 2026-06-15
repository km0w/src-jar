/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.api.Status;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/api/UploadResponse;", "", "status", "Lnet/ccbluex/avocado/api/Status;", "message", "", "token", "<init>", "(Lnet/ccbluex/avocado/api/Status;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Lnet/ccbluex/avocado/api/Status;", "getMessage", "()Ljava/lang/String;", "getToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Avocado"})
public final class UploadResponse {
    @NotNull
    private final Status status;
    @NotNull
    private final String message;
    @NotNull
    private final String token;

    public UploadResponse(@NotNull Status status, @NotNull String message, @NotNull String token2) {
        Intrinsics.checkNotNullParameter((Object)status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(token2, "token");
        this.status = status;
        this.message = message;
        this.token = token2;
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
    public final String getToken() {
        return this.token;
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
    public final String component3() {
        return this.token;
    }

    @NotNull
    public final UploadResponse copy(@NotNull Status status, @NotNull String message, @NotNull String token2) {
        Intrinsics.checkNotNullParameter((Object)status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(token2, "token");
        return new UploadResponse(status, message, token2);
    }

    public static /* synthetic */ UploadResponse copy$default(UploadResponse uploadResponse, Status status, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            status = uploadResponse.status;
        }
        if ((n & 2) != 0) {
            string = uploadResponse.message;
        }
        if ((n & 4) != 0) {
            string2 = uploadResponse.token;
        }
        return uploadResponse.copy(status, string, string2);
    }

    @NotNull
    public String toString() {
        return "UploadResponse(status=" + this.status + ", message=" + this.message + ", token=" + this.token + ")";
    }

    public int hashCode() {
        int result2 = this.status.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + this.token.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadResponse)) {
            return false;
        }
        UploadResponse uploadResponse = (UploadResponse)other;
        if (this.status != uploadResponse.status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.message, uploadResponse.message)) {
            return false;
        }
        return Intrinsics.areEqual(this.token, uploadResponse.token);
    }
}

