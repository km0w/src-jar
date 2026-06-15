/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.internal._UtilCommonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\t\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\n\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\f\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\r\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0001H\u0000\u001a\u001e\u0010\u0013\u001a\u00020\u0004*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0002\u00a8\u0006\u0016"}, d2={"commonBuild", "Lokhttp3/CacheControl;", "Lokhttp3/CacheControl$Builder;", "commonClampToInt", "", "", "commonForceCache", "Lokhttp3/CacheControl$Companion;", "commonForceNetwork", "commonImmutable", "commonNoCache", "commonNoStore", "commonNoTransform", "commonOnlyIfCached", "commonParse", "headers", "Lokhttp3/Headers;", "commonToString", "", "indexOfElement", "characters", "startIndex", "okhttp"})
public final class _CacheControlCommonKt {
    @NotNull
    public static final String commonToString(@NotNull CacheControl $this$commonToString) {
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        String result2 = $this$commonToString.getHeaderValue$okhttp();
        if (result2 == null) {
            StringBuilder stringBuilder;
            StringBuilder $this$commonToString_u24lambda_u240 = stringBuilder = new StringBuilder();
            boolean bl = false;
            if ($this$commonToString.noCache()) {
                $this$commonToString_u24lambda_u240.append("no-cache, ");
            }
            if ($this$commonToString.noStore()) {
                $this$commonToString_u24lambda_u240.append("no-store, ");
            }
            if ($this$commonToString.maxAgeSeconds() != -1) {
                $this$commonToString_u24lambda_u240.append("max-age=").append($this$commonToString.maxAgeSeconds()).append(", ");
            }
            if ($this$commonToString.sMaxAgeSeconds() != -1) {
                $this$commonToString_u24lambda_u240.append("s-maxage=").append($this$commonToString.sMaxAgeSeconds()).append(", ");
            }
            if ($this$commonToString.isPrivate()) {
                $this$commonToString_u24lambda_u240.append("private, ");
            }
            if ($this$commonToString.isPublic()) {
                $this$commonToString_u24lambda_u240.append("public, ");
            }
            if ($this$commonToString.mustRevalidate()) {
                $this$commonToString_u24lambda_u240.append("must-revalidate, ");
            }
            if ($this$commonToString.maxStaleSeconds() != -1) {
                $this$commonToString_u24lambda_u240.append("max-stale=").append($this$commonToString.maxStaleSeconds()).append(", ");
            }
            if ($this$commonToString.minFreshSeconds() != -1) {
                $this$commonToString_u24lambda_u240.append("min-fresh=").append($this$commonToString.minFreshSeconds()).append(", ");
            }
            if ($this$commonToString.onlyIfCached()) {
                $this$commonToString_u24lambda_u240.append("only-if-cached, ");
            }
            if ($this$commonToString.noTransform()) {
                $this$commonToString_u24lambda_u240.append("no-transform, ");
            }
            if ($this$commonToString.immutable()) {
                $this$commonToString_u24lambda_u240.append("immutable, ");
            }
            if (((CharSequence)$this$commonToString_u24lambda_u240).length() == 0) {
                return "";
            }
            Intrinsics.checkNotNullExpressionValue($this$commonToString_u24lambda_u240.delete($this$commonToString_u24lambda_u240.length() - 2, $this$commonToString_u24lambda_u240.length()), "delete(...)");
            String string = stringBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            result2 = string;
            $this$commonToString.setHeaderValue$okhttp(result2);
        }
        return result2;
    }

    public static final int commonClampToInt(long $this$commonClampToInt) {
        return $this$commonClampToInt > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)$this$commonClampToInt;
    }

    @NotNull
    public static final CacheControl commonForceNetwork(@NotNull CacheControl.Companion $this$commonForceNetwork) {
        Intrinsics.checkNotNullParameter($this$commonForceNetwork, "<this>");
        return new CacheControl.Builder().noCache().build();
    }

    @NotNull
    public static final CacheControl commonForceCache(@NotNull CacheControl.Companion $this$commonForceCache) {
        Intrinsics.checkNotNullParameter($this$commonForceCache, "<this>");
        return new CacheControl.Builder().onlyIfCached().maxStale-LRDsOJo(DurationKt.toDuration(Integer.MAX_VALUE, DurationUnit.SECONDS)).build();
    }

    @NotNull
    public static final CacheControl commonBuild(@NotNull CacheControl.Builder $this$commonBuild) {
        Intrinsics.checkNotNullParameter($this$commonBuild, "<this>");
        return new CacheControl($this$commonBuild.getNoCache$okhttp(), $this$commonBuild.getNoStore$okhttp(), $this$commonBuild.getMaxAgeSeconds$okhttp(), -1, false, false, false, $this$commonBuild.getMaxStaleSeconds$okhttp(), $this$commonBuild.getMinFreshSeconds$okhttp(), $this$commonBuild.getOnlyIfCached$okhttp(), $this$commonBuild.getNoTransform$okhttp(), $this$commonBuild.getImmutable$okhttp(), null);
    }

    @NotNull
    public static final CacheControl.Builder commonNoCache(@NotNull CacheControl.Builder $this$commonNoCache) {
        CacheControl.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonNoCache, "<this>");
        CacheControl.Builder $this$commonNoCache_u24lambda_u241 = builder = $this$commonNoCache;
        boolean bl = false;
        $this$commonNoCache_u24lambda_u241.setNoCache$okhttp(true);
        return builder;
    }

    @NotNull
    public static final CacheControl.Builder commonNoStore(@NotNull CacheControl.Builder $this$commonNoStore) {
        CacheControl.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonNoStore, "<this>");
        CacheControl.Builder $this$commonNoStore_u24lambda_u242 = builder = $this$commonNoStore;
        boolean bl = false;
        $this$commonNoStore_u24lambda_u242.setNoStore$okhttp(true);
        return builder;
    }

    @NotNull
    public static final CacheControl.Builder commonOnlyIfCached(@NotNull CacheControl.Builder $this$commonOnlyIfCached) {
        CacheControl.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonOnlyIfCached, "<this>");
        CacheControl.Builder $this$commonOnlyIfCached_u24lambda_u243 = builder = $this$commonOnlyIfCached;
        boolean bl = false;
        $this$commonOnlyIfCached_u24lambda_u243.setOnlyIfCached$okhttp(true);
        return builder;
    }

    @NotNull
    public static final CacheControl.Builder commonNoTransform(@NotNull CacheControl.Builder $this$commonNoTransform) {
        CacheControl.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonNoTransform, "<this>");
        CacheControl.Builder $this$commonNoTransform_u24lambda_u244 = builder = $this$commonNoTransform;
        boolean bl = false;
        $this$commonNoTransform_u24lambda_u244.setNoTransform$okhttp(true);
        return builder;
    }

    @NotNull
    public static final CacheControl.Builder commonImmutable(@NotNull CacheControl.Builder $this$commonImmutable) {
        CacheControl.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonImmutable, "<this>");
        CacheControl.Builder $this$commonImmutable_u24lambda_u245 = builder = $this$commonImmutable;
        boolean bl = false;
        $this$commonImmutable_u24lambda_u245.setImmutable$okhttp(true);
        return builder;
    }

    @NotNull
    public static final CacheControl commonParse(@NotNull CacheControl.Companion $this$commonParse, @NotNull Headers headers2) {
        Intrinsics.checkNotNullParameter($this$commonParse, "<this>");
        Intrinsics.checkNotNullParameter(headers2, "headers");
        boolean noCache = false;
        boolean noStore = false;
        int maxAgeSeconds = -1;
        int sMaxAgeSeconds = -1;
        boolean isPrivate = false;
        boolean isPublic = false;
        boolean mustRevalidate = false;
        int maxStaleSeconds = -1;
        int minFreshSeconds = -1;
        boolean onlyIfCached = false;
        boolean noTransform = false;
        boolean immutable = false;
        boolean canUseHeaderValue = true;
        String headerValue = null;
        int n = headers2.size();
        for (int i2 = 0; i2 < n; ++i2) {
            String name = headers2.name(i2);
            String value = headers2.value(i2);
            if (StringsKt.equals(name, "Cache-Control", true)) {
                if (headerValue != null) {
                    canUseHeaderValue = false;
                } else {
                    headerValue = value;
                }
            } else {
                if (!StringsKt.equals(name, "Pragma", true)) continue;
                canUseHeaderValue = false;
            }
            int pos = 0;
            while (pos < value.length()) {
                int tokenStart = pos;
                pos = _CacheControlCommonKt.indexOfElement(value, "=,;", pos);
                String string = value.substring(tokenStart, pos);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                String directive = ((Object)StringsKt.trim((CharSequence)string)).toString();
                String parameter = null;
                if (pos == value.length() || value.charAt(pos) == ',' || value.charAt(pos) == ';') {
                    ++pos;
                    parameter = null;
                } else {
                    int parameterStart;
                    ++pos;
                    if ((pos = _UtilCommonKt.indexOfNonWhitespace(value, pos)) < value.length() && value.charAt(pos) == '\"') {
                        parameterStart = ++pos;
                        pos = StringsKt.indexOf$default((CharSequence)value, '\"', pos, false, 4, null);
                        String string2 = value.substring(parameterStart, pos);
                        Intrinsics.checkNotNullExpressionValue(string2, "substring(...)");
                        parameter = string2;
                        ++pos;
                    } else {
                        parameterStart = pos;
                        pos = _CacheControlCommonKt.indexOfElement(value, ",;", pos);
                        String string3 = value.substring(parameterStart, pos);
                        Intrinsics.checkNotNullExpressionValue(string3, "substring(...)");
                        parameter = ((Object)StringsKt.trim((CharSequence)string3)).toString();
                    }
                }
                if (StringsKt.equals("no-cache", directive, true)) {
                    noCache = true;
                    continue;
                }
                if (StringsKt.equals("no-store", directive, true)) {
                    noStore = true;
                    continue;
                }
                if (StringsKt.equals("max-age", directive, true)) {
                    maxAgeSeconds = _UtilCommonKt.toNonNegativeInt(parameter, -1);
                    continue;
                }
                if (StringsKt.equals("s-maxage", directive, true)) {
                    sMaxAgeSeconds = _UtilCommonKt.toNonNegativeInt(parameter, -1);
                    continue;
                }
                if (StringsKt.equals("private", directive, true)) {
                    isPrivate = true;
                    continue;
                }
                if (StringsKt.equals("public", directive, true)) {
                    isPublic = true;
                    continue;
                }
                if (StringsKt.equals("must-revalidate", directive, true)) {
                    mustRevalidate = true;
                    continue;
                }
                if (StringsKt.equals("max-stale", directive, true)) {
                    maxStaleSeconds = _UtilCommonKt.toNonNegativeInt(parameter, Integer.MAX_VALUE);
                    continue;
                }
                if (StringsKt.equals("min-fresh", directive, true)) {
                    minFreshSeconds = _UtilCommonKt.toNonNegativeInt(parameter, -1);
                    continue;
                }
                if (StringsKt.equals("only-if-cached", directive, true)) {
                    onlyIfCached = true;
                    continue;
                }
                if (StringsKt.equals("no-transform", directive, true)) {
                    noTransform = true;
                    continue;
                }
                if (!StringsKt.equals("immutable", directive, true)) continue;
                immutable = true;
            }
        }
        if (!canUseHeaderValue) {
            headerValue = null;
        }
        return new CacheControl(noCache, noStore, maxAgeSeconds, sMaxAgeSeconds, isPrivate, isPublic, mustRevalidate, maxStaleSeconds, minFreshSeconds, onlyIfCached, noTransform, immutable, headerValue);
    }

    private static final int indexOfElement(String $this$indexOfElement, String characters, int startIndex) {
        int n = $this$indexOfElement.length();
        for (int i2 = startIndex; i2 < n; ++i2) {
            if (!StringsKt.contains$default((CharSequence)characters, $this$indexOfElement.charAt(i2), false, 2, null)) continue;
            return i2;
        }
        return $this$indexOfElement.length();
    }

    static /* synthetic */ int indexOfElement$default(String string, String string2, int n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = 0;
        }
        return _CacheControlCommonKt.indexOfElement(string, string2, n);
    }
}

