/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import java.io.Closeable;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okhttp3.internal._UtilCommonKt;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0001H\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\u0001H\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\u0001H\u0000\u001aG\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u000f*\u00020\u00012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u000e0\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u00020\u00130\u0011H\u0080\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014\u001a\u0016\u0010\u0015\u001a\u00020\u0001*\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\u0001*\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0016"}, d2={"commonAsResponseBody", "Lokhttp3/ResponseBody;", "Lokio/BufferedSource;", "contentType", "Lokhttp3/MediaType;", "contentLength", "", "commonByteString", "Lokio/ByteString;", "commonBytes", "", "commonClose", "", "commonConsumeSource", "T", "", "consumer", "Lkotlin/Function1;", "sizeMapper", "", "(Lokhttp3/ResponseBody;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "commonToResponseBody", "okhttp"})
@SourceDebugExtension(value={"SMAP\n-ResponseBodyCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 -ResponseBodyCommon.kt\nokhttp3/internal/_ResponseBodyCommonKt\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,75:1\n37#1,6:76\n43#1,5:105\n37#1,6:110\n43#1,5:139\n66#2:82\n52#2,22:83\n66#2:116\n52#2,22:117\n66#2:144\n52#2,22:145\n*S KotlinDebug\n*F\n+ 1 -ResponseBodyCommon.kt\nokhttp3/internal/_ResponseBodyCommonKt\n*L\n29#1:76,6\n29#1:105,5\n31#1:110,6\n31#1:139,5\n29#1:82\n29#1:83,22\n31#1:116\n31#1:117,22\n42#1:144\n42#1:145,22\n*E\n"})
public final class _ResponseBodyCommonKt {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public static final byte[] commonBytes(@NotNull ResponseBody $this$commonBytes) {
        byte[] bytes$iv;
        byte[] byArray;
        Throwable thrown$iv$iv;
        long contentLength$iv;
        block16: {
            Intrinsics.checkNotNullParameter($this$commonBytes, "<this>");
            ResponseBody $this$commonConsumeSource$iv = $this$commonBytes;
            boolean $i$f$commonConsumeSource = false;
            contentLength$iv = $this$commonConsumeSource$iv.contentLength();
            if (contentLength$iv > Integer.MAX_VALUE) {
                throw new IOException("Cannot buffer entire body for content length: " + contentLength$iv);
            }
            Closeable $this$use$iv$iv = $this$commonConsumeSource$iv.source();
            boolean $i$f$use = false;
            thrown$iv$iv = null;
            try {
                BufferedSource p0 = (BufferedSource)$this$use$iv$iv;
                boolean bl = false;
                byArray = p0.readByteArray();
            }
            catch (Throwable t$iv$iv) {
                try {
                    thrown$iv$iv = t$iv$iv;
                    byArray = null;
                    break block16;
                }
                catch (Throwable throwable) {
                    throw throwable;
                }
                finally {
                    block17: {
                        try {
                            Closeable closeable = $this$use$iv$iv;
                            if (closeable != null) {
                                closeable.close();
                            }
                        }
                        catch (Throwable t$iv$iv2) {
                            if (thrown$iv$iv == null) {
                                thrown$iv$iv = t$iv$iv2;
                                break block17;
                            }
                            ExceptionsKt.addSuppressed(thrown$iv$iv, t$iv$iv2);
                        }
                    }
                }
            }
            try {
                Closeable closeable = $this$use$iv$iv;
                if (closeable != null) {
                    closeable.close();
                }
            }
            catch (Throwable t$iv$iv) {
                thrown$iv$iv = t$iv$iv;
            }
        }
        byte[] result$iv$iv = byArray;
        Throwable throwable = thrown$iv$iv;
        if (throwable != null) {
            throw throwable;
        }
        byte[] it = bytes$iv = result$iv$iv;
        boolean bl = false;
        int size$iv = it.length;
        if (contentLength$iv == -1L) return bytes$iv;
        if (contentLength$iv == (long)size$iv) return bytes$iv;
        throw new IOException("Content-Length (" + contentLength$iv + ") and stream length (" + size$iv + ") disagree");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public static final ByteString commonByteString(@NotNull ResponseBody $this$commonByteString) {
        ByteString bytes$iv;
        ByteString byteString;
        Throwable thrown$iv$iv;
        long contentLength$iv;
        block16: {
            Intrinsics.checkNotNullParameter($this$commonByteString, "<this>");
            ResponseBody $this$commonConsumeSource$iv = $this$commonByteString;
            boolean $i$f$commonConsumeSource = false;
            contentLength$iv = $this$commonConsumeSource$iv.contentLength();
            if (contentLength$iv > Integer.MAX_VALUE) {
                throw new IOException("Cannot buffer entire body for content length: " + contentLength$iv);
            }
            Closeable $this$use$iv$iv = $this$commonConsumeSource$iv.source();
            boolean $i$f$use = false;
            thrown$iv$iv = null;
            try {
                BufferedSource p0 = (BufferedSource)$this$use$iv$iv;
                boolean bl = false;
                byteString = p0.readByteString();
            }
            catch (Throwable t$iv$iv) {
                try {
                    thrown$iv$iv = t$iv$iv;
                    byteString = null;
                    break block16;
                }
                catch (Throwable throwable) {
                    throw throwable;
                }
                finally {
                    block17: {
                        try {
                            Closeable closeable = $this$use$iv$iv;
                            if (closeable != null) {
                                closeable.close();
                            }
                        }
                        catch (Throwable t$iv$iv2) {
                            if (thrown$iv$iv == null) {
                                thrown$iv$iv = t$iv$iv2;
                                break block17;
                            }
                            ExceptionsKt.addSuppressed(thrown$iv$iv, t$iv$iv2);
                        }
                    }
                }
            }
            try {
                Closeable closeable = $this$use$iv$iv;
                if (closeable != null) {
                    closeable.close();
                }
            }
            catch (Throwable t$iv$iv) {
                thrown$iv$iv = t$iv$iv;
            }
        }
        ByteString result$iv$iv = byteString;
        Throwable throwable = thrown$iv$iv;
        if (throwable != null) {
            throw throwable;
        }
        ByteString it = bytes$iv = result$iv$iv;
        boolean bl = false;
        int size$iv = it.size();
        if (contentLength$iv == -1L) return bytes$iv;
        if (contentLength$iv == (long)size$iv) return bytes$iv;
        throw new IOException("Content-Length (" + contentLength$iv + ") and stream length (" + size$iv + ") disagree");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public static final <T> T commonConsumeSource(@NotNull ResponseBody $this$commonConsumeSource, @NotNull Function1<? super BufferedSource, ? extends T> consumer, @NotNull Function1<? super T, Integer> sizeMapper) {
        T t;
        Throwable thrown$iv;
        long contentLength;
        block16: {
            Intrinsics.checkNotNullParameter($this$commonConsumeSource, "<this>");
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(sizeMapper, "sizeMapper");
            boolean $i$f$commonConsumeSource = false;
            contentLength = $this$commonConsumeSource.contentLength();
            if (contentLength > Integer.MAX_VALUE) {
                throw new IOException("Cannot buffer entire body for content length: " + contentLength);
            }
            Closeable $this$use$iv = $this$commonConsumeSource.source();
            boolean $i$f$use = false;
            thrown$iv = null;
            try {
                t = consumer.invoke((BufferedSource)$this$use$iv);
            }
            catch (Throwable t$iv) {
                try {
                    thrown$iv = t$iv;
                    t = null;
                    break block16;
                }
                catch (Throwable throwable) {
                    throw throwable;
                }
                finally {
                    block17: {
                        InlineMarker.finallyStart(1);
                        try {
                            Closeable closeable = $this$use$iv;
                            if (closeable != null) {
                                closeable.close();
                            }
                        }
                        catch (Throwable t$iv2) {
                            if (thrown$iv == null) {
                                thrown$iv = t$iv2;
                                break block17;
                            }
                            ExceptionsKt.addSuppressed(thrown$iv, t$iv2);
                        }
                    }
                    InlineMarker.finallyEnd(1);
                }
            }
            InlineMarker.finallyStart(1);
            try {
                Closeable closeable = $this$use$iv;
                if (closeable != null) {
                    closeable.close();
                }
            }
            catch (Throwable t$iv) {
                thrown$iv = t$iv;
            }
            InlineMarker.finallyEnd(1);
        }
        T result$iv = t;
        Throwable throwable = thrown$iv;
        if (throwable != null) {
            throw throwable;
        }
        T bytes = result$iv;
        int size = ((Number)sizeMapper.invoke(bytes)).intValue();
        if (contentLength == -1L) return bytes;
        if (contentLength == (long)size) return bytes;
        throw new IOException("Content-Length (" + contentLength + ") and stream length (" + size + ") disagree");
    }

    public static final void commonClose(@NotNull ResponseBody $this$commonClose) {
        Intrinsics.checkNotNullParameter($this$commonClose, "<this>");
        _UtilCommonKt.closeQuietly($this$commonClose.source());
    }

    @NotNull
    public static final ResponseBody commonToResponseBody(@NotNull byte[] $this$commonToResponseBody, @Nullable MediaType contentType) {
        Intrinsics.checkNotNullParameter($this$commonToResponseBody, "<this>");
        return ResponseBody.Companion.create(new Buffer().write($this$commonToResponseBody), contentType, $this$commonToResponseBody.length);
    }

    @NotNull
    public static final ResponseBody commonToResponseBody(@NotNull ByteString $this$commonToResponseBody, @Nullable MediaType contentType) {
        Intrinsics.checkNotNullParameter($this$commonToResponseBody, "<this>");
        return ResponseBody.Companion.create(new Buffer().write($this$commonToResponseBody), contentType, $this$commonToResponseBody.size());
    }

    @NotNull
    public static final ResponseBody commonAsResponseBody(@NotNull BufferedSource $this$commonAsResponseBody, @Nullable MediaType contentType, long contentLength) {
        Intrinsics.checkNotNullParameter($this$commonAsResponseBody, "<this>");
        return new ResponseBody(contentType, contentLength, $this$commonAsResponseBody){
            final /* synthetic */ MediaType $contentType;
            final /* synthetic */ long $contentLength;
            final /* synthetic */ BufferedSource $this_commonAsResponseBody;
            {
                this.$contentType = $contentType;
                this.$contentLength = $contentLength;
                this.$this_commonAsResponseBody = $receiver;
            }

            @Nullable
            public MediaType contentType() {
                return this.$contentType;
            }

            public long contentLength() {
                return this.$contentLength;
            }

            @NotNull
            public BufferedSource source() {
                return this.$this_commonAsResponseBody;
            }
        };
    }
}

