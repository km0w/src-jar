/*
 * Decompiled with CFR 0.152.
 */
package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import okhttp3.Headers;
import okhttp3.internal._CacheControlCommonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u0000 %2\u00020\u0001:\u0002$%Bq\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\r\u0010\u000f\u001a\u00020\u0003H\u0007\u00a2\u0006\u0002\b\u0019J\r\u0010\u0005\u001a\u00020\u0006H\u0007\u00a2\u0006\u0002\b\u001aJ\r\u0010\u000b\u001a\u00020\u0006H\u0007\u00a2\u0006\u0002\b\u001bJ\r\u0010\f\u001a\u00020\u0006H\u0007\u00a2\u0006\u0002\b\u001cJ\r\u0010\n\u001a\u00020\u0003H\u0007\u00a2\u0006\u0002\b\u001dJ\r\u0010\u0002\u001a\u00020\u0003H\u0007\u00a2\u0006\u0002\b\u001eJ\r\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0002\b\u001fJ\r\u0010\u000e\u001a\u00020\u0003H\u0007\u00a2\u0006\u0002\b J\r\u0010\r\u001a\u00020\u0003H\u0007\u00a2\u0006\u0002\b!J\r\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0002\b\"J\b\u0010#\u001a\u00020\u0011H\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000f\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0013\u0010\u0005\u001a\u00020\u00068\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0018R\u0013\u0010\u000b\u001a\u00020\u00068\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0013\u0010\f\u001a\u00020\u00068\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0018R\u0013\u0010\n\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0013\u0010\u0002\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0017R\u0013\u0010\u0004\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0017R\u0013\u0010\u000e\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0017R\u0013\u0010\r\u001a\u00020\u00038\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0017R\u0013\u0010\u0007\u001a\u00020\u00068\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0018\u00a8\u0006&"}, d2={"Lokhttp3/CacheControl;", "", "noCache", "", "noStore", "maxAgeSeconds", "", "sMaxAgeSeconds", "isPrivate", "isPublic", "mustRevalidate", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "headerValue", "", "(ZZIIZZZIIZZZLjava/lang/String;)V", "getHeaderValue$okhttp", "()Ljava/lang/String;", "setHeaderValue$okhttp", "(Ljava/lang/String;)V", "()Z", "()I", "-deprecated_immutable", "-deprecated_maxAgeSeconds", "-deprecated_maxStaleSeconds", "-deprecated_minFreshSeconds", "-deprecated_mustRevalidate", "-deprecated_noCache", "-deprecated_noStore", "-deprecated_noTransform", "-deprecated_onlyIfCached", "-deprecated_sMaxAgeSeconds", "toString", "Builder", "Companion", "okhttp"})
public final class CacheControl {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final boolean noCache;
    private final boolean noStore;
    private final int maxAgeSeconds;
    private final int sMaxAgeSeconds;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final boolean mustRevalidate;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean onlyIfCached;
    private final boolean noTransform;
    private final boolean immutable;
    @Nullable
    private String headerValue;
    @JvmField
    @NotNull
    public static final CacheControl FORCE_NETWORK = _CacheControlCommonKt.commonForceNetwork(Companion);
    @JvmField
    @NotNull
    public static final CacheControl FORCE_CACHE = _CacheControlCommonKt.commonForceCache(Companion);

    public CacheControl(boolean noCache, boolean noStore, int maxAgeSeconds, int sMaxAgeSeconds, boolean isPrivate, boolean isPublic, boolean mustRevalidate, int maxStaleSeconds, int minFreshSeconds, boolean onlyIfCached, boolean noTransform, boolean immutable, @Nullable String headerValue) {
        this.noCache = noCache;
        this.noStore = noStore;
        this.maxAgeSeconds = maxAgeSeconds;
        this.sMaxAgeSeconds = sMaxAgeSeconds;
        this.isPrivate = isPrivate;
        this.isPublic = isPublic;
        this.mustRevalidate = mustRevalidate;
        this.maxStaleSeconds = maxStaleSeconds;
        this.minFreshSeconds = minFreshSeconds;
        this.onlyIfCached = onlyIfCached;
        this.noTransform = noTransform;
        this.immutable = immutable;
        this.headerValue = headerValue;
    }

    @JvmName(name="noCache")
    public final boolean noCache() {
        return this.noCache;
    }

    @JvmName(name="noStore")
    public final boolean noStore() {
        return this.noStore;
    }

    @JvmName(name="maxAgeSeconds")
    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @JvmName(name="sMaxAgeSeconds")
    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    @JvmName(name="mustRevalidate")
    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    @JvmName(name="maxStaleSeconds")
    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @JvmName(name="minFreshSeconds")
    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @JvmName(name="onlyIfCached")
    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    @JvmName(name="noTransform")
    public final boolean noTransform() {
        return this.noTransform;
    }

    @JvmName(name="immutable")
    public final boolean immutable() {
        return this.immutable;
    }

    @Nullable
    public final String getHeaderValue$okhttp() {
        return this.headerValue;
    }

    public final void setHeaderValue$okhttp(@Nullable String string) {
        this.headerValue = string;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="noCache", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_noCache")
    public final boolean -deprecated_noCache() {
        return this.noCache;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="noStore", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_noStore")
    public final boolean -deprecated_noStore() {
        return this.noStore;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="maxAgeSeconds", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_maxAgeSeconds")
    public final int -deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="sMaxAgeSeconds", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_sMaxAgeSeconds")
    public final int -deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="mustRevalidate", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_mustRevalidate")
    public final boolean -deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="maxStaleSeconds", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_maxStaleSeconds")
    public final int -deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="minFreshSeconds", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_minFreshSeconds")
    public final int -deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="onlyIfCached", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_onlyIfCached")
    public final boolean -deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="noTransform", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_noTransform")
    public final boolean -deprecated_noTransform() {
        return this.noTransform;
    }

    @Deprecated(message="moved to val", replaceWith=@ReplaceWith(expression="immutable", imports={}), level=DeprecationLevel.ERROR)
    @JvmName(name="-deprecated_immutable")
    public final boolean -deprecated_immutable() {
        return this.immutable;
    }

    @NotNull
    public String toString() {
        return _CacheControlCommonKt.commonToString(this);
    }

    @JvmStatic
    @NotNull
    public static final CacheControl parse(@NotNull Headers headers2) {
        return Companion.parse(headers2);
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010!\u001a\u00020\"J\u0006\u0010\u0003\u001a\u00020\u0000J\u0016\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020%J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020&\u00f8\u0001\u0000\u00a2\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\n2\u0006\u0010$\u001a\u00020%J\u0018\u0010)\u001a\u00020\u00002\u0006\u0010)\u001a\u00020&\u00f8\u0001\u0000\u00a2\u0006\u0004\b*\u0010(J\u0016\u0010+\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\n2\u0006\u0010$\u001a\u00020%J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010+\u001a\u00020&\u00f8\u0001\u0000\u00a2\u0006\u0004\b,\u0010(J\u0006\u0010\u0015\u001a\u00020\u0000J\u0006\u0010\u0018\u001a\u00020\u0000J\u0006\u0010\u001b\u001a\u00020\u0000J\u0006\u0010\u001e\u001a\u00020\u0000R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0004X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006-"}, d2={"Lokhttp3/CacheControl$Builder;", "", "()V", "immutable", "", "getImmutable$okhttp", "()Z", "setImmutable$okhttp", "(Z)V", "maxAgeSeconds", "", "getMaxAgeSeconds$okhttp", "()I", "setMaxAgeSeconds$okhttp", "(I)V", "maxStaleSeconds", "getMaxStaleSeconds$okhttp", "setMaxStaleSeconds$okhttp", "minFreshSeconds", "getMinFreshSeconds$okhttp", "setMinFreshSeconds$okhttp", "noCache", "getNoCache$okhttp", "setNoCache$okhttp", "noStore", "getNoStore$okhttp", "setNoStore$okhttp", "noTransform", "getNoTransform$okhttp", "setNoTransform$okhttp", "onlyIfCached", "getOnlyIfCached$okhttp", "setOnlyIfCached$okhttp", "build", "Lokhttp3/CacheControl;", "maxAge", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/Duration;", "maxAge-LRDsOJo", "(J)Lokhttp3/CacheControl$Builder;", "maxStale", "maxStale-LRDsOJo", "minFresh", "minFresh-LRDsOJo", "okhttp"})
    @SourceDebugExtension(value={"SMAP\nCacheControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheControl.kt\nokhttp3/CacheControl$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n1#2:287\n*E\n"})
    public static final class Builder {
        private boolean noCache;
        private boolean noStore;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean onlyIfCached;
        private boolean noTransform;
        private boolean immutable;

        public final boolean getNoCache$okhttp() {
            return this.noCache;
        }

        public final void setNoCache$okhttp(boolean bl) {
            this.noCache = bl;
        }

        public final boolean getNoStore$okhttp() {
            return this.noStore;
        }

        public final void setNoStore$okhttp(boolean bl) {
            this.noStore = bl;
        }

        public final int getMaxAgeSeconds$okhttp() {
            return this.maxAgeSeconds;
        }

        public final void setMaxAgeSeconds$okhttp(int n) {
            this.maxAgeSeconds = n;
        }

        public final int getMaxStaleSeconds$okhttp() {
            return this.maxStaleSeconds;
        }

        public final void setMaxStaleSeconds$okhttp(int n) {
            this.maxStaleSeconds = n;
        }

        public final int getMinFreshSeconds$okhttp() {
            return this.minFreshSeconds;
        }

        public final void setMinFreshSeconds$okhttp(int n) {
            this.minFreshSeconds = n;
        }

        public final boolean getOnlyIfCached$okhttp() {
            return this.onlyIfCached;
        }

        public final void setOnlyIfCached$okhttp(boolean bl) {
            this.onlyIfCached = bl;
        }

        public final boolean getNoTransform$okhttp() {
            return this.noTransform;
        }

        public final void setNoTransform$okhttp(boolean bl) {
            this.noTransform = bl;
        }

        public final boolean getImmutable$okhttp() {
            return this.immutable;
        }

        public final void setImmutable$okhttp(boolean bl) {
            this.immutable = bl;
        }

        @NotNull
        public final Builder noCache() {
            return _CacheControlCommonKt.commonNoCache(this);
        }

        @NotNull
        public final Builder noStore() {
            return _CacheControlCommonKt.commonNoStore(this);
        }

        @NotNull
        public final Builder onlyIfCached() {
            return _CacheControlCommonKt.commonOnlyIfCached(this);
        }

        @NotNull
        public final Builder noTransform() {
            return _CacheControlCommonKt.commonNoTransform(this);
        }

        @NotNull
        public final Builder immutable() {
            return _CacheControlCommonKt.commonImmutable(this);
        }

        @NotNull
        public final Builder maxAge-LRDsOJo(long maxAge) {
            Builder builder;
            Builder $this$maxAge_LRDsOJo_u24lambda_u241 = builder = this;
            boolean bl = false;
            long maxAgeSeconds = Duration.getInWholeSeconds-impl(maxAge);
            if (!(maxAgeSeconds >= 0L)) {
                boolean bl2 = false;
                String string = "maxAge < 0: " + maxAgeSeconds;
                throw new IllegalArgumentException(string.toString());
            }
            $this$maxAge_LRDsOJo_u24lambda_u241.maxAgeSeconds = _CacheControlCommonKt.commonClampToInt(maxAgeSeconds);
            return builder;
        }

        @NotNull
        public final Builder maxStale-LRDsOJo(long maxStale) {
            Builder builder;
            Builder $this$maxStale_LRDsOJo_u24lambda_u243 = builder = this;
            boolean bl = false;
            long maxStaleSeconds = Duration.getInWholeSeconds-impl(maxStale);
            if (!(maxStaleSeconds >= 0L)) {
                boolean bl2 = false;
                String string = "maxStale < 0: " + maxStaleSeconds;
                throw new IllegalArgumentException(string.toString());
            }
            $this$maxStale_LRDsOJo_u24lambda_u243.maxStaleSeconds = _CacheControlCommonKt.commonClampToInt(maxStaleSeconds);
            return builder;
        }

        @NotNull
        public final Builder minFresh-LRDsOJo(long minFresh) {
            Builder builder;
            Builder $this$minFresh_LRDsOJo_u24lambda_u245 = builder = this;
            boolean bl = false;
            long minFreshSeconds = Duration.getInWholeSeconds-impl(minFresh);
            if (!(minFreshSeconds >= 0L)) {
                boolean bl2 = false;
                String string = "minFresh < 0: " + minFreshSeconds;
                throw new IllegalArgumentException(string.toString());
            }
            $this$minFresh_LRDsOJo_u24lambda_u245.minFreshSeconds = _CacheControlCommonKt.commonClampToInt(minFreshSeconds);
            return builder;
        }

        @NotNull
        public final Builder maxAge(int maxAge, @NotNull TimeUnit timeUnit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)timeUnit, "timeUnit");
            Builder $this$maxAge_u24lambda_u247 = builder = this;
            boolean bl = false;
            if (!(maxAge >= 0)) {
                boolean bl2 = false;
                String string = "maxAge < 0: " + maxAge;
                throw new IllegalArgumentException(string.toString());
            }
            long maxAgeSecondsLong = timeUnit.toSeconds(maxAge);
            $this$maxAge_u24lambda_u247.maxAgeSeconds = _CacheControlCommonKt.commonClampToInt(maxAgeSecondsLong);
            return builder;
        }

        @NotNull
        public final Builder maxStale(int maxStale, @NotNull TimeUnit timeUnit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)timeUnit, "timeUnit");
            Builder $this$maxStale_u24lambda_u249 = builder = this;
            boolean bl = false;
            if (!(maxStale >= 0)) {
                boolean bl2 = false;
                String string = "maxStale < 0: " + maxStale;
                throw new IllegalArgumentException(string.toString());
            }
            long maxStaleSecondsLong = timeUnit.toSeconds(maxStale);
            $this$maxStale_u24lambda_u249.maxStaleSeconds = _CacheControlCommonKt.commonClampToInt(maxStaleSecondsLong);
            return builder;
        }

        @NotNull
        public final Builder minFresh(int minFresh, @NotNull TimeUnit timeUnit) {
            Builder builder;
            Intrinsics.checkNotNullParameter((Object)timeUnit, "timeUnit");
            Builder $this$minFresh_u24lambda_u2411 = builder = this;
            boolean bl = false;
            if (!(minFresh >= 0)) {
                boolean bl2 = false;
                String string = "minFresh < 0: " + minFresh;
                throw new IllegalArgumentException(string.toString());
            }
            long minFreshSecondsLong = timeUnit.toSeconds(minFresh);
            $this$minFresh_u24lambda_u2411.minFreshSeconds = _CacheControlCommonKt.commonClampToInt(minFreshSecondsLong);
            return builder;
        }

        @NotNull
        public final CacheControl build() {
            return _CacheControlCommonKt.commonBuild(this);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lokhttp3/CacheControl$Companion;", "", "()V", "FORCE_CACHE", "Lokhttp3/CacheControl;", "FORCE_NETWORK", "parse", "headers", "Lokhttp3/Headers;", "okhttp"})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final CacheControl parse(@NotNull Headers headers2) {
            Intrinsics.checkNotNullParameter(headers2, "headers");
            return _CacheControlCommonKt.commonParse(this, headers2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

