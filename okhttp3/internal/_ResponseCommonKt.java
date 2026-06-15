/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.UnreadableResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002\u001a\u001a\u0010\u0010\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e\u001a\u0012\u0010\u0013\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015\u001a\u0014\u0010\u0016\u001a\u00020\u0011*\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u001a\n\u0010\u0018\u001a\u00020\f*\u00020\u0002\u001a\u0012\u0010\u0019\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b\u001a \u0010\u001c\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eH\u0007\u001a\u001a\u0010\u001c\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e\u001a\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\u001e\u001a\u00020\u0011*\u00020\u00112\u0006\u0010 \u001a\u00020!\u001a\u0012\u0010\"\u001a\u00020\u0011*\u00020\u00112\u0006\u0010#\u001a\u00020\u000e\u001a\u0014\u0010$\u001a\u00020\u0011*\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\u0002\u001a\n\u0010&\u001a\u00020\u0011*\u00020\u0002\u001a\u0012\u0010'\u001a\u00020\u0015*\u00020\u00022\u0006\u0010(\u001a\u00020)\u001a\u0014\u0010*\u001a\u00020\u0011*\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010\u0002\u001a\u0012\u0010,\u001a\u00020\u0011*\u00020\u00112\u0006\u0010-\u001a\u00020.\u001a\u0012\u0010/\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u00100\u001a\u00020\u0011*\u00020\u00112\u0006\u00101\u001a\u000202\u001a\n\u00103\u001a\u00020\u000e*\u00020\u0002\u001a\u0018\u00104\u001a\u00020\u0011*\u00020\u00112\f\u00105\u001a\b\u0012\u0004\u0012\u00020!06\u001a\n\u00107\u001a\u00020\u0002*\u00020\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\u0006*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\b\u00a8\u00068"}, d2={"commonCacheControl", "Lokhttp3/CacheControl;", "Lokhttp3/Response;", "getCommonCacheControl", "(Lokhttp3/Response;)Lokhttp3/CacheControl;", "commonIsRedirect", "", "getCommonIsRedirect", "(Lokhttp3/Response;)Z", "commonIsSuccessful", "getCommonIsSuccessful", "checkSupportResponse", "", "name", "", "response", "commonAddHeader", "Lokhttp3/Response$Builder;", "value", "commonBody", "body", "Lokhttp3/ResponseBody;", "commonCacheResponse", "cacheResponse", "commonClose", "commonCode", "code", "", "commonHeader", "defaultValue", "commonHeaders", "", "headers", "Lokhttp3/Headers;", "commonMessage", "message", "commonNetworkResponse", "networkResponse", "commonNewBuilder", "commonPeekBody", "byteCount", "", "commonPriorResponse", "priorResponse", "commonProtocol", "protocol", "Lokhttp3/Protocol;", "commonRemoveHeader", "commonRequest", "request", "Lokhttp3/Request;", "commonToString", "commonTrailers", "trailersFn", "Lkotlin/Function0;", "stripBody", "okhttp"})
@SourceDebugExtension(value={"SMAP\n-ResponseCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 -ResponseCommon.kt\nokhttp3/internal/_ResponseCommonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
public final class _ResponseCommonKt {
    @NotNull
    public static final Response stripBody(@NotNull Response $this$stripBody) {
        Intrinsics.checkNotNullParameter($this$stripBody, "<this>");
        return $this$stripBody.newBuilder().body(new UnreadableResponseBody($this$stripBody.body().contentType(), $this$stripBody.body().contentLength())).build();
    }

    public static final boolean getCommonIsSuccessful(@NotNull Response $this$commonIsSuccessful) {
        Intrinsics.checkNotNullParameter($this$commonIsSuccessful, "<this>");
        int n = $this$commonIsSuccessful.code();
        return 200 <= n ? n < 300 : false;
    }

    @NotNull
    public static final List<String> commonHeaders(@NotNull Response $this$commonHeaders, @NotNull String name) {
        Intrinsics.checkNotNullParameter($this$commonHeaders, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return $this$commonHeaders.headers().values(name);
    }

    @JvmOverloads
    @Nullable
    public static final String commonHeader(@NotNull Response $this$commonHeader, @NotNull String name, @Nullable String defaultValue) {
        Intrinsics.checkNotNullParameter($this$commonHeader, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        String string = $this$commonHeader.headers().get(name);
        if (string == null) {
            string = defaultValue;
        }
        return string;
    }

    @NotNull
    public static final ResponseBody commonPeekBody(@NotNull Response $this$commonPeekBody, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter($this$commonPeekBody, "<this>");
        BufferedSource peeked = $this$commonPeekBody.body().source().peek();
        Buffer buffer = new Buffer();
        peeked.request(byteCount);
        buffer.write(peeked, Math.min(byteCount, peeked.getBuffer().size()));
        return ResponseBody.Companion.create(buffer, $this$commonPeekBody.body().contentType(), buffer.size());
    }

    @NotNull
    public static final Response.Builder commonNewBuilder(@NotNull Response $this$commonNewBuilder) {
        Intrinsics.checkNotNullParameter($this$commonNewBuilder, "<this>");
        return new Response.Builder($this$commonNewBuilder);
    }

    public static final boolean getCommonIsRedirect(@NotNull Response $this$commonIsRedirect) {
        boolean bl;
        Intrinsics.checkNotNullParameter($this$commonIsRedirect, "<this>");
        switch ($this$commonIsRedirect.code()) {
            case 300: 
            case 301: 
            case 302: 
            case 303: 
            case 307: 
            case 308: {
                bl = true;
                break;
            }
            default: {
                bl = false;
            }
        }
        return bl;
    }

    @NotNull
    public static final CacheControl getCommonCacheControl(@NotNull Response $this$commonCacheControl) {
        Intrinsics.checkNotNullParameter($this$commonCacheControl, "<this>");
        CacheControl result2 = $this$commonCacheControl.getLazyCacheControl$okhttp();
        if (result2 == null) {
            result2 = CacheControl.Companion.parse($this$commonCacheControl.headers());
            $this$commonCacheControl.setLazyCacheControl$okhttp(result2);
        }
        return result2;
    }

    public static final void commonClose(@NotNull Response $this$commonClose) {
        Intrinsics.checkNotNullParameter($this$commonClose, "<this>");
        $this$commonClose.body().close();
    }

    @NotNull
    public static final String commonToString(@NotNull Response $this$commonToString) {
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        return "Response{protocol=" + (Object)((Object)$this$commonToString.protocol()) + ", code=" + $this$commonToString.code() + ", message=" + $this$commonToString.message() + ", url=" + $this$commonToString.request().url() + '}';
    }

    @NotNull
    public static final Response.Builder commonRequest(@NotNull Response.Builder $this$commonRequest, @NotNull Request request) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonRequest, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        Response.Builder $this$commonRequest_u24lambda_u240 = builder = $this$commonRequest;
        boolean bl = false;
        $this$commonRequest_u24lambda_u240.setRequest$okhttp(request);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonProtocol(@NotNull Response.Builder $this$commonProtocol, @NotNull Protocol protocol) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonProtocol, "<this>");
        Intrinsics.checkNotNullParameter((Object)protocol, "protocol");
        Response.Builder $this$commonProtocol_u24lambda_u241 = builder = $this$commonProtocol;
        boolean bl = false;
        $this$commonProtocol_u24lambda_u241.setProtocol$okhttp(protocol);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonCode(@NotNull Response.Builder $this$commonCode, int code) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonCode, "<this>");
        Response.Builder $this$commonCode_u24lambda_u242 = builder = $this$commonCode;
        boolean bl = false;
        $this$commonCode_u24lambda_u242.setCode$okhttp(code);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonMessage(@NotNull Response.Builder $this$commonMessage, @NotNull String message) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonMessage, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        Response.Builder $this$commonMessage_u24lambda_u243 = builder = $this$commonMessage;
        boolean bl = false;
        $this$commonMessage_u24lambda_u243.setMessage$okhttp(message);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonHeader(@NotNull Response.Builder $this$commonHeader, @NotNull String name, @NotNull String value) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonHeader, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Response.Builder $this$commonHeader_u24lambda_u244 = builder = $this$commonHeader;
        boolean bl = false;
        $this$commonHeader_u24lambda_u244.getHeaders$okhttp().set(name, value);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonAddHeader(@NotNull Response.Builder $this$commonAddHeader, @NotNull String name, @NotNull String value) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonAddHeader, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Response.Builder $this$commonAddHeader_u24lambda_u245 = builder = $this$commonAddHeader;
        boolean bl = false;
        $this$commonAddHeader_u24lambda_u245.getHeaders$okhttp().add(name, value);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonRemoveHeader(@NotNull Response.Builder $this$commonRemoveHeader, @NotNull String name) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonRemoveHeader, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Response.Builder $this$commonRemoveHeader_u24lambda_u246 = builder = $this$commonRemoveHeader;
        boolean bl = false;
        $this$commonRemoveHeader_u24lambda_u246.getHeaders$okhttp().removeAll(name);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonHeaders(@NotNull Response.Builder $this$commonHeaders, @NotNull Headers headers2) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonHeaders, "<this>");
        Intrinsics.checkNotNullParameter(headers2, "headers");
        Response.Builder $this$commonHeaders_u24lambda_u247 = builder = $this$commonHeaders;
        boolean bl = false;
        $this$commonHeaders_u24lambda_u247.setHeaders$okhttp(headers2.newBuilder());
        return builder;
    }

    @NotNull
    public static final Response.Builder commonTrailers(@NotNull Response.Builder $this$commonTrailers, @NotNull Function0<Headers> trailersFn2) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonTrailers, "<this>");
        Intrinsics.checkNotNullParameter(trailersFn2, "trailersFn");
        Response.Builder $this$commonTrailers_u24lambda_u248 = builder = $this$commonTrailers;
        boolean bl = false;
        $this$commonTrailers_u24lambda_u248.setTrailersFn$okhttp(trailersFn2);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonBody(@NotNull Response.Builder $this$commonBody, @NotNull ResponseBody body) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonBody, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        Response.Builder $this$commonBody_u24lambda_u249 = builder = $this$commonBody;
        boolean bl = false;
        $this$commonBody_u24lambda_u249.setBody$okhttp(body);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonNetworkResponse(@NotNull Response.Builder $this$commonNetworkResponse, @Nullable Response networkResponse) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonNetworkResponse, "<this>");
        Response.Builder $this$commonNetworkResponse_u24lambda_u2410 = builder = $this$commonNetworkResponse;
        boolean bl = false;
        _ResponseCommonKt.checkSupportResponse("networkResponse", networkResponse);
        $this$commonNetworkResponse_u24lambda_u2410.setNetworkResponse$okhttp(networkResponse);
        return builder;
    }

    @NotNull
    public static final Response.Builder commonCacheResponse(@NotNull Response.Builder $this$commonCacheResponse, @Nullable Response cacheResponse) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonCacheResponse, "<this>");
        Response.Builder $this$commonCacheResponse_u24lambda_u2411 = builder = $this$commonCacheResponse;
        boolean bl = false;
        _ResponseCommonKt.checkSupportResponse("cacheResponse", cacheResponse);
        $this$commonCacheResponse_u24lambda_u2411.setCacheResponse$okhttp(cacheResponse);
        return builder;
    }

    private static final void checkSupportResponse(String name, Response response) {
        Response response2 = response;
        if (response2 != null) {
            Response response3;
            Response $this$checkSupportResponse_u24lambda_u2415 = response3 = response2;
            boolean bl = false;
            if (!($this$checkSupportResponse_u24lambda_u2415.networkResponse() == null)) {
                boolean $i$a$-require-_ResponseCommonKt$checkSupportResponse$1$42 = false;
                String $i$a$-require-_ResponseCommonKt$checkSupportResponse$1$42 = name + ".networkResponse != null";
                throw new IllegalArgumentException($i$a$-require-_ResponseCommonKt$checkSupportResponse$1$42.toString());
            }
            if (!($this$checkSupportResponse_u24lambda_u2415.cacheResponse() == null)) {
                boolean $i$a$-require-_ResponseCommonKt$checkSupportResponse$1$52 = false;
                String $i$a$-require-_ResponseCommonKt$checkSupportResponse$1$52 = name + ".cacheResponse != null";
                throw new IllegalArgumentException($i$a$-require-_ResponseCommonKt$checkSupportResponse$1$52.toString());
            }
            if (!($this$checkSupportResponse_u24lambda_u2415.priorResponse() == null)) {
                boolean bl2 = false;
                String string = name + ".priorResponse != null";
                throw new IllegalArgumentException(string.toString());
            }
        }
    }

    @NotNull
    public static final Response.Builder commonPriorResponse(@NotNull Response.Builder $this$commonPriorResponse, @Nullable Response priorResponse) {
        Response.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonPriorResponse, "<this>");
        Response.Builder $this$commonPriorResponse_u24lambda_u2416 = builder = $this$commonPriorResponse;
        boolean bl = false;
        $this$commonPriorResponse_u24lambda_u2416.setPriorResponse$okhttp(priorResponse);
        return builder;
    }
}

