/*
 * Decompiled with CFR 0.152.
 */
package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.ConnectionListener;
import okhttp3.ExperimentalOkHttpApi;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.ConnectionUser;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.FastFallbackExchangeFinder;
import okhttp3.internal.connection.ForceConnectRoutePlanner;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RealRoutePlanner;
import okhttp3.internal.connection.RouteDatabase;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0089\u0001\b\u0010\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016B/\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u0017B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0018B\u0007\b\u0016\u00a2\u0006\u0002\u0010\u0019B\u000f\b\u0000\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\u0002\u0010\u001cJ\u0006\u0010!\u001a\u00020\u0003J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u0003J\u0018\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0007R\u0014\u0010\n\u001a\u00020\u000b8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001a\u001a\u00020\u001bX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u0006+"}, d2={"Lokhttp3/ConnectionPool;", "", "maxIdleConnections", "", "keepAliveDuration", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "connectionListener", "Lokhttp3/ConnectionListener;", "readTimeoutMillis", "writeTimeoutMillis", "socketConnectTimeoutMillis", "socketReadTimeoutMillis", "pingIntervalMillis", "retryOnConnectionFailure", "", "fastFallback", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "(IJLjava/util/concurrent/TimeUnit;Lokhttp3/internal/concurrent/TaskRunner;Lokhttp3/ConnectionListener;IIIIIZZLokhttp3/internal/connection/RouteDatabase;)V", "(IJLjava/util/concurrent/TimeUnit;Lokhttp3/ConnectionListener;)V", "(IJLjava/util/concurrent/TimeUnit;)V", "()V", "delegate", "Lokhttp3/internal/connection/RealConnectionPool;", "(Lokhttp3/internal/connection/RealConnectionPool;)V", "getConnectionListener$okhttp", "()Lokhttp3/ConnectionListener;", "getDelegate$okhttp", "()Lokhttp3/internal/connection/RealConnectionPool;", "connectionCount", "evictAll", "", "idleConnectionCount", "setPolicy", "address", "Lokhttp3/Address;", "policy", "Lokhttp3/ConnectionPool$AddressPolicy;", "AddressPolicy", "okhttp"})
public final class ConnectionPool {
    @NotNull
    private final RealConnectionPool delegate;

    public ConnectionPool(@NotNull RealConnectionPool delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @NotNull
    public final RealConnectionPool getDelegate$okhttp() {
        return this.delegate;
    }

    public ConnectionPool(int maxIdleConnections, long keepAliveDuration, @NotNull TimeUnit timeUnit, final @NotNull TaskRunner taskRunner, @NotNull ConnectionListener connectionListener, final int readTimeoutMillis, final int writeTimeoutMillis, final int socketConnectTimeoutMillis, final int socketReadTimeoutMillis, final int pingIntervalMillis, final boolean retryOnConnectionFailure, final boolean fastFallback, final @NotNull RouteDatabase routeDatabase) {
        Intrinsics.checkNotNullParameter((Object)timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        this(new RealConnectionPool(taskRunner, maxIdleConnections, keepAliveDuration, timeUnit, connectionListener, (Function3<? super RealConnectionPool, ? super Address, ? super ConnectionUser, ? extends ExchangeFinder>)new Function3<RealConnectionPool, Address, ConnectionUser, ExchangeFinder>(){

            @Override
            @NotNull
            public final ExchangeFinder invoke(@NotNull RealConnectionPool pool, @NotNull Address address, @NotNull ConnectionUser user) {
                Intrinsics.checkNotNullParameter(pool, "pool");
                Intrinsics.checkNotNullParameter(address, "address");
                Intrinsics.checkNotNullParameter(user, "user");
                return new FastFallbackExchangeFinder(new ForceConnectRoutePlanner(new RealRoutePlanner(taskRunner, pool, readTimeoutMillis, writeTimeoutMillis, socketConnectTimeoutMillis, socketReadTimeoutMillis, pingIntervalMillis, retryOnConnectionFailure, fastFallback, address, routeDatabase, user)), taskRunner);
            }
        }));
    }

    public /* synthetic */ ConnectionPool(int n, long l, TimeUnit timeUnit, TaskRunner taskRunner, ConnectionListener connectionListener, int n2, int n3, int n4, int n5, int n6, boolean bl, boolean bl2, RouteDatabase routeDatabase, int n7, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n7 & 1) != 0) {
            n = 5;
        }
        if ((n7 & 2) != 0) {
            l = 5L;
        }
        if ((n7 & 4) != 0) {
            timeUnit = TimeUnit.MINUTES;
        }
        if ((n7 & 8) != 0) {
            taskRunner = TaskRunner.INSTANCE;
        }
        if ((n7 & 0x10) != 0) {
            connectionListener = ConnectionListener.Companion.getNONE();
        }
        if ((n7 & 0x20) != 0) {
            n2 = 10000;
        }
        if ((n7 & 0x40) != 0) {
            n3 = 10000;
        }
        if ((n7 & 0x80) != 0) {
            n4 = 10000;
        }
        if ((n7 & 0x100) != 0) {
            n5 = 10000;
        }
        if ((n7 & 0x200) != 0) {
            n6 = 10000;
        }
        if ((n7 & 0x400) != 0) {
            bl = true;
        }
        if ((n7 & 0x800) != 0) {
            bl2 = true;
        }
        if ((n7 & 0x1000) != 0) {
            routeDatabase = new RouteDatabase();
        }
        this(n, l, timeUnit, taskRunner, connectionListener, n2, n3, n4, n5, n6, bl, bl2, routeDatabase);
    }

    @ExperimentalOkHttpApi
    public ConnectionPool(int maxIdleConnections, long keepAliveDuration, @NotNull TimeUnit timeUnit, @NotNull ConnectionListener connectionListener) {
        Intrinsics.checkNotNullParameter((Object)timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(connectionListener, "connectionListener");
        TaskRunner taskRunner = TaskRunner.INSTANCE;
        this(maxIdleConnections, keepAliveDuration, timeUnit, taskRunner, connectionListener, 0, 0, 0, 0, 0, false, false, null, 8160, null);
    }

    public /* synthetic */ ConnectionPool(int n, long l, TimeUnit timeUnit, ConnectionListener connectionListener, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            n = 5;
        }
        if ((n2 & 2) != 0) {
            l = 5L;
        }
        if ((n2 & 4) != 0) {
            timeUnit = TimeUnit.MINUTES;
        }
        if ((n2 & 8) != 0) {
            connectionListener = ConnectionListener.Companion.getNONE();
        }
        this(n, l, timeUnit, connectionListener);
    }

    public ConnectionPool(int maxIdleConnections, long keepAliveDuration, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter((Object)timeUnit, "timeUnit");
        this(maxIdleConnections, keepAliveDuration, timeUnit, TaskRunner.INSTANCE, ConnectionListener.Companion.getNONE(), 0, 0, 0, 0, 0, false, false, null, 8160, null);
    }

    public ConnectionPool() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public final int idleConnectionCount() {
        return this.delegate.idleConnectionCount();
    }

    public final int connectionCount() {
        return this.delegate.connectionCount();
    }

    @NotNull
    public final ConnectionListener getConnectionListener$okhttp() {
        return this.delegate.getConnectionListener$okhttp();
    }

    public final void evictAll() {
        this.delegate.evictAll();
    }

    @ExperimentalOkHttpApi
    public final void setPolicy(@NotNull Address address, @NotNull AddressPolicy policy) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(policy, "policy");
        this.delegate.setPolicy(address, policy);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lokhttp3/ConnectionPool$AddressPolicy;", "", "minimumConcurrentCalls", "", "backoffDelayMillis", "", "backoffJitterMillis", "(IJI)V", "okhttp"})
    public static final class AddressPolicy {
        @JvmField
        public final int minimumConcurrentCalls;
        @JvmField
        public final long backoffDelayMillis;
        @JvmField
        public final int backoffJitterMillis;

        public AddressPolicy(int minimumConcurrentCalls, long backoffDelayMillis, int backoffJitterMillis) {
            this.minimumConcurrentCalls = minimumConcurrentCalls;
            this.backoffDelayMillis = backoffDelayMillis;
            this.backoffJitterMillis = backoffJitterMillis;
        }

        public /* synthetic */ AddressPolicy(int n, long l, int n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n3 & 1) != 0) {
                n = 0;
            }
            if ((n3 & 2) != 0) {
                l = 60000L;
            }
            if ((n3 & 4) != 0) {
                n2 = 100;
            }
            this(n, l, n2);
        }

        public AddressPolicy() {
            this(0, 0L, 0, 7, null);
        }
    }
}

