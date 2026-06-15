/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.annotation.SuppressLint
 *  org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
 */
package okhttp3;

import android.annotation.SuppressLint;
import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.CookieJar;
import okhttp3.Dispatcher;
import okhttp3.Dns;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0004\u0081\u0001\u0082\u0001B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0003B\u000f\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[J\r\u0010\u0007\u001a\u00020\bH\u0007\u00a2\u0006\u0002\b\\J\u000f\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007\u00a2\u0006\u0002\b]J\r\u0010\r\u001a\u00020\u000eH\u0007\u00a2\u0006\u0002\b^J\r\u0010\u0013\u001a\u00020\u0014H\u0007\u00a2\u0006\u0002\b_J\r\u0010\u0016\u001a\u00020\u000eH\u0007\u00a2\u0006\u0002\b`J\r\u0010\u0017\u001a\u00020\u0018H\u0007\u00a2\u0006\u0002\baJ\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0007\u00a2\u0006\u0002\bbJ\r\u0010\u001e\u001a\u00020\u001fH\u0007\u00a2\u0006\u0002\bcJ\r\u0010!\u001a\u00020\"H\u0007\u00a2\u0006\u0002\bdJ\r\u0010$\u001a\u00020%H\u0007\u00a2\u0006\u0002\beJ\r\u0010'\u001a\u00020(H\u0007\u00a2\u0006\u0002\bfJ\r\u0010-\u001a\u00020+H\u0007\u00a2\u0006\u0002\bgJ\r\u0010.\u001a\u00020+H\u0007\u00a2\u0006\u0002\bhJ\r\u0010/\u001a\u000200H\u0007\u00a2\u0006\u0002\biJ\u0013\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001bH\u0007\u00a2\u0006\u0002\bjJ\u0013\u00107\u001a\b\u0012\u0004\u0012\u0002030\u001bH\u0007\u00a2\u0006\u0002\bkJ\b\u0010l\u001a\u00020\u0005H\u0016J\u0010\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020pH\u0016J\u0018\u0010q\u001a\u00020r2\u0006\u0010o\u001a\u00020p2\u0006\u0010s\u001a\u00020tH\u0016J\r\u00108\u001a\u00020\u000eH\u0007\u00a2\u0006\u0002\buJ\u0013\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001bH\u0007\u00a2\u0006\u0002\bvJ\u000f\u0010;\u001a\u0004\u0018\u00010<H\u0007\u00a2\u0006\u0002\bwJ\r\u0010>\u001a\u00020\bH\u0007\u00a2\u0006\u0002\bxJ\r\u0010?\u001a\u00020@H\u0007\u00a2\u0006\u0002\byJ\r\u0010B\u001a\u00020\u000eH\u0007\u00a2\u0006\u0002\bzJ\r\u0010C\u001a\u00020+H\u0007\u00a2\u0006\u0002\b{J\r\u0010H\u001a\u00020IH\u0007\u00a2\u0006\u0002\b|J\r\u0010K\u001a\u00020LH\u0007\u00a2\u0006\u0002\b}J\b\u0010~\u001a\u00020\u007fH\u0002J\u000e\u0010T\u001a\u00020\u000eH\u0007\u00a2\u0006\u0003\b\u0080\u0001R\u0013\u0010\u0007\u001a\u00020\b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\tR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0013\u0010\r\u001a\u00020\u000e8G\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00118G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0012R\u0013\u0010\u0013\u001a\u00020\u00148G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0015R\u0013\u0010\u0016\u001a\u00020\u000e8G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0017\u001a\u00020\u00188G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001dR\u0013\u0010\u001e\u001a\u00020\u001f8G\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010 R\u0013\u0010!\u001a\u00020\"8G\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010#R\u0013\u0010$\u001a\u00020%8G\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010&R\u0013\u0010'\u001a\u00020(8G\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010)R\u0013\u0010*\u001a\u00020+8G\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010,R\u0013\u0010-\u001a\u00020+8G\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0013\u0010.\u001a\u00020+8G\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0013\u0010/\u001a\u0002008G\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00101R\u0019\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0013\u00104\u001a\u0002058G\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00106R\u0019\u00107\u001a\b\u0012\u0004\u0012\u0002030\u001b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001dR\u0013\u00108\u001a\u00020\u000e8G\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000fR\u0019\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u001b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001dR\u0015\u0010;\u001a\u0004\u0018\u00010<8G\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010=R\u0013\u0010>\u001a\u00020\b8G\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\tR\u0013\u0010?\u001a\u00020@8G\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010AR\u0013\u0010B\u001a\u00020\u000e8G\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\u000fR\u0013\u0010C\u001a\u00020+8G\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010,R\u0014\u0010D\u001a\u00020EX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010H\u001a\u00020I8G\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010JR\u0011\u0010K\u001a\u00020L8G\u00a2\u0006\u0006\u001a\u0004\bK\u0010MR\u0010\u0010N\u001a\u0004\u0018\u00010LX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010O\u001a\u00020PX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0013\u0010S\u001a\u00020\u000e8G\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\u000fR\u0013\u0010T\u001a\u00020\u000e8G\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000fR\u0015\u0010U\u001a\u0004\u0018\u00010V8G\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010W\u00a8\u0006\u0083\u0001"}, d2={"Lokhttp3/OkHttpClient;", "Lokhttp3/Call$Factory;", "Lokhttp3/WebSocket$Factory;", "()V", "builder", "Lokhttp3/OkHttpClient$Builder;", "(Lokhttp3/OkHttpClient$Builder;)V", "authenticator", "Lokhttp3/Authenticator;", "()Lokhttp3/Authenticator;", "cache", "Lokhttp3/Cache;", "()Lokhttp3/Cache;", "callTimeoutMillis", "", "()I", "certificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "certificatePinner", "Lokhttp3/CertificatePinner;", "()Lokhttp3/CertificatePinner;", "connectTimeoutMillis", "connectionPool", "Lokhttp3/ConnectionPool;", "()Lokhttp3/ConnectionPool;", "connectionSpecs", "", "Lokhttp3/ConnectionSpec;", "()Ljava/util/List;", "cookieJar", "Lokhttp3/CookieJar;", "()Lokhttp3/CookieJar;", "dispatcher", "Lokhttp3/Dispatcher;", "()Lokhttp3/Dispatcher;", "dns", "Lokhttp3/Dns;", "()Lokhttp3/Dns;", "eventListenerFactory", "Lokhttp3/EventListener$Factory;", "()Lokhttp3/EventListener$Factory;", "fastFallback", "", "()Z", "followRedirects", "followSslRedirects", "hostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "interceptors", "Lokhttp3/Interceptor;", "minWebSocketMessageToCompress", "", "()J", "networkInterceptors", "pingIntervalMillis", "protocols", "Lokhttp3/Protocol;", "proxy", "Ljava/net/Proxy;", "()Ljava/net/Proxy;", "proxyAuthenticator", "proxySelector", "Ljava/net/ProxySelector;", "()Ljava/net/ProxySelector;", "readTimeoutMillis", "retryOnConnectionFailure", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "getRouteDatabase$okhttp", "()Lokhttp3/internal/connection/RouteDatabase;", "socketFactory", "Ljavax/net/SocketFactory;", "()Ljavax/net/SocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "webSocketCloseTimeout", "writeTimeoutMillis", "x509TrustManager", "Ljavax/net/ssl/X509TrustManager;", "()Ljavax/net/ssl/X509TrustManager;", "address", "Lokhttp3/Address;", "url", "Lokhttp3/HttpUrl;", "-deprecated_authenticator", "-deprecated_cache", "-deprecated_callTimeoutMillis", "-deprecated_certificatePinner", "-deprecated_connectTimeoutMillis", "-deprecated_connectionPool", "-deprecated_connectionSpecs", "-deprecated_cookieJar", "-deprecated_dispatcher", "-deprecated_dns", "-deprecated_eventListenerFactory", "-deprecated_followRedirects", "-deprecated_followSslRedirects", "-deprecated_hostnameVerifier", "-deprecated_interceptors", "-deprecated_networkInterceptors", "newBuilder", "newCall", "Lokhttp3/Call;", "request", "Lokhttp3/Request;", "newWebSocket", "Lokhttp3/WebSocket;", "listener", "Lokhttp3/WebSocketListener;", "-deprecated_pingIntervalMillis", "-deprecated_protocols", "-deprecated_proxy", "-deprecated_proxyAuthenticator", "-deprecated_proxySelector", "-deprecated_readTimeoutMillis", "-deprecated_retryOnConnectionFailure", "-deprecated_socketFactory", "-deprecated_sslSocketFactory", "verifyClientState", "", "-deprecated_writeTimeoutMillis", "Builder", "Companion", "okhttp"})
@SourceDebugExtension(value={"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1403:1\n2624#2,3:1404\n2624#2,3:1407\n1#3:1410\n*S KotlinDebug\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient\n*L\n287#1:1404,3\n349#1:1407,3\n*E\n"})
public class OkHttpClient
implements Call.Factory,
WebSocket.Factory {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Dispatcher dispatcher;
    @NotNull
    private final List<Interceptor> interceptors;
    @NotNull
    private final List<Interceptor> networkInterceptors;
    @NotNull
    private final EventListener.Factory eventListenerFactory;
    private final boolean retryOnConnectionFailure;
    private final boolean fastFallback;
    @NotNull
    private final Authenticator authenticator;
    private final boolean followRedirects;
    private final boolean followSslRedirects;
    @NotNull
    private final CookieJar cookieJar;
    @Nullable
    private final Cache cache;
    @NotNull
    private final Dns dns;
    @Nullable
    private final Proxy proxy;
    @NotNull
    private final ProxySelector proxySelector;
    @NotNull
    private final Authenticator proxyAuthenticator;
    @NotNull
    private final SocketFactory socketFactory;
    @Nullable
    private final SSLSocketFactory sslSocketFactoryOrNull;
    @Nullable
    private final X509TrustManager x509TrustManager;
    @NotNull
    private final List<ConnectionSpec> connectionSpecs;
    @NotNull
    private final List<Protocol> protocols;
    @NotNull
    private final HostnameVerifier hostnameVerifier;
    @NotNull
    private final CertificatePinner certificatePinner;
    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;
    private final int callTimeoutMillis;
    private final int connectTimeoutMillis;
    private final int readTimeoutMillis;
    private final int writeTimeoutMillis;
    private final int pingIntervalMillis;
    private final int webSocketCloseTimeout;
    private final long minWebSocketMessageToCompress;
    @NotNull
    private final RouteDatabase routeDatabase;
    @NotNull
    private final TaskRunner taskRunner;
    @NotNull
    private final ConnectionPool connectionPool;
    @NotNull
    private static final List<Protocol> DEFAULT_PROTOCOLS;
    @NotNull
    private static final List<ConnectionSpec> DEFAULT_CONNECTION_SPECS;

    /*
     * WARNING - void declaration
     */
    public OkHttpClient(@NotNull Builder builder) {
        boolean bl;
        block14: {
            TaskRunner taskRunner;
            ProxySelector proxySelector;
            Intrinsics.checkNotNullParameter(builder, "builder");
            this.dispatcher = builder.getDispatcher$okhttp();
            this.interceptors = _UtilJvmKt.toImmutableList(builder.getInterceptors$okhttp());
            this.networkInterceptors = _UtilJvmKt.toImmutableList(builder.getNetworkInterceptors$okhttp());
            this.eventListenerFactory = builder.getEventListenerFactory$okhttp();
            this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure$okhttp();
            this.fastFallback = builder.getFastFallback$okhttp();
            this.authenticator = builder.getAuthenticator$okhttp();
            this.followRedirects = builder.getFollowRedirects$okhttp();
            this.followSslRedirects = builder.getFollowSslRedirects$okhttp();
            this.cookieJar = builder.getCookieJar$okhttp();
            this.cache = builder.getCache$okhttp();
            this.dns = builder.getDns$okhttp();
            this.proxy = builder.getProxy$okhttp();
            if (builder.getProxy$okhttp() != null) {
                proxySelector = NullProxySelector.INSTANCE;
            } else {
                ProxySelector proxySelector2 = builder.getProxySelector$okhttp();
                if (proxySelector2 == null) {
                    proxySelector2 = proxySelector = ProxySelector.getDefault();
                }
                if (proxySelector2 == null) {
                    proxySelector = NullProxySelector.INSTANCE;
                }
            }
            this.proxySelector = proxySelector;
            this.proxyAuthenticator = builder.getProxyAuthenticator$okhttp();
            this.socketFactory = builder.getSocketFactory$okhttp();
            this.connectionSpecs = builder.getConnectionSpecs$okhttp();
            this.protocols = builder.getProtocols$okhttp();
            this.hostnameVerifier = builder.getHostnameVerifier$okhttp();
            this.callTimeoutMillis = builder.getCallTimeout$okhttp();
            this.connectTimeoutMillis = builder.getConnectTimeout$okhttp();
            this.readTimeoutMillis = builder.getReadTimeout$okhttp();
            this.writeTimeoutMillis = builder.getWriteTimeout$okhttp();
            this.pingIntervalMillis = builder.getPingInterval$okhttp();
            this.webSocketCloseTimeout = builder.getWebSocketCloseTimeout$okhttp();
            this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress$okhttp();
            RouteDatabase routeDatabase = builder.getRouteDatabase$okhttp();
            if (routeDatabase == null) {
                routeDatabase = this.routeDatabase = new RouteDatabase();
            }
            if ((taskRunner = builder.getTaskRunner$okhttp()) == null) {
                taskRunner = TaskRunner.INSTANCE;
            }
            this.taskRunner = taskRunner;
            OkHttpClient okHttpClient = this;
            ConnectionPool connectionPool = builder.getConnectionPool$okhttp();
            if (connectionPool == null) {
                void it;
                ConnectionPool connectionPool2 = new ConnectionPool(0, 0L, null, null, null, this.readTimeoutMillis, this.writeTimeoutMillis, this.connectTimeoutMillis, this.readTimeoutMillis, this.pingIntervalMillis, this.retryOnConnectionFailure, this.fastFallback, this.routeDatabase, 31, null);
                ConnectionPool connectionPool3 = connectionPool2;
                OkHttpClient okHttpClient2 = okHttpClient;
                boolean bl2 = false;
                builder.setConnectionPool$okhttp((ConnectionPool)it);
                okHttpClient = okHttpClient2;
                connectionPool = connectionPool2;
            }
            okHttpClient.connectionPool = connectionPool;
            Iterable $this$none$iv = this.connectionSpecs;
            boolean $i$f$none = false;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                bl = true;
            } else {
                for (Object element$iv : $this$none$iv) {
                    ConnectionSpec it = (ConnectionSpec)element$iv;
                    boolean bl3 = false;
                    if (!it.isTls()) continue;
                    bl = false;
                    break block14;
                }
                bl = true;
            }
        }
        if (bl) {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = CertificatePinner.DEFAULT;
        } else if (builder.getSslSocketFactoryOrNull$okhttp() != null) {
            this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull$okhttp();
            CertificateChainCleaner certificateChainCleaner = builder.getCertificateChainCleaner$okhttp();
            Intrinsics.checkNotNull(certificateChainCleaner);
            this.certificateChainCleaner = certificateChainCleaner;
            X509TrustManager x509TrustManager = builder.getX509TrustManagerOrNull$okhttp();
            Intrinsics.checkNotNull(x509TrustManager);
            this.x509TrustManager = x509TrustManager;
            CertificatePinner certificatePinner = builder.getCertificatePinner$okhttp();
            CertificateChainCleaner certificateChainCleaner2 = this.certificateChainCleaner;
            Intrinsics.checkNotNull(certificateChainCleaner2);
            this.certificatePinner = certificatePinner.withCertificateChainCleaner$okhttp(certificateChainCleaner2);
        } else {
            this.x509TrustManager = Platform.Companion.get().platformTrustManager();
            Platform platform = Platform.Companion.get();
            X509TrustManager x509TrustManager = this.x509TrustManager;
            Intrinsics.checkNotNull(x509TrustManager);
            this.sslSocketFactoryOrNull = platform.newSslSocketFactory(x509TrustManager);
            X509TrustManager x509TrustManager2 = this.x509TrustManager;
            Intrinsics.checkNotNull(x509TrustManager2);
            this.certificateChainCleaner = CertificateChainCleaner.Companion.get(x509TrustManager2);
            CertificatePinner certificatePinner = builder.getCertificatePinner$okhttp();
            CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
            Intrinsics.checkNotNull(certificateChainCleaner);
            this.certificatePinner = certificatePinner.withCertificateChainCleaner$okhttp(certificateChainCleaner);
        }
        this.verifyClientState();
    }

    @JvmName(name="dispatcher")
    @NotNull
    public final Dispatcher dispatcher() {
        return this.dispatcher;
    }

    @JvmName(name="interceptors")
    @NotNull
    public final List<Interceptor> interceptors() {
        return this.interceptors;
    }

    @JvmName(name="networkInterceptors")
    @NotNull
    public final List<Interceptor> networkInterceptors() {
        return this.networkInterceptors;
    }

    @JvmName(name="eventListenerFactory")
    @NotNull
    public final EventListener.Factory eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @JvmName(name="retryOnConnectionFailure")
    public final boolean retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @JvmName(name="fastFallback")
    public final boolean fastFallback() {
        return this.fastFallback;
    }

    @JvmName(name="authenticator")
    @NotNull
    public final Authenticator authenticator() {
        return this.authenticator;
    }

    @JvmName(name="followRedirects")
    public final boolean followRedirects() {
        return this.followRedirects;
    }

    @JvmName(name="followSslRedirects")
    public final boolean followSslRedirects() {
        return this.followSslRedirects;
    }

    @JvmName(name="cookieJar")
    @NotNull
    public final CookieJar cookieJar() {
        return this.cookieJar;
    }

    @JvmName(name="cache")
    @Nullable
    public final Cache cache() {
        return this.cache;
    }

    @JvmName(name="dns")
    @NotNull
    public final Dns dns() {
        return this.dns;
    }

    @JvmName(name="proxy")
    @Nullable
    public final Proxy proxy() {
        return this.proxy;
    }

    @JvmName(name="proxySelector")
    @NotNull
    public final ProxySelector proxySelector() {
        return this.proxySelector;
    }

    @JvmName(name="proxyAuthenticator")
    @NotNull
    public final Authenticator proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @JvmName(name="socketFactory")
    @NotNull
    public final SocketFactory socketFactory() {
        return this.socketFactory;
    }

    @JvmName(name="sslSocketFactory")
    @NotNull
    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory == null) {
            throw new IllegalStateException("CLEARTEXT-only client");
        }
        return sSLSocketFactory;
    }

    @JvmName(name="x509TrustManager")
    @Nullable
    public final X509TrustManager x509TrustManager() {
        return this.x509TrustManager;
    }

    @JvmName(name="connectionSpecs")
    @NotNull
    public final List<ConnectionSpec> connectionSpecs() {
        return this.connectionSpecs;
    }

    @JvmName(name="protocols")
    @NotNull
    public final List<Protocol> protocols() {
        return this.protocols;
    }

    @JvmName(name="hostnameVerifier")
    @NotNull
    public final HostnameVerifier hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @JvmName(name="certificatePinner")
    @NotNull
    public final CertificatePinner certificatePinner() {
        return this.certificatePinner;
    }

    @JvmName(name="certificateChainCleaner")
    @Nullable
    public final CertificateChainCleaner certificateChainCleaner() {
        return this.certificateChainCleaner;
    }

    @JvmName(name="callTimeoutMillis")
    public final int callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @JvmName(name="connectTimeoutMillis")
    public final int connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @JvmName(name="readTimeoutMillis")
    public final int readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @JvmName(name="writeTimeoutMillis")
    public final int writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @JvmName(name="pingIntervalMillis")
    public final int pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @JvmName(name="webSocketCloseTimeout")
    public final int webSocketCloseTimeout() {
        return this.webSocketCloseTimeout;
    }

    @JvmName(name="minWebSocketMessageToCompress")
    public final long minWebSocketMessageToCompress() {
        return this.minWebSocketMessageToCompress;
    }

    @NotNull
    public final RouteDatabase getRouteDatabase$okhttp() {
        return this.routeDatabase;
    }

    @NotNull
    public final TaskRunner getTaskRunner$okhttp() {
        return this.taskRunner;
    }

    @JvmName(name="connectionPool")
    @NotNull
    public final ConnectionPool connectionPool() {
        return this.connectionPool;
    }

    public OkHttpClient() {
        this(new Builder());
    }

    @NotNull
    public final Address address(@NotNull HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        SSLSocketFactory useSslSocketFactory = null;
        HostnameVerifier useHostnameVerifier = null;
        CertificatePinner useCertificatePinner = null;
        if (url.isHttps()) {
            useSslSocketFactory = this.sslSocketFactory();
            useHostnameVerifier = this.hostnameVerifier;
            useCertificatePinner = this.certificatePinner;
        }
        return new Address(url.host(), url.port(), this.dns, this.socketFactory, useSslSocketFactory, useHostnameVerifier, useCertificatePinner, this.proxyAuthenticator, this.proxy, this.protocols, this.connectionSpecs, this.proxySelector);
    }

    private final void verifyClientState() {
        boolean bl;
        block14: {
            List<Interceptor> list = this.interceptors;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            if (!(!list.contains(null))) {
                boolean $i$a$-check-OkHttpClient$verifyClientState$32 = false;
                String $i$a$-check-OkHttpClient$verifyClientState$32 = "Null interceptor: " + this.interceptors;
                throw new IllegalStateException($i$a$-check-OkHttpClient$verifyClientState$32.toString());
            }
            List<Interceptor> list2 = this.networkInterceptors;
            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            if (!(!list2.contains(null))) {
                boolean $i$a$-check-OkHttpClient$verifyClientState$42 = false;
                String $i$a$-check-OkHttpClient$verifyClientState$42 = "Null network interceptor: " + this.networkInterceptors;
                throw new IllegalStateException($i$a$-check-OkHttpClient$verifyClientState$42.toString());
            }
            Iterable $this$none$iv = this.connectionSpecs;
            boolean $i$f$none = false;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                bl = true;
            } else {
                for (Object element$iv : $this$none$iv) {
                    ConnectionSpec it = (ConnectionSpec)element$iv;
                    boolean bl2 = false;
                    if (!it.isTls()) continue;
                    bl = false;
                    break block14;
                }
                bl = true;
            }
        }
        if (bl) {
            if (!(this.sslSocketFactoryOrNull == null)) {
                String $i$f$none = "Check failed.";
                throw new IllegalStateException($i$f$none.toString());
            }
            if (!(this.certificateChainCleaner == null)) {
                String $i$f$none = "Check failed.";
                throw new IllegalStateException($i$f$none.toString());
            }
            if (!(this.x509TrustManager == null)) {
                String $i$f$none = "Check failed.";
                throw new IllegalStateException($i$f$none.toString());
            }
            if (!Intrinsics.areEqual(this.certificatePinner, CertificatePinner.DEFAULT)) {
                String $i$f$none = "Check failed.";
                throw new IllegalStateException($i$f$none.toString());
            }
        } else {
            if (this.sslSocketFactoryOrNull == null) {
                boolean $i$a$-checkNotNull-OkHttpClient$verifyClientState$72 = false;
                String $i$a$-checkNotNull-OkHttpClient$verifyClientState$72 = "sslSocketFactory == null";
                throw new IllegalStateException($i$a$-checkNotNull-OkHttpClient$verifyClientState$72.toString());
            }
            if (this.certificateChainCleaner == null) {
                boolean $i$a$-checkNotNull-OkHttpClient$verifyClientState$82 = false;
                String $i$a$-checkNotNull-OkHttpClient$verifyClientState$82 = "certificateChainCleaner == null";
                throw new IllegalStateException($i$a$-checkNotNull-OkHttpClient$verifyClientState$82.toString());
            }
            if (this.x509TrustManager == null) {
                boolean bl3 = false;
                String string = "x509TrustManager == null";
                throw new IllegalStateException(string.toString());
            }
        }
    }

    @Override
    @NotNull
    public Call newCall(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new RealCall(this, request, false);
    }

    @Override
    @NotNull
    public WebSocket newWebSocket(@NotNull Request request, @NotNull WebSocketListener listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RealWebSocket webSocket = new RealWebSocket(this.taskRunner, request, listener, new Random(), this.pingIntervalMillis, null, this.minWebSocketMessageToCompress, this.webSocketCloseTimeout);
        webSocket.connect(this);
        return webSocket;
    }

    @NotNull
    public Builder newBuilder() {
        return new Builder(this);
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="dispatcher", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_dispatcher")
    @NotNull
    public final Dispatcher -deprecated_dispatcher() {
        return this.dispatcher;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="connectionPool", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_connectionPool")
    @NotNull
    public final ConnectionPool -deprecated_connectionPool() {
        return this.connectionPool;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="interceptors", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_interceptors")
    @NotNull
    public final List<Interceptor> -deprecated_interceptors() {
        return this.interceptors;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="networkInterceptors", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_networkInterceptors")
    @NotNull
    public final List<Interceptor> -deprecated_networkInterceptors() {
        return this.networkInterceptors;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="eventListenerFactory", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_eventListenerFactory")
    @NotNull
    public final EventListener.Factory -deprecated_eventListenerFactory() {
        return this.eventListenerFactory;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="retryOnConnectionFailure", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_retryOnConnectionFailure")
    public final boolean -deprecated_retryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="authenticator", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_authenticator")
    @NotNull
    public final Authenticator -deprecated_authenticator() {
        return this.authenticator;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="followRedirects", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_followRedirects")
    public final boolean -deprecated_followRedirects() {
        return this.followRedirects;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="followSslRedirects", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_followSslRedirects")
    public final boolean -deprecated_followSslRedirects() {
        return this.followSslRedirects;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="cookieJar", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_cookieJar")
    @NotNull
    public final CookieJar -deprecated_cookieJar() {
        return this.cookieJar;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="cache", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_cache")
    @Nullable
    public final Cache -deprecated_cache() {
        return this.cache;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="dns", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_dns")
    @NotNull
    public final Dns -deprecated_dns() {
        return this.dns;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="proxy", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_proxy")
    @Nullable
    public final Proxy -deprecated_proxy() {
        return this.proxy;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="proxySelector", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_proxySelector")
    @NotNull
    public final ProxySelector -deprecated_proxySelector() {
        return this.proxySelector;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="proxyAuthenticator", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_proxyAuthenticator")
    @NotNull
    public final Authenticator -deprecated_proxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="socketFactory", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_socketFactory")
    @NotNull
    public final SocketFactory -deprecated_socketFactory() {
        return this.socketFactory;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="sslSocketFactory", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_sslSocketFactory")
    @NotNull
    public final SSLSocketFactory -deprecated_sslSocketFactory() {
        return this.sslSocketFactory();
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="connectionSpecs", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_connectionSpecs")
    @NotNull
    public final List<ConnectionSpec> -deprecated_connectionSpecs() {
        return this.connectionSpecs;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="protocols", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_protocols")
    @NotNull
    public final List<Protocol> -deprecated_protocols() {
        return this.protocols;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="hostnameVerifier", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_hostnameVerifier")
    @NotNull
    public final HostnameVerifier -deprecated_hostnameVerifier() {
        return this.hostnameVerifier;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="certificatePinner", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_certificatePinner")
    @NotNull
    public final CertificatePinner -deprecated_certificatePinner() {
        return this.certificatePinner;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="callTimeoutMillis", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_callTimeoutMillis")
    public final int -deprecated_callTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="connectTimeoutMillis", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_connectTimeoutMillis")
    public final int -deprecated_connectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="readTimeoutMillis", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_readTimeoutMillis")
    public final int -deprecated_readTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="writeTimeoutMillis", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_writeTimeoutMillis")
    public final int -deprecated_writeTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="pingIntervalMillis", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_pingIntervalMillis")
    public final int -deprecated_pingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    static {
        Object[] objectArray = new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1};
        DEFAULT_PROTOCOLS = _UtilJvmKt.immutableListOf(objectArray);
        objectArray = new ConnectionSpec[]{ConnectionSpec.MODERN_TLS, ConnectionSpec.CLEARTEXT};
        DEFAULT_CONNECTION_SPECS = _UtilJvmKt.immutableListOf(objectArray);
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u0005\u00a2\u0006\u0002\u0010\u0005J?\u0010\u00aa\u0001\u001a\u00020\u00002*\b\u0004\u0010\u00ab\u0001\u001a#\u0012\u0017\u0012\u00150\u00ad\u0001\u00a2\u0006\u000f\b\u00ae\u0001\u0012\n\b\u00af\u0001\u0012\u0005\b\b(\u00b0\u0001\u0012\u0005\u0012\u00030\u00b1\u00010\u00ac\u0001H\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0003\b\u00b2\u0001J\u0010\u0010\u00aa\u0001\u001a\u00020\u00002\u0007\u0010\u00b3\u0001\u001a\u00020`J?\u0010\u00b4\u0001\u001a\u00020\u00002*\b\u0004\u0010\u00ab\u0001\u001a#\u0012\u0017\u0012\u00150\u00ad\u0001\u00a2\u0006\u000f\b\u00ae\u0001\u0012\n\b\u00af\u0001\u0012\u0005\b\b(\u00b0\u0001\u0012\u0005\u0012\u00030\u00b1\u00010\u00ac\u0001H\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0003\b\u00b5\u0001J\u0010\u0010\u00b4\u0001\u001a\u00020\u00002\u0007\u0010\u00b3\u0001\u001a\u00020`J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0007\u0010\u00b6\u0001\u001a\u00020\u0003J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0012\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00b8\u0001H\u0007J\u0019\u0010\u0012\u001a\u00020\u00002\u0007\u0010\u00b9\u0001\u001a\u00020c2\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u0001J\u001c\u0010\u0012\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00bc\u0001\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00bd\u0001\u0010\u00be\u0001J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001fJ\u0012\u0010$\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00b8\u0001H\u0007J\u0019\u0010$\u001a\u00020\u00002\u0007\u0010\u00b9\u0001\u001a\u00020c2\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u0001J\u001c\u0010$\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00bc\u0001\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00bf\u0001\u0010\u00be\u0001J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(J\u0014\u0010-\u001a\u00020\u00002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.J\u000e\u00104\u001a\u00020\u00002\u0006\u00104\u001a\u000205J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020AJ\u0011\u0010\u00c0\u0001\u001a\u00020\u00002\b\u0010\u00c0\u0001\u001a\u00030\u00c1\u0001J\u000e\u0010F\u001a\u00020\u00002\u0006\u0010F\u001a\u00020GJ\u000e\u0010L\u001a\u00020\u00002\u0006\u0010L\u001a\u00020MJ\u000e\u0010R\u001a\u00020\u00002\u0006\u0010R\u001a\u00020MJ\u000f\u0010U\u001a\u00020\u00002\u0007\u0010\u00c2\u0001\u001a\u00020MJ\u000e\u0010X\u001a\u00020\u00002\u0006\u0010X\u001a\u00020YJ\f\u0010^\u001a\b\u0012\u0004\u0012\u00020`0_J\u000f\u0010b\u001a\u00020\u00002\u0007\u0010\u00c3\u0001\u001a\u00020cJ\f\u0010h\u001a\b\u0012\u0004\u0012\u00020`0_J\u0012\u0010j\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00b8\u0001H\u0007J\u0019\u0010j\u001a\u00020\u00002\u0007\u0010\u00c4\u0001\u001a\u00020c2\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u0001J\u001c\u0010j\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00bc\u0001\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00c5\u0001\u0010\u00be\u0001J\u0014\u0010m\u001a\u00020\u00002\f\u0010m\u001a\b\u0012\u0004\u0012\u00020n0.J\u0010\u0010q\u001a\u00020\u00002\b\u0010q\u001a\u0004\u0018\u00010rJ\u000e\u0010w\u001a\u00020\u00002\u0006\u0010w\u001a\u00020\u0007J\u000e\u0010z\u001a\u00020\u00002\u0006\u0010z\u001a\u00020{J\u0013\u0010\u0080\u0001\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00b8\u0001H\u0007J\u001a\u0010\u0080\u0001\u001a\u00020\u00002\u0007\u0010\u00b9\u0001\u001a\u00020c2\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u0001J\u001d\u0010\u0080\u0001\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00bc\u0001\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00c6\u0001\u0010\u00be\u0001J\u0010\u0010\u0083\u0001\u001a\u00020\u00002\u0007\u0010\u0083\u0001\u001a\u00020MJ\u0011\u0010\u008c\u0001\u001a\u00020\u00002\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001J\u0013\u0010\u00c7\u0001\u001a\u00020\u00002\b\u0010\u00c7\u0001\u001a\u00030\u0093\u0001H\u0007J\u001b\u0010\u00c7\u0001\u001a\u00020\u00002\b\u0010\u00c7\u0001\u001a\u00030\u0093\u00012\b\u0010\u00c8\u0001\u001a\u00030\u00a5\u0001J\u0019\u0010\u0098\u0001\u001a\u00020\u00002\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0000\u00a2\u0006\u0003\b\u00c9\u0001J\u0013\u0010\u009e\u0001\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00b8\u0001H\u0007J\u001a\u0010\u009e\u0001\u001a\u00020\u00002\u0007\u0010\u00b9\u0001\u001a\u00020c2\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u0001J\u001d\u0010\u009e\u0001\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00bc\u0001\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00ca\u0001\u0010\u00be\u0001J\u0013\u0010\u00a1\u0001\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00b8\u0001H\u0007J\u001a\u0010\u00a1\u0001\u001a\u00020\u00002\u0007\u0010\u00b9\u0001\u001a\u00020c2\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u0001J\u001d\u0010\u00a1\u0001\u001a\u00020\u00002\b\u0010\u00b7\u0001\u001a\u00030\u00bc\u0001\u00f8\u0001\u0001\u00a2\u0006\u0006\b\u00cb\u0001\u0010\u00be\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0013X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u000205X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020;X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020AX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020GX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010R\u001a\u00020MX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR\u001a\u0010U\u001a\u00020MX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bV\u0010O\"\u0004\bW\u0010QR\u001a\u0010X\u001a\u00020YX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020`0_X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u00101R\u001a\u0010b\u001a\u00020cX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020`0_X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u00101R\u001a\u0010j\u001a\u00020\u0013X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0015\"\u0004\bl\u0010\u0017R \u0010m\u001a\b\u0012\u0004\u0012\u00020n0.X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bo\u00101\"\u0004\bp\u00103R\u001c\u0010q\u001a\u0004\u0018\u00010rX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001a\u0010w\u001a\u00020\u0007X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\t\"\u0004\by\u0010\u000bR\u001c\u0010z\u001a\u0004\u0018\u00010{X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u001d\u0010\u0080\u0001\u001a\u00020\u0013X\u0080\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0015\"\u0005\b\u0082\u0001\u0010\u0017R\u001d\u0010\u0083\u0001\u001a\u00020MX\u0080\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010O\"\u0005\b\u0085\u0001\u0010QR\"\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001X\u0080\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R \u0010\u008c\u0001\u001a\u00030\u008d\u0001X\u0080\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\"\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u0001X\u0080\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\"\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0080\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001d\u0010\u009e\u0001\u001a\u00020\u0013X\u0080\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u0015\"\u0005\b\u00a0\u0001\u0010\u0017R\u001d\u0010\u00a1\u0001\u001a\u00020\u0013X\u0080\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u00a2\u0001\u0010\u0015\"\u0005\b\u00a3\u0001\u0010\u0017R\"\u0010\u00a4\u0001\u001a\u0005\u0018\u00010\u00a5\u0001X\u0080\u000e\u00a2\u0006\u0012\n\u0000\u001a\u0006\b\u00a6\u0001\u0010\u00a7\u0001\"\u0006\b\u00a8\u0001\u0010\u00a9\u0001\u0082\u0002\u000e\n\u0005\b\u009920\u0001\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u00cc\u0001"}, d2={"Lokhttp3/OkHttpClient$Builder;", "", "okHttpClient", "Lokhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "()V", "authenticator", "Lokhttp3/Authenticator;", "getAuthenticator$okhttp", "()Lokhttp3/Authenticator;", "setAuthenticator$okhttp", "(Lokhttp3/Authenticator;)V", "cache", "Lokhttp3/Cache;", "getCache$okhttp", "()Lokhttp3/Cache;", "setCache$okhttp", "(Lokhttp3/Cache;)V", "callTimeout", "", "getCallTimeout$okhttp", "()I", "setCallTimeout$okhttp", "(I)V", "certificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "getCertificateChainCleaner$okhttp", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "setCertificateChainCleaner$okhttp", "(Lokhttp3/internal/tls/CertificateChainCleaner;)V", "certificatePinner", "Lokhttp3/CertificatePinner;", "getCertificatePinner$okhttp", "()Lokhttp3/CertificatePinner;", "setCertificatePinner$okhttp", "(Lokhttp3/CertificatePinner;)V", "connectTimeout", "getConnectTimeout$okhttp", "setConnectTimeout$okhttp", "connectionPool", "Lokhttp3/ConnectionPool;", "getConnectionPool$okhttp", "()Lokhttp3/ConnectionPool;", "setConnectionPool$okhttp", "(Lokhttp3/ConnectionPool;)V", "connectionSpecs", "", "Lokhttp3/ConnectionSpec;", "getConnectionSpecs$okhttp", "()Ljava/util/List;", "setConnectionSpecs$okhttp", "(Ljava/util/List;)V", "cookieJar", "Lokhttp3/CookieJar;", "getCookieJar$okhttp", "()Lokhttp3/CookieJar;", "setCookieJar$okhttp", "(Lokhttp3/CookieJar;)V", "dispatcher", "Lokhttp3/Dispatcher;", "getDispatcher$okhttp", "()Lokhttp3/Dispatcher;", "setDispatcher$okhttp", "(Lokhttp3/Dispatcher;)V", "dns", "Lokhttp3/Dns;", "getDns$okhttp", "()Lokhttp3/Dns;", "setDns$okhttp", "(Lokhttp3/Dns;)V", "eventListenerFactory", "Lokhttp3/EventListener$Factory;", "getEventListenerFactory$okhttp", "()Lokhttp3/EventListener$Factory;", "setEventListenerFactory$okhttp", "(Lokhttp3/EventListener$Factory;)V", "fastFallback", "", "getFastFallback$okhttp", "()Z", "setFastFallback$okhttp", "(Z)V", "followRedirects", "getFollowRedirects$okhttp", "setFollowRedirects$okhttp", "followSslRedirects", "getFollowSslRedirects$okhttp", "setFollowSslRedirects$okhttp", "hostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "getHostnameVerifier$okhttp", "()Ljavax/net/ssl/HostnameVerifier;", "setHostnameVerifier$okhttp", "(Ljavax/net/ssl/HostnameVerifier;)V", "interceptors", "", "Lokhttp3/Interceptor;", "getInterceptors$okhttp", "minWebSocketMessageToCompress", "", "getMinWebSocketMessageToCompress$okhttp", "()J", "setMinWebSocketMessageToCompress$okhttp", "(J)V", "networkInterceptors", "getNetworkInterceptors$okhttp", "pingInterval", "getPingInterval$okhttp", "setPingInterval$okhttp", "protocols", "Lokhttp3/Protocol;", "getProtocols$okhttp", "setProtocols$okhttp", "proxy", "Ljava/net/Proxy;", "getProxy$okhttp", "()Ljava/net/Proxy;", "setProxy$okhttp", "(Ljava/net/Proxy;)V", "proxyAuthenticator", "getProxyAuthenticator$okhttp", "setProxyAuthenticator$okhttp", "proxySelector", "Ljava/net/ProxySelector;", "getProxySelector$okhttp", "()Ljava/net/ProxySelector;", "setProxySelector$okhttp", "(Ljava/net/ProxySelector;)V", "readTimeout", "getReadTimeout$okhttp", "setReadTimeout$okhttp", "retryOnConnectionFailure", "getRetryOnConnectionFailure$okhttp", "setRetryOnConnectionFailure$okhttp", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "getRouteDatabase$okhttp", "()Lokhttp3/internal/connection/RouteDatabase;", "setRouteDatabase$okhttp", "(Lokhttp3/internal/connection/RouteDatabase;)V", "socketFactory", "Ljavax/net/SocketFactory;", "getSocketFactory$okhttp", "()Ljavax/net/SocketFactory;", "setSocketFactory$okhttp", "(Ljavax/net/SocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/SSLSocketFactory;", "getSslSocketFactoryOrNull$okhttp", "()Ljavax/net/ssl/SSLSocketFactory;", "setSslSocketFactoryOrNull$okhttp", "(Ljavax/net/ssl/SSLSocketFactory;)V", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "setTaskRunner$okhttp", "(Lokhttp3/internal/concurrent/TaskRunner;)V", "webSocketCloseTimeout", "getWebSocketCloseTimeout$okhttp", "setWebSocketCloseTimeout$okhttp", "writeTimeout", "getWriteTimeout$okhttp", "setWriteTimeout$okhttp", "x509TrustManagerOrNull", "Ljavax/net/ssl/X509TrustManager;", "getX509TrustManagerOrNull$okhttp", "()Ljavax/net/ssl/X509TrustManager;", "setX509TrustManagerOrNull$okhttp", "(Ljavax/net/ssl/X509TrustManager;)V", "addInterceptor", "block", "Lkotlin/Function1;", "Lokhttp3/Interceptor$Chain;", "Lkotlin/ParameterName;", "name", "chain", "Lokhttp3/Response;", "-addInterceptor", "interceptor", "addNetworkInterceptor", "-addNetworkInterceptor", "build", "duration", "Ljava/time/Duration;", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/Duration;", "callTimeout-LRDsOJo", "(J)Lokhttp3/OkHttpClient$Builder;", "connectTimeout-LRDsOJo", "eventListener", "Lokhttp3/EventListener;", "followProtocolRedirects", "bytes", "interval", "pingInterval-LRDsOJo", "readTimeout-LRDsOJo", "sslSocketFactory", "trustManager", "taskRunner$okhttp", "webSocketCloseTimeout-LRDsOJo", "writeTimeout-LRDsOJo", "okhttp"})
    @SourceDebugExtension(value={"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1403:1\n1#2:1404\n*E\n"})
    public static final class Builder {
        @NotNull
        private Dispatcher dispatcher;
        @Nullable
        private ConnectionPool connectionPool;
        @NotNull
        private final List<Interceptor> interceptors;
        @NotNull
        private final List<Interceptor> networkInterceptors;
        @NotNull
        private EventListener.Factory eventListenerFactory;
        private boolean retryOnConnectionFailure;
        private boolean fastFallback;
        @NotNull
        private Authenticator authenticator;
        private boolean followRedirects;
        private boolean followSslRedirects;
        @NotNull
        private CookieJar cookieJar;
        @Nullable
        private Cache cache;
        @NotNull
        private Dns dns;
        @Nullable
        private Proxy proxy;
        @Nullable
        private ProxySelector proxySelector;
        @NotNull
        private Authenticator proxyAuthenticator;
        @NotNull
        private SocketFactory socketFactory;
        @Nullable
        private SSLSocketFactory sslSocketFactoryOrNull;
        @Nullable
        private X509TrustManager x509TrustManagerOrNull;
        @NotNull
        private List<ConnectionSpec> connectionSpecs;
        @NotNull
        private List<? extends Protocol> protocols;
        @NotNull
        private HostnameVerifier hostnameVerifier;
        @NotNull
        private CertificatePinner certificatePinner;
        @Nullable
        private CertificateChainCleaner certificateChainCleaner;
        private int callTimeout;
        private int connectTimeout;
        private int readTimeout;
        private int writeTimeout;
        private int pingInterval;
        private int webSocketCloseTimeout;
        private long minWebSocketMessageToCompress;
        @Nullable
        private RouteDatabase routeDatabase;
        @Nullable
        private TaskRunner taskRunner;

        public Builder() {
            this.dispatcher = new Dispatcher();
            this.interceptors = new ArrayList();
            this.networkInterceptors = new ArrayList();
            this.eventListenerFactory = _UtilJvmKt.asFactory(EventListener.NONE);
            this.retryOnConnectionFailure = true;
            this.fastFallback = true;
            this.authenticator = Authenticator.NONE;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = CookieJar.NO_COOKIES;
            this.dns = Dns.SYSTEM;
            this.proxyAuthenticator = Authenticator.NONE;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getDefault(...)");
            this.socketFactory = socketFactory;
            this.connectionSpecs = Companion.getDEFAULT_CONNECTION_SPECS$okhttp();
            this.protocols = Companion.getDEFAULT_PROTOCOLS$okhttp();
            this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
            this.certificatePinner = CertificatePinner.DEFAULT;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.webSocketCloseTimeout = 60000;
            this.minWebSocketMessageToCompress = 1024L;
        }

        @NotNull
        public final Dispatcher getDispatcher$okhttp() {
            return this.dispatcher;
        }

        public final void setDispatcher$okhttp(@NotNull Dispatcher dispatcher) {
            Intrinsics.checkNotNullParameter(dispatcher, "<set-?>");
            this.dispatcher = dispatcher;
        }

        @Nullable
        public final ConnectionPool getConnectionPool$okhttp() {
            return this.connectionPool;
        }

        public final void setConnectionPool$okhttp(@Nullable ConnectionPool connectionPool) {
            this.connectionPool = connectionPool;
        }

        @NotNull
        public final List<Interceptor> getInterceptors$okhttp() {
            return this.interceptors;
        }

        @NotNull
        public final List<Interceptor> getNetworkInterceptors$okhttp() {
            return this.networkInterceptors;
        }

        @NotNull
        public final EventListener.Factory getEventListenerFactory$okhttp() {
            return this.eventListenerFactory;
        }

        public final void setEventListenerFactory$okhttp(@NotNull EventListener.Factory factory2) {
            Intrinsics.checkNotNullParameter(factory2, "<set-?>");
            this.eventListenerFactory = factory2;
        }

        public final boolean getRetryOnConnectionFailure$okhttp() {
            return this.retryOnConnectionFailure;
        }

        public final void setRetryOnConnectionFailure$okhttp(boolean bl) {
            this.retryOnConnectionFailure = bl;
        }

        public final boolean getFastFallback$okhttp() {
            return this.fastFallback;
        }

        public final void setFastFallback$okhttp(boolean bl) {
            this.fastFallback = bl;
        }

        @NotNull
        public final Authenticator getAuthenticator$okhttp() {
            return this.authenticator;
        }

        public final void setAuthenticator$okhttp(@NotNull Authenticator authenticator) {
            Intrinsics.checkNotNullParameter(authenticator, "<set-?>");
            this.authenticator = authenticator;
        }

        public final boolean getFollowRedirects$okhttp() {
            return this.followRedirects;
        }

        public final void setFollowRedirects$okhttp(boolean bl) {
            this.followRedirects = bl;
        }

        public final boolean getFollowSslRedirects$okhttp() {
            return this.followSslRedirects;
        }

        public final void setFollowSslRedirects$okhttp(boolean bl) {
            this.followSslRedirects = bl;
        }

        @NotNull
        public final CookieJar getCookieJar$okhttp() {
            return this.cookieJar;
        }

        public final void setCookieJar$okhttp(@NotNull CookieJar cookieJar) {
            Intrinsics.checkNotNullParameter(cookieJar, "<set-?>");
            this.cookieJar = cookieJar;
        }

        @Nullable
        public final Cache getCache$okhttp() {
            return this.cache;
        }

        public final void setCache$okhttp(@Nullable Cache cache2) {
            this.cache = cache2;
        }

        @NotNull
        public final Dns getDns$okhttp() {
            return this.dns;
        }

        public final void setDns$okhttp(@NotNull Dns dns) {
            Intrinsics.checkNotNullParameter(dns, "<set-?>");
            this.dns = dns;
        }

        @Nullable
        public final Proxy getProxy$okhttp() {
            return this.proxy;
        }

        public final void setProxy$okhttp(@Nullable Proxy proxy) {
            this.proxy = proxy;
        }

        @Nullable
        public final ProxySelector getProxySelector$okhttp() {
            return this.proxySelector;
        }

        public final void setProxySelector$okhttp(@Nullable ProxySelector proxySelector) {
            this.proxySelector = proxySelector;
        }

        @NotNull
        public final Authenticator getProxyAuthenticator$okhttp() {
            return this.proxyAuthenticator;
        }

        public final void setProxyAuthenticator$okhttp(@NotNull Authenticator authenticator) {
            Intrinsics.checkNotNullParameter(authenticator, "<set-?>");
            this.proxyAuthenticator = authenticator;
        }

        @NotNull
        public final SocketFactory getSocketFactory$okhttp() {
            return this.socketFactory;
        }

        public final void setSocketFactory$okhttp(@NotNull SocketFactory socketFactory) {
            Intrinsics.checkNotNullParameter(socketFactory, "<set-?>");
            this.socketFactory = socketFactory;
        }

        @Nullable
        public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
            return this.sslSocketFactoryOrNull;
        }

        public final void setSslSocketFactoryOrNull$okhttp(@Nullable SSLSocketFactory sSLSocketFactory) {
            this.sslSocketFactoryOrNull = sSLSocketFactory;
        }

        @Nullable
        public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
            return this.x509TrustManagerOrNull;
        }

        public final void setX509TrustManagerOrNull$okhttp(@Nullable X509TrustManager x509TrustManager) {
            this.x509TrustManagerOrNull = x509TrustManager;
        }

        @NotNull
        public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
            return this.connectionSpecs;
        }

        public final void setConnectionSpecs$okhttp(@NotNull List<ConnectionSpec> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.connectionSpecs = list;
        }

        @NotNull
        public final List<Protocol> getProtocols$okhttp() {
            return this.protocols;
        }

        public final void setProtocols$okhttp(@NotNull List<? extends Protocol> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.protocols = list;
        }

        @NotNull
        public final HostnameVerifier getHostnameVerifier$okhttp() {
            return this.hostnameVerifier;
        }

        public final void setHostnameVerifier$okhttp(@NotNull HostnameVerifier hostnameVerifier) {
            Intrinsics.checkNotNullParameter(hostnameVerifier, "<set-?>");
            this.hostnameVerifier = hostnameVerifier;
        }

        @NotNull
        public final CertificatePinner getCertificatePinner$okhttp() {
            return this.certificatePinner;
        }

        public final void setCertificatePinner$okhttp(@NotNull CertificatePinner certificatePinner) {
            Intrinsics.checkNotNullParameter(certificatePinner, "<set-?>");
            this.certificatePinner = certificatePinner;
        }

        @Nullable
        public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
            return this.certificateChainCleaner;
        }

        public final void setCertificateChainCleaner$okhttp(@Nullable CertificateChainCleaner certificateChainCleaner) {
            this.certificateChainCleaner = certificateChainCleaner;
        }

        public final int getCallTimeout$okhttp() {
            return this.callTimeout;
        }

        public final void setCallTimeout$okhttp(int n) {
            this.callTimeout = n;
        }

        public final int getConnectTimeout$okhttp() {
            return this.connectTimeout;
        }

        public final void setConnectTimeout$okhttp(int n) {
            this.connectTimeout = n;
        }

        public final int getReadTimeout$okhttp() {
            return this.readTimeout;
        }

        public final void setReadTimeout$okhttp(int n) {
            this.readTimeout = n;
        }

        public final int getWriteTimeout$okhttp() {
            return this.writeTimeout;
        }

        public final void setWriteTimeout$okhttp(int n) {
            this.writeTimeout = n;
        }

        public final int getPingInterval$okhttp() {
            return this.pingInterval;
        }

        public final void setPingInterval$okhttp(int n) {
            this.pingInterval = n;
        }

        public final int getWebSocketCloseTimeout$okhttp() {
            return this.webSocketCloseTimeout;
        }

        public final void setWebSocketCloseTimeout$okhttp(int n) {
            this.webSocketCloseTimeout = n;
        }

        public final long getMinWebSocketMessageToCompress$okhttp() {
            return this.minWebSocketMessageToCompress;
        }

        public final void setMinWebSocketMessageToCompress$okhttp(long l) {
            this.minWebSocketMessageToCompress = l;
        }

        @Nullable
        public final RouteDatabase getRouteDatabase$okhttp() {
            return this.routeDatabase;
        }

        public final void setRouteDatabase$okhttp(@Nullable RouteDatabase routeDatabase) {
            this.routeDatabase = routeDatabase;
        }

        @Nullable
        public final TaskRunner getTaskRunner$okhttp() {
            return this.taskRunner;
        }

        public final void setTaskRunner$okhttp(@Nullable TaskRunner taskRunner) {
            this.taskRunner = taskRunner;
        }

        public Builder(@NotNull OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this();
            this.dispatcher = okHttpClient.dispatcher();
            this.connectionPool = okHttpClient.connectionPool();
            CollectionsKt.addAll((Collection)this.interceptors, (Iterable)okHttpClient.interceptors());
            CollectionsKt.addAll((Collection)this.networkInterceptors, (Iterable)okHttpClient.networkInterceptors());
            this.eventListenerFactory = okHttpClient.eventListenerFactory();
            this.retryOnConnectionFailure = okHttpClient.retryOnConnectionFailure();
            this.fastFallback = okHttpClient.fastFallback();
            this.authenticator = okHttpClient.authenticator();
            this.followRedirects = okHttpClient.followRedirects();
            this.followSslRedirects = okHttpClient.followSslRedirects();
            this.cookieJar = okHttpClient.cookieJar();
            this.cache = okHttpClient.cache();
            this.dns = okHttpClient.dns();
            this.proxy = okHttpClient.proxy();
            this.proxySelector = okHttpClient.proxySelector();
            this.proxyAuthenticator = okHttpClient.proxyAuthenticator();
            this.socketFactory = okHttpClient.socketFactory();
            this.sslSocketFactoryOrNull = okHttpClient.sslSocketFactoryOrNull;
            this.x509TrustManagerOrNull = okHttpClient.x509TrustManager();
            this.connectionSpecs = okHttpClient.connectionSpecs();
            this.protocols = okHttpClient.protocols();
            this.hostnameVerifier = okHttpClient.hostnameVerifier();
            this.certificatePinner = okHttpClient.certificatePinner();
            this.certificateChainCleaner = okHttpClient.certificateChainCleaner();
            this.callTimeout = okHttpClient.callTimeoutMillis();
            this.connectTimeout = okHttpClient.connectTimeoutMillis();
            this.readTimeout = okHttpClient.readTimeoutMillis();
            this.writeTimeout = okHttpClient.writeTimeoutMillis();
            this.pingInterval = okHttpClient.pingIntervalMillis();
            this.webSocketCloseTimeout = okHttpClient.webSocketCloseTimeout();
            this.minWebSocketMessageToCompress = okHttpClient.minWebSocketMessageToCompress();
            this.routeDatabase = okHttpClient.getRouteDatabase$okhttp();
            this.taskRunner = okHttpClient.getTaskRunner$okhttp();
        }

        @NotNull
        public final Builder dispatcher(@NotNull Dispatcher dispatcher) {
            Builder builder;
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Builder $this$dispatcher_u24lambda_u240 = builder = this;
            boolean bl = false;
            $this$dispatcher_u24lambda_u240.dispatcher = dispatcher;
            return builder;
        }

        @NotNull
        public final Builder connectionPool(@NotNull ConnectionPool connectionPool) {
            Builder builder;
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            Builder $this$connectionPool_u24lambda_u241 = builder = this;
            boolean bl = false;
            $this$connectionPool_u24lambda_u241.connectionPool = connectionPool;
            return builder;
        }

        @NotNull
        public final List<Interceptor> interceptors() {
            return this.interceptors;
        }

        @NotNull
        public final Builder addInterceptor(@NotNull Interceptor interceptor) {
            Builder builder;
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            Builder $this$addInterceptor_u24lambda_u242 = builder = this;
            boolean bl = false;
            ((Collection)$this$addInterceptor_u24lambda_u242.interceptors).add(interceptor);
            return builder;
        }

        @JvmName(name="-addInterceptor")
        @NotNull
        public final Builder -addInterceptor(@NotNull Function1<? super Interceptor.Chain, Response> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            boolean bl = false;
            return this.addInterceptor(new Interceptor(block){
                final /* synthetic */ Function1<Interceptor.Chain, Response> $block;
                {
                    this.$block = $block;
                }

                @NotNull
                public final Response intercept(@NotNull Interceptor.Chain chain) {
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    return this.$block.invoke(chain);
                }
            });
        }

        @NotNull
        public final List<Interceptor> networkInterceptors() {
            return this.networkInterceptors;
        }

        @NotNull
        public final Builder addNetworkInterceptor(@NotNull Interceptor interceptor) {
            Builder builder;
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            Builder $this$addNetworkInterceptor_u24lambda_u243 = builder = this;
            boolean bl = false;
            ((Collection)$this$addNetworkInterceptor_u24lambda_u243.networkInterceptors).add(interceptor);
            return builder;
        }

        @JvmName(name="-addNetworkInterceptor")
        @NotNull
        public final Builder -addNetworkInterceptor(@NotNull Function1<? super Interceptor.Chain, Response> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            boolean bl = false;
            return this.addNetworkInterceptor(new Interceptor(block){
                final /* synthetic */ Function1<Interceptor.Chain, Response> $block;
                {
                    this.$block = $block;
                }

                @NotNull
                public final Response intercept(@NotNull Interceptor.Chain chain) {
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    return this.$block.invoke(chain);
                }
            });
        }

        @NotNull
        public final Builder eventListener(@NotNull EventListener eventListener) {
            Builder builder;
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            Builder $this$eventListener_u24lambda_u244 = builder = this;
            boolean bl = false;
            $this$eventListener_u24lambda_u244.eventListenerFactory = _UtilJvmKt.asFactory(eventListener);
            return builder;
        }

        @NotNull
        public final Builder eventListenerFactory(@NotNull EventListener.Factory eventListenerFactory) {
            Builder builder;
            Intrinsics.checkNotNullParameter(eventListenerFactory, "eventListenerFactory");
            Builder $this$eventListenerFactory_u24lambda_u245 = builder = this;
            boolean bl = false;
            $this$eventListenerFactory_u24lambda_u245.eventListenerFactory = eventListenerFactory;
            return builder;
        }

        @NotNull
        public final Builder retryOnConnectionFailure(boolean retryOnConnectionFailure) {
            Builder builder;
            Builder $this$retryOnConnectionFailure_u24lambda_u246 = builder = this;
            boolean bl = false;
            $this$retryOnConnectionFailure_u24lambda_u246.retryOnConnectionFailure = retryOnConnectionFailure;
            return builder;
        }

        @NotNull
        public final Builder fastFallback(boolean fastFallback) {
            Builder builder;
            Builder $this$fastFallback_u24lambda_u247 = builder = this;
            boolean bl = false;
            $this$fastFallback_u24lambda_u247.fastFallback = fastFallback;
            return builder;
        }

        @NotNull
        public final Builder authenticator(@NotNull Authenticator authenticator) {
            Builder builder;
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            Builder $this$authenticator_u24lambda_u248 = builder = this;
            boolean bl = false;
            $this$authenticator_u24lambda_u248.authenticator = authenticator;
            return builder;
        }

        @NotNull
        public final Builder followRedirects(boolean followRedirects) {
            Builder builder;
            Builder $this$followRedirects_u24lambda_u249 = builder = this;
            boolean bl = false;
            $this$followRedirects_u24lambda_u249.followRedirects = followRedirects;
            return builder;
        }

        @NotNull
        public final Builder followSslRedirects(boolean followProtocolRedirects) {
            Builder builder;
            Builder $this$followSslRedirects_u24lambda_u2410 = builder = this;
            boolean bl = false;
            $this$followSslRedirects_u24lambda_u2410.followSslRedirects = followProtocolRedirects;
            return builder;
        }

        @NotNull
        public final Builder cookieJar(@NotNull CookieJar cookieJar) {
            Builder builder;
            Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
            Builder $this$cookieJar_u24lambda_u2411 = builder = this;
            boolean bl = false;
            $this$cookieJar_u24lambda_u2411.cookieJar = cookieJar;
            return builder;
        }

        @NotNull
        public final Builder cache(@Nullable Cache cache2) {
            Builder builder;
            Builder $this$cache_u24lambda_u2412 = builder = this;
            boolean bl = false;
            $this$cache_u24lambda_u2412.cache = cache2;
            return builder;
        }

        @NotNull
        public final Builder taskRunner$okhttp(@NotNull TaskRunner taskRunner) {
            Builder builder;
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            Builder $this$taskRunner_u24lambda_u2413 = builder = this;
            boolean bl = false;
            $this$taskRunner_u24lambda_u2413.taskRunner = taskRunner;
            return builder;
        }

        @NotNull
        public final Builder dns(@NotNull Dns dns) {
            Builder builder;
            Intrinsics.checkNotNullParameter(dns, "dns");
            Builder $this$dns_u24lambda_u2414 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(dns, $this$dns_u24lambda_u2414.dns)) {
                $this$dns_u24lambda_u2414.routeDatabase = null;
            }
            $this$dns_u24lambda_u2414.dns = dns;
            return builder;
        }

        @NotNull
        public final Builder proxy(@Nullable Proxy proxy) {
            Builder builder;
            Builder $this$proxy_u24lambda_u2415 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(proxy, $this$proxy_u24lambda_u2415.proxy)) {
                $this$proxy_u24lambda_u2415.routeDatabase = null;
            }
            $this$proxy_u24lambda_u2415.proxy = proxy;
            return builder;
        }

        @NotNull
        public final Builder proxySelector(@NotNull ProxySelector proxySelector) {
            Builder builder;
            Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
            Builder $this$proxySelector_u24lambda_u2416 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(proxySelector, $this$proxySelector_u24lambda_u2416.proxySelector)) {
                $this$proxySelector_u24lambda_u2416.routeDatabase = null;
            }
            $this$proxySelector_u24lambda_u2416.proxySelector = proxySelector;
            return builder;
        }

        @NotNull
        public final Builder proxyAuthenticator(@NotNull Authenticator proxyAuthenticator) {
            Builder builder;
            Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
            Builder $this$proxyAuthenticator_u24lambda_u2417 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(proxyAuthenticator, $this$proxyAuthenticator_u24lambda_u2417.proxyAuthenticator)) {
                $this$proxyAuthenticator_u24lambda_u2417.routeDatabase = null;
            }
            $this$proxyAuthenticator_u24lambda_u2417.proxyAuthenticator = proxyAuthenticator;
            return builder;
        }

        @NotNull
        public final Builder socketFactory(@NotNull SocketFactory socketFactory) {
            Builder builder;
            Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
            Builder $this$socketFactory_u24lambda_u2419 = builder = this;
            boolean bl = false;
            if (!(!(socketFactory instanceof SSLSocketFactory))) {
                boolean bl2 = false;
                String string = "socketFactory instanceof SSLSocketFactory";
                throw new IllegalArgumentException(string.toString());
            }
            if (!Intrinsics.areEqual(socketFactory, $this$socketFactory_u24lambda_u2419.socketFactory)) {
                $this$socketFactory_u24lambda_u2419.routeDatabase = null;
            }
            $this$socketFactory_u24lambda_u2419.socketFactory = socketFactory;
            return builder;
        }

        @Deprecated(message="Use the sslSocketFactory overload that accepts a X509TrustManager.", level=DeprecationLevel.ERROR)
        @NotNull
        public final Builder sslSocketFactory(@NotNull SSLSocketFactory sslSocketFactory) {
            Builder builder;
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            Builder $this$sslSocketFactory_u24lambda_u2420 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(sslSocketFactory, $this$sslSocketFactory_u24lambda_u2420.sslSocketFactoryOrNull)) {
                $this$sslSocketFactory_u24lambda_u2420.routeDatabase = null;
            }
            $this$sslSocketFactory_u24lambda_u2420.sslSocketFactoryOrNull = sslSocketFactory;
            X509TrustManager x509TrustManager = Platform.Companion.get().trustManager(sslSocketFactory);
            if (x509TrustManager == null) {
                throw new IllegalStateException("Unable to extract the trust manager on " + Platform.Companion.get() + ", sslSocketFactory is " + sslSocketFactory.getClass());
            }
            $this$sslSocketFactory_u24lambda_u2420.x509TrustManagerOrNull = x509TrustManager;
            Platform platform = Platform.Companion.get();
            X509TrustManager x509TrustManager2 = $this$sslSocketFactory_u24lambda_u2420.x509TrustManagerOrNull;
            Intrinsics.checkNotNull(x509TrustManager2);
            $this$sslSocketFactory_u24lambda_u2420.certificateChainCleaner = platform.buildCertificateChainCleaner(x509TrustManager2);
            return builder;
        }

        @NotNull
        public final Builder sslSocketFactory(@NotNull SSLSocketFactory sslSocketFactory, @NotNull X509TrustManager trustManager) {
            Builder builder;
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            Builder $this$sslSocketFactory_u24lambda_u2421 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(sslSocketFactory, $this$sslSocketFactory_u24lambda_u2421.sslSocketFactoryOrNull) || !Intrinsics.areEqual(trustManager, $this$sslSocketFactory_u24lambda_u2421.x509TrustManagerOrNull)) {
                $this$sslSocketFactory_u24lambda_u2421.routeDatabase = null;
            }
            $this$sslSocketFactory_u24lambda_u2421.sslSocketFactoryOrNull = sslSocketFactory;
            $this$sslSocketFactory_u24lambda_u2421.certificateChainCleaner = CertificateChainCleaner.Companion.get(trustManager);
            $this$sslSocketFactory_u24lambda_u2421.x509TrustManagerOrNull = trustManager;
            return builder;
        }

        @NotNull
        public final Builder connectionSpecs(@NotNull List<ConnectionSpec> connectionSpecs) {
            Builder builder;
            Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
            Builder $this$connectionSpecs_u24lambda_u2422 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(connectionSpecs, $this$connectionSpecs_u24lambda_u2422.connectionSpecs)) {
                $this$connectionSpecs_u24lambda_u2422.routeDatabase = null;
            }
            $this$connectionSpecs_u24lambda_u2422.connectionSpecs = _UtilJvmKt.toImmutableList(connectionSpecs);
            return builder;
        }

        @NotNull
        public final Builder protocols(@NotNull List<? extends Protocol> protocols) {
            Builder builder;
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            Builder $this$protocols_u24lambda_u2427 = builder = this;
            boolean bl = false;
            List protocolsCopy = CollectionsKt.toMutableList((Collection)protocols);
            if (!(protocolsCopy.contains((Object)Protocol.H2_PRIOR_KNOWLEDGE) || protocolsCopy.contains((Object)Protocol.HTTP_1_1))) {
                boolean $i$a$-require-OkHttpClient$Builder$protocols$1$52 = false;
                String $i$a$-require-OkHttpClient$Builder$protocols$1$52 = "protocols must contain h2_prior_knowledge or http/1.1: " + protocolsCopy;
                throw new IllegalArgumentException($i$a$-require-OkHttpClient$Builder$protocols$1$52.toString());
            }
            if (!(!protocolsCopy.contains((Object)Protocol.H2_PRIOR_KNOWLEDGE) || protocolsCopy.size() <= 1)) {
                boolean $i$a$-require-OkHttpClient$Builder$protocols$1$62 = false;
                String $i$a$-require-OkHttpClient$Builder$protocols$1$62 = "protocols containing h2_prior_knowledge cannot use other protocols: " + protocolsCopy;
                throw new IllegalArgumentException($i$a$-require-OkHttpClient$Builder$protocols$1$62.toString());
            }
            if (!(!protocolsCopy.contains((Object)Protocol.HTTP_1_0))) {
                boolean $i$a$-require-OkHttpClient$Builder$protocols$1$72 = false;
                String $i$a$-require-OkHttpClient$Builder$protocols$1$72 = "protocols must not contain http/1.0: " + protocolsCopy;
                throw new IllegalArgumentException($i$a$-require-OkHttpClient$Builder$protocols$1$72.toString());
            }
            Intrinsics.checkNotNull(protocolsCopy, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            if (!(!protocolsCopy.contains(null))) {
                boolean bl2 = false;
                String string = "protocols must not contain null";
                throw new IllegalArgumentException(string.toString());
            }
            protocolsCopy.remove((Object)Protocol.SPDY_3);
            if (!Intrinsics.areEqual(protocolsCopy, $this$protocols_u24lambda_u2427.protocols)) {
                $this$protocols_u24lambda_u2427.routeDatabase = null;
            }
            List list = Collections.unmodifiableList(protocolsCopy);
            Intrinsics.checkNotNullExpressionValue(list, "unmodifiableList(...)");
            $this$protocols_u24lambda_u2427.protocols = list;
            return builder;
        }

        @NotNull
        public final Builder hostnameVerifier(@NotNull HostnameVerifier hostnameVerifier) {
            Builder builder;
            Intrinsics.checkNotNullParameter(hostnameVerifier, "hostnameVerifier");
            Builder $this$hostnameVerifier_u24lambda_u2428 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(hostnameVerifier, $this$hostnameVerifier_u24lambda_u2428.hostnameVerifier)) {
                $this$hostnameVerifier_u24lambda_u2428.routeDatabase = null;
            }
            $this$hostnameVerifier_u24lambda_u2428.hostnameVerifier = hostnameVerifier;
            return builder;
        }

        @NotNull
        public final Builder certificatePinner(@NotNull CertificatePinner certificatePinner) {
            Builder builder;
            Intrinsics.checkNotNullParameter(certificatePinner, "certificatePinner");
            Builder $this$certificatePinner_u24lambda_u2429 = builder = this;
            boolean bl = false;
            if (!Intrinsics.areEqual(certificatePinner, $this$certificatePinner_u24lambda_u2429.certificatePinner)) {
                $this$certificatePinner_u24lambda_u2429.routeDatabase = null;
            }
            $this$certificatePinner_u24lambda_u2429.certificatePinner = certificatePinner;
            return builder;
        }

        @NotNull
        public final Builder callTimeout(long timeout2, @NotNull TimeUnit unit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)unit, "unit");
            Builder $this$callTimeout_u24lambda_u2430 = builder = this;
            boolean bl = false;
            $this$callTimeout_u24lambda_u2430.callTimeout = _UtilJvmKt.checkDuration("timeout", timeout2, unit);
            return builder;
        }

        @SuppressLint(value={"NewApi"})
        @IgnoreJRERequirement
        @NotNull
        public final Builder callTimeout(@NotNull Duration duration) {
            Builder builder;
            Intrinsics.checkNotNullParameter(duration, "duration");
            Builder $this$callTimeout_u24lambda_u2431 = builder = this;
            boolean bl = false;
            $this$callTimeout_u24lambda_u2431.callTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return builder;
        }

        @NotNull
        public final Builder callTimeout-LRDsOJo(long duration) {
            Builder builder;
            Builder $this$callTimeout_LRDsOJo_u24lambda_u2432 = builder = this;
            boolean bl = false;
            $this$callTimeout_LRDsOJo_u24lambda_u2432.callTimeout = _UtilJvmKt.checkDuration-HG0u8IE("duration", duration);
            return builder;
        }

        @NotNull
        public final Builder connectTimeout(long timeout2, @NotNull TimeUnit unit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)unit, "unit");
            Builder $this$connectTimeout_u24lambda_u2433 = builder = this;
            boolean bl = false;
            $this$connectTimeout_u24lambda_u2433.connectTimeout = _UtilJvmKt.checkDuration("timeout", timeout2, unit);
            return builder;
        }

        @SuppressLint(value={"NewApi"})
        @IgnoreJRERequirement
        @NotNull
        public final Builder connectTimeout(@NotNull Duration duration) {
            Builder builder;
            Intrinsics.checkNotNullParameter(duration, "duration");
            Builder $this$connectTimeout_u24lambda_u2434 = builder = this;
            boolean bl = false;
            $this$connectTimeout_u24lambda_u2434.connectTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return builder;
        }

        @NotNull
        public final Builder connectTimeout-LRDsOJo(long duration) {
            Builder builder;
            Builder $this$connectTimeout_LRDsOJo_u24lambda_u2435 = builder = this;
            boolean bl = false;
            $this$connectTimeout_LRDsOJo_u24lambda_u2435.connectTimeout = _UtilJvmKt.checkDuration-HG0u8IE("duration", duration);
            return builder;
        }

        @NotNull
        public final Builder readTimeout(long timeout2, @NotNull TimeUnit unit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)unit, "unit");
            Builder $this$readTimeout_u24lambda_u2436 = builder = this;
            boolean bl = false;
            $this$readTimeout_u24lambda_u2436.readTimeout = _UtilJvmKt.checkDuration("timeout", timeout2, unit);
            return builder;
        }

        @SuppressLint(value={"NewApi"})
        @IgnoreJRERequirement
        @NotNull
        public final Builder readTimeout(@NotNull Duration duration) {
            Builder builder;
            Intrinsics.checkNotNullParameter(duration, "duration");
            Builder $this$readTimeout_u24lambda_u2437 = builder = this;
            boolean bl = false;
            $this$readTimeout_u24lambda_u2437.readTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return builder;
        }

        @NotNull
        public final Builder readTimeout-LRDsOJo(long duration) {
            Builder builder;
            Builder $this$readTimeout_LRDsOJo_u24lambda_u2438 = builder = this;
            boolean bl = false;
            $this$readTimeout_LRDsOJo_u24lambda_u2438.readTimeout = _UtilJvmKt.checkDuration-HG0u8IE("duration", duration);
            return builder;
        }

        @NotNull
        public final Builder writeTimeout(long timeout2, @NotNull TimeUnit unit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)unit, "unit");
            Builder $this$writeTimeout_u24lambda_u2439 = builder = this;
            boolean bl = false;
            $this$writeTimeout_u24lambda_u2439.writeTimeout = _UtilJvmKt.checkDuration("timeout", timeout2, unit);
            return builder;
        }

        @SuppressLint(value={"NewApi"})
        @IgnoreJRERequirement
        @NotNull
        public final Builder writeTimeout(@NotNull Duration duration) {
            Builder builder;
            Intrinsics.checkNotNullParameter(duration, "duration");
            Builder $this$writeTimeout_u24lambda_u2440 = builder = this;
            boolean bl = false;
            $this$writeTimeout_u24lambda_u2440.writeTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return builder;
        }

        @NotNull
        public final Builder writeTimeout-LRDsOJo(long duration) {
            Builder builder;
            Builder $this$writeTimeout_LRDsOJo_u24lambda_u2441 = builder = this;
            boolean bl = false;
            $this$writeTimeout_LRDsOJo_u24lambda_u2441.writeTimeout = _UtilJvmKt.checkDuration-HG0u8IE("duration", duration);
            return builder;
        }

        @NotNull
        public final Builder pingInterval(long interval, @NotNull TimeUnit unit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)unit, "unit");
            Builder $this$pingInterval_u24lambda_u2442 = builder = this;
            boolean bl = false;
            $this$pingInterval_u24lambda_u2442.pingInterval = _UtilJvmKt.checkDuration("interval", interval, unit);
            return builder;
        }

        @SuppressLint(value={"NewApi"})
        @IgnoreJRERequirement
        @NotNull
        public final Builder pingInterval(@NotNull Duration duration) {
            Builder builder;
            Intrinsics.checkNotNullParameter(duration, "duration");
            Builder $this$pingInterval_u24lambda_u2443 = builder = this;
            boolean bl = false;
            $this$pingInterval_u24lambda_u2443.pingInterval(duration.toMillis(), TimeUnit.MILLISECONDS);
            return builder;
        }

        @NotNull
        public final Builder pingInterval-LRDsOJo(long duration) {
            Builder builder;
            Builder $this$pingInterval_LRDsOJo_u24lambda_u2444 = builder = this;
            boolean bl = false;
            $this$pingInterval_LRDsOJo_u24lambda_u2444.pingInterval = _UtilJvmKt.checkDuration-HG0u8IE("duration", duration);
            return builder;
        }

        @NotNull
        public final Builder webSocketCloseTimeout(long timeout2, @NotNull TimeUnit unit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)unit, "unit");
            Builder $this$webSocketCloseTimeout_u24lambda_u2445 = builder = this;
            boolean bl = false;
            $this$webSocketCloseTimeout_u24lambda_u2445.webSocketCloseTimeout = _UtilJvmKt.checkDuration("webSocketCloseTimeout", timeout2, unit);
            return builder;
        }

        @SuppressLint(value={"NewApi"})
        @IgnoreJRERequirement
        @NotNull
        public final Builder webSocketCloseTimeout(@NotNull Duration duration) {
            Builder builder;
            Intrinsics.checkNotNullParameter(duration, "duration");
            Builder $this$webSocketCloseTimeout_u24lambda_u2446 = builder = this;
            boolean bl = false;
            $this$webSocketCloseTimeout_u24lambda_u2446.webSocketCloseTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
            return builder;
        }

        @NotNull
        public final Builder webSocketCloseTimeout-LRDsOJo(long duration) {
            Builder builder;
            Builder $this$webSocketCloseTimeout_LRDsOJo_u24lambda_u2447 = builder = this;
            boolean bl = false;
            $this$webSocketCloseTimeout_LRDsOJo_u24lambda_u2447.webSocketCloseTimeout = _UtilJvmKt.checkDuration-HG0u8IE("duration", duration);
            return builder;
        }

        @NotNull
        public final Builder minWebSocketMessageToCompress(long bytes) {
            Builder builder;
            Builder $this$minWebSocketMessageToCompress_u24lambda_u2449 = builder = this;
            boolean bl = false;
            if (!(bytes >= 0L)) {
                boolean bl2 = false;
                String string = "minWebSocketMessageToCompress must be positive: " + bytes;
                throw new IllegalArgumentException(string.toString());
            }
            $this$minWebSocketMessageToCompress_u24lambda_u2449.minWebSocketMessageToCompress = bytes;
            return builder;
        }

        @NotNull
        public final OkHttpClient build() {
            return new OkHttpClient(this);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007\u00a8\u0006\u000b"}, d2={"Lokhttp3/OkHttpClient$Companion;", "", "()V", "DEFAULT_CONNECTION_SPECS", "", "Lokhttp3/ConnectionSpec;", "getDEFAULT_CONNECTION_SPECS$okhttp", "()Ljava/util/List;", "DEFAULT_PROTOCOLS", "Lokhttp3/Protocol;", "getDEFAULT_PROTOCOLS$okhttp", "okhttp"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
            return DEFAULT_PROTOCOLS;
        }

        @NotNull
        public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
            return DEFAULT_CONNECTION_SPECS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

