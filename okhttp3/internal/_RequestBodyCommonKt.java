/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal._UtilCommonKt;
import okio.BufferedSink;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0002\u001a$\u0010\u0006\u001a\u00020\u0002*\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b\u001a\u0014\u0010\u0006\u001a\u00020\u0002*\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a8\u0006\u000e"}, d2={"commonContentLength", "", "Lokhttp3/RequestBody;", "commonIsDuplex", "", "commonIsOneShot", "commonToRequestBody", "", "contentType", "Lokhttp3/MediaType;", "offset", "", "byteCount", "Lokio/ByteString;", "okhttp"})
public final class _RequestBodyCommonKt {
    @NotNull
    public static final RequestBody commonToRequestBody(@NotNull byte[] $this$commonToRequestBody, @Nullable MediaType contentType, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter($this$commonToRequestBody, "<this>");
        _UtilCommonKt.checkOffsetAndCount($this$commonToRequestBody.length, offset, byteCount);
        return new RequestBody(contentType, byteCount, $this$commonToRequestBody, offset){
            final /* synthetic */ MediaType $contentType;
            final /* synthetic */ int $byteCount;
            final /* synthetic */ byte[] $this_commonToRequestBody;
            final /* synthetic */ int $offset;
            {
                this.$contentType = $contentType;
                this.$byteCount = $byteCount;
                this.$this_commonToRequestBody = $receiver;
                this.$offset = $offset;
            }

            @Nullable
            public MediaType contentType() {
                return this.$contentType;
            }

            public long contentLength() {
                return this.$byteCount;
            }

            public void writeTo(@NotNull BufferedSink sink2) {
                Intrinsics.checkNotNullParameter(sink2, "sink");
                sink2.write(this.$this_commonToRequestBody, this.$offset, this.$byteCount);
            }
        };
    }

    public static final long commonContentLength(@NotNull RequestBody $this$commonContentLength) {
        Intrinsics.checkNotNullParameter($this$commonContentLength, "<this>");
        return -1L;
    }

    public static final boolean commonIsDuplex(@NotNull RequestBody $this$commonIsDuplex) {
        Intrinsics.checkNotNullParameter($this$commonIsDuplex, "<this>");
        return false;
    }

    public static final boolean commonIsOneShot(@NotNull RequestBody $this$commonIsOneShot) {
        Intrinsics.checkNotNullParameter($this$commonIsOneShot, "<this>");
        return false;
    }

    @NotNull
    public static final RequestBody commonToRequestBody(@NotNull ByteString $this$commonToRequestBody, @Nullable MediaType contentType) {
        Intrinsics.checkNotNullParameter($this$commonToRequestBody, "<this>");
        return new RequestBody(contentType, $this$commonToRequestBody){
            final /* synthetic */ MediaType $contentType;
            final /* synthetic */ ByteString $this_commonToRequestBody;
            {
                this.$contentType = $contentType;
                this.$this_commonToRequestBody = $receiver;
            }

            @Nullable
            public MediaType contentType() {
                return this.$contentType;
            }

            public long contentLength() {
                return this.$this_commonToRequestBody.size();
            }

            public void writeTo(@NotNull BufferedSink sink2) {
                Intrinsics.checkNotNullParameter(sink2, "sink");
                sink2.write(this.$this_commonToRequestBody);
            }
        };
    }
}

