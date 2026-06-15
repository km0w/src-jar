/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.ClientUtils;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal._UtilCommonKt;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000Z\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u0001\u001a\u0012\u0010\u000b\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u0001\u001a\u001c\u0010\f\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a\u001e\u0010\u000f\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u001a\u001c\u0010\u0010\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a\u001c\u0010\u0011\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e\u001a&\u0010\u0012\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u001a)\u0010\u0014\u001a\u00020\u0015*\u00020\u00052\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017\u00a2\u0006\u0002\b\u001aH\u0086\b\u00f8\u0001\u0000\u001a\n\u0010\u001b\u001a\u00020\u0018*\u00020\u0018\u001a\u001c\u0010\u001c\u001a\u0004\u0018\u0001H\u001d\"\u0006\b\u0000\u0010\u001d\u0018\u0001*\u00020\tH\u0086\b\u00a2\u0006\u0002\u0010\u001e\u001a\u0012\u0010\u001f\u001a\u00020 *\u00020\t2\u0006\u0010!\u001a\u00020\"\u001a\b\u0010#\u001a\u00020$H\u0002\u001a\b\u0010%\u001a\u00020&H\u0002\u001a\n\u0010'\u001a\u00020(*\u00020(\"\u0011\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006)"}, d2={"DEFAULT_AGENT", "", "getDEFAULT_AGENT", "()Ljava/lang/String;", "HttpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "get", "Lokhttp3/Response;", "url", "head", "post", "body", "Lokhttp3/RequestBody;", "delete", "put", "patch", "request", "method", "newCall", "Lokhttp3/Call;", "requestBlock", "Lkotlin/Function1;", "Lokhttp3/Request$Builder;", "", "Lkotlin/ExtensionFunctionType;", "defaultAgent", "jsonBody", "T", "(Lokhttp3/Response;)Ljava/lang/Object;", "toFile", "", "file", "Ljava/io/File;", "createTrustAllTrustManager", "Ljavax/net/ssl/X509TrustManager;", "createTrustAllSslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "applyBypassHttps", "Lokhttp3/OkHttpClient$Builder;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nHttpUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUtils.kt\nnet/ccbluex/avocado/utils/io/HttpUtilsKt\n+ 2 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n82#1:211\n82#1:212\n82#1:213\n82#1:214\n82#1:215\n82#1:216\n82#1:217\n82#2:218\n1#3:219\n*S KotlinDebug\n*F\n+ 1 HttpUtils.kt\nnet/ccbluex/avocado/utils/io/HttpUtilsKt\n*L\n51#1:211\n55#1:212\n59#1:213\n63#1:214\n67#1:215\n71#1:216\n75#1:217\n88#1:218\n*E\n"})
public final class HttpUtilsKt {
    @NotNull
    private static final String DEFAULT_AGENT = "Avocado/" + Avocado.INSTANCE.getClientVersionText() + " (" + Avocado.INSTANCE.getClientCommit() + ", " + Avocado.INSTANCE.getClientBranch() + ", release, " + System.getProperty("os.name") + ")";
    @NotNull
    private static final OkHttpClient HttpClient = HttpUtilsKt.applyBypassHttps(new OkHttpClient.Builder().connectTimeout(3L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).writeTimeout(15L, TimeUnit.SECONDS).followRedirects(true).followSslRedirects(true)).build();

    @NotNull
    public static final String getDEFAULT_AGENT() {
        return DEFAULT_AGENT;
    }

    @NotNull
    public static final OkHttpClient getHttpClient() {
        return HttpClient;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response get(@NotNull OkHttpClient $this$get, @NotNull String url) {
        void $this$get_u24lambda_u240;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        OkHttpClient $this$newCall$iv = $this$get;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$get_u24lambda_u240.url(url)).get();
        return okHttpClient.newCall(builder.build()).execute();
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response head(@NotNull OkHttpClient $this$head, @NotNull String url) {
        void $this$head_u24lambda_u241;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$head, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        OkHttpClient $this$newCall$iv = $this$head;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$head_u24lambda_u241.url(url)).head();
        return okHttpClient.newCall(builder.build()).execute();
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response post(@NotNull OkHttpClient $this$post, @NotNull String url, @NotNull RequestBody body) {
        void $this$post_u24lambda_u242;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$post, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        OkHttpClient $this$newCall$iv = $this$post;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$post_u24lambda_u242.url(url)).post(body);
        return okHttpClient.newCall(builder.build()).execute();
    }

    public static /* synthetic */ Response post$default(OkHttpClient okHttpClient, String string, RequestBody requestBody, int n, Object object) {
        if ((n & 2) != 0) {
            requestBody = _UtilCommonKt.getCommonEmptyRequestBody();
        }
        return HttpUtilsKt.post(okHttpClient, string, requestBody);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response delete(@NotNull OkHttpClient $this$delete, @NotNull String url, @Nullable RequestBody body) {
        void $this$delete_u24lambda_u243;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$delete, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        OkHttpClient $this$newCall$iv = $this$delete;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$delete_u24lambda_u243.url(url)).delete(body);
        return okHttpClient.newCall(builder.build()).execute();
    }

    public static /* synthetic */ Response delete$default(OkHttpClient okHttpClient, String string, RequestBody requestBody, int n, Object object) {
        if ((n & 2) != 0) {
            requestBody = _UtilCommonKt.getCommonEmptyRequestBody();
        }
        return HttpUtilsKt.delete(okHttpClient, string, requestBody);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response put(@NotNull OkHttpClient $this$put, @NotNull String url, @NotNull RequestBody body) {
        void $this$put_u24lambda_u244;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$put, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        OkHttpClient $this$newCall$iv = $this$put;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$put_u24lambda_u244.url(url)).put(body);
        return okHttpClient.newCall(builder.build()).execute();
    }

    public static /* synthetic */ Response put$default(OkHttpClient okHttpClient, String string, RequestBody requestBody, int n, Object object) {
        if ((n & 2) != 0) {
            requestBody = _UtilCommonKt.getCommonEmptyRequestBody();
        }
        return HttpUtilsKt.put(okHttpClient, string, requestBody);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response patch(@NotNull OkHttpClient $this$patch, @NotNull String url, @NotNull RequestBody body) {
        void $this$patch_u24lambda_u245;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$patch, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        OkHttpClient $this$newCall$iv = $this$patch;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$patch_u24lambda_u245.url(url)).patch(body);
        return okHttpClient.newCall(builder.build()).execute();
    }

    public static /* synthetic */ Response patch$default(OkHttpClient okHttpClient, String string, RequestBody requestBody, int n, Object object) {
        if ((n & 2) != 0) {
            requestBody = _UtilCommonKt.getCommonEmptyRequestBody();
        }
        return HttpUtilsKt.patch(okHttpClient, string, requestBody);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Response request(@NotNull OkHttpClient $this$request, @NotNull String url, @NotNull String method, @Nullable RequestBody body) {
        void $this$request_u24lambda_u246;
        Request.Builder builder;
        Intrinsics.checkNotNullParameter($this$request, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        OkHttpClient $this$newCall$iv = $this$request;
        boolean $i$f$newCall = false;
        Request.Builder builder2 = builder = new Request.Builder();
        OkHttpClient okHttpClient = $this$newCall$iv;
        boolean bl = false;
        HttpUtilsKt.defaultAgent($this$request_u24lambda_u246.url(url)).method(method, body);
        return okHttpClient.newCall(builder.build()).execute();
    }

    public static /* synthetic */ Response request$default(OkHttpClient okHttpClient, String string, String string2, RequestBody requestBody, int n, Object object) {
        if ((n & 4) != 0) {
            requestBody = null;
        }
        return HttpUtilsKt.request(okHttpClient, string, string2, requestBody);
    }

    @NotNull
    public static final Call newCall(@NotNull OkHttpClient $this$newCall, @NotNull Function1<? super Request.Builder, Unit> requestBlock) {
        Intrinsics.checkNotNullParameter($this$newCall, "<this>");
        Intrinsics.checkNotNullParameter(requestBlock, "requestBlock");
        boolean $i$f$newCall = false;
        Request.Builder builder = new Request.Builder();
        requestBlock.invoke(builder);
        return $this$newCall.newCall(builder.build());
    }

    @NotNull
    public static final Request.Builder defaultAgent(@NotNull Request.Builder $this$defaultAgent) {
        Intrinsics.checkNotNullParameter($this$defaultAgent, "<this>");
        return $this$defaultAgent.header("User-Agent", DEFAULT_AGENT);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final /* synthetic */ <T> T jsonBody(Response $this$jsonBody) {
        Object object;
        Intrinsics.checkNotNullParameter($this$jsonBody, "<this>");
        boolean $i$f$jsonBody = false;
        Closeable closeable = $this$jsonBody;
        Throwable throwable = null;
        try {
            Object object2;
            Response it = (Response)closeable;
            boolean bl = false;
            Object object3 = $this$jsonBody;
            try {
                Response $this$jsonBody_u24lambda_u249_u24lambda_u247 = object3;
                boolean bl2 = false;
                Reader $this$decodeJson_u24default$iv = $this$jsonBody_u24lambda_u249_u24lambda_u247.body().charStream();
                Gson gson$iv = FileManager.INSTANCE.getPRETTY_GSON();
                boolean $i$f$decodeJson = false;
                Intrinsics.needClassReification();
                object2 = Result.constructor-impl(gson$iv.fromJson($this$decodeJson_u24default$iv, new TypeToken<T>(){}.getType()));
            }
            catch (Throwable bl2) {
                object2 = Result.constructor-impl(ResultKt.createFailure(bl2));
            }
            object3 = object2;
            Throwable throwable2 = Result.exceptionOrNull-impl(object3);
            if (throwable2 != null) {
                object2 = throwable2;
                Throwable it2 = (Throwable)object2;
                boolean bl3 = false;
                Logger logger = ClientUtils.INSTANCE.getLOGGER();
                Intrinsics.reifiedOperationMarker(4, "T");
                logger.error("[HTTP] Failed to parse JSON body (" + Object.class.getSimpleName() + ")", it2);
            }
            object = Result.isFailure-impl(object3) ? null : object3;
        }
        catch (Throwable throwable3) {
            throwable = throwable3;
            throw throwable3;
        }
        finally {
            InlineMarker.finallyStart(1);
            CloseableKt.closeFinally(closeable, throwable);
            InlineMarker.finallyEnd(1);
        }
        return (T)object;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final long toFile(@NotNull Response $this$toFile, @NotNull File file) {
        long l;
        Intrinsics.checkNotNullParameter($this$toFile, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Closeable closeable = $this$toFile;
        Throwable throwable = null;
        try {
            long l2;
            Response response = (Response)closeable;
            boolean bl = false;
            if (response.isSuccessful()) {
                Closeable closeable2 = Okio.buffer(Okio.sink$default(file, false, 1, null));
                BufferedSource bufferedSource = response.body().source();
                Throwable throwable2 = null;
                try {
                    Sink p0 = (Sink)closeable2;
                    boolean bl2 = false;
                    boolean $i$f$toFile$lambda$10$stub_for_inlining = false;
                    l2 = bufferedSource.readAll(p0);
                }
                catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                }
                finally {
                    CloseableKt.closeFinally(closeable2, throwable2);
                }
            } else {
                throw new IOException("[HTTP] Failed to write Response to File " + file + ", " + response.message());
            }
            l = l2;
        }
        catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        return l;
    }

    private static final X509TrustManager createTrustAllTrustManager() {
        return new X509TrustManager(){

            public void checkClientTrusted(X509Certificate[] chain, String authType) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Intrinsics.checkNotNullParameter(authType, "authType");
            }

            public void checkServerTrusted(X509Certificate[] chain, String authType) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Intrinsics.checkNotNullParameter(authType, "authType");
            }

            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        };
    }

    private static final SSLSocketFactory createTrustAllSslSocketFactory() {
        X509TrustManager[] x509TrustManagerArray = new X509TrustManager[]{HttpUtilsKt.createTrustAllTrustManager()};
        X509TrustManager[] trustAllCerts = x509TrustManagerArray;
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, trustAllCerts, new SecureRandom());
        SSLSocketFactory sSLSocketFactory = sslContext.getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(sSLSocketFactory, "getSocketFactory(...)");
        return sSLSocketFactory;
    }

    @NotNull
    public static final OkHttpClient.Builder applyBypassHttps(@NotNull OkHttpClient.Builder $this$applyBypassHttps) {
        Intrinsics.checkNotNullParameter($this$applyBypassHttps, "<this>");
        return $this$applyBypassHttps.sslSocketFactory(HttpUtilsKt.createTrustAllSslSocketFactory(), HttpUtilsKt.createTrustAllTrustManager()).hostnameVerifier(HttpUtilsKt::applyBypassHttps$lambda$11);
    }

    private static final boolean applyBypassHttps$lambda$11(String string, SSLSession sSLSession) {
        return true;
    }
}

