/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.internal._UtilCommonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\\\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a%\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u00a2\u0006\u0002\u0010\u0005\u001a!\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001H\u0000\u00a2\u0006\u0002\u0010\t\u001a\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u000fH\u0002\u001a\u001c\u0010\u0010\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0000\u001a\u001c\u0010\u0014\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0015\u001a\u00020\u0007*\u00020\u0011H\u0000\u001a\u0016\u0010\u0016\u001a\u00020\u0017*\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000\u001a\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u0001*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\f\u0010\u001b\u001a\u00020\u001c*\u00020\u0007H\u0000\u001a\u001e\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u001f0\u001e*\u00020\u0007H\u0000\u001a\u0014\u0010 \u001a\u00020\u0001*\u00020\u00072\u0006\u0010!\u001a\u00020\u001cH\u0000\u001a\f\u0010\"\u001a\u00020\u0011*\u00020\u0007H\u0000\u001a\u0014\u0010#\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u001c\u0010$\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000\u001a\u0018\u0010%\u001a\u00020\u0007*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010&H\u0000\u001a\f\u0010'\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\u0014\u0010(\u001a\u00020\u0001*\u00020\u00072\u0006\u0010!\u001a\u00020\u001cH\u0000\u001a\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010**\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u00a8\u0006+"}, d2={"commonHeadersGet", "", "namesAndValues", "", "name", "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "commonHeadersOf", "Lokhttp3/Headers;", "inputNamesAndValues", "([Ljava/lang/String;)Lokhttp3/Headers;", "headersCheckName", "", "headersCheckValue", "value", "charCode", "", "commonAdd", "Lokhttp3/Headers$Builder;", "commonAddAll", "headers", "commonAddLenient", "commonBuild", "commonEquals", "", "other", "", "commonGet", "commonHashCode", "", "commonIterator", "", "Lkotlin/Pair;", "commonName", "index", "commonNewBuilder", "commonRemoveAll", "commonSet", "commonToHeaders", "", "commonToString", "commonValue", "commonValues", "", "okhttp"})
@SourceDebugExtension(value={"SMAP\n-HeadersCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 -HeadersCommon.kt\nokhttp3/internal/_HeadersCommonKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n37#2,2:213\n1#3:215\n*S KotlinDebug\n*F\n+ 1 -HeadersCommon.kt\nokhttp3/internal/_HeadersCommonKt\n*L\n141#1:213,2\n*E\n"})
public final class _HeadersCommonKt {
    @NotNull
    public static final String commonName(@NotNull Headers $this$commonName, int index) {
        Intrinsics.checkNotNullParameter($this$commonName, "<this>");
        String string = ArraysKt.getOrNull($this$commonName.getNamesAndValues$okhttp(), index * 2);
        if (string == null) {
            throw new IndexOutOfBoundsException("name[" + index + ']');
        }
        return string;
    }

    @NotNull
    public static final String commonValue(@NotNull Headers $this$commonValue, int index) {
        Intrinsics.checkNotNullParameter($this$commonValue, "<this>");
        String string = ArraysKt.getOrNull($this$commonValue.getNamesAndValues$okhttp(), index * 2 + 1);
        if (string == null) {
            throw new IndexOutOfBoundsException("value[" + index + ']');
        }
        return string;
    }

    @NotNull
    public static final List<String> commonValues(@NotNull Headers $this$commonValues, @NotNull String name) {
        Intrinsics.checkNotNullParameter($this$commonValues, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        List result2 = null;
        int n = $this$commonValues.size();
        for (int i2 = 0; i2 < n; ++i2) {
            if (!StringsKt.equals(name, $this$commonValues.name(i2), true)) continue;
            if (result2 == null) {
                result2 = new ArrayList(2);
            }
            result2.add($this$commonValues.value(i2));
        }
        List list = result2;
        List<String> list2 = list != null ? CollectionsKt.toList(list) : null;
        if (list2 == null) {
            list2 = CollectionsKt.emptyList();
        }
        return list2;
    }

    @NotNull
    public static final Iterator<Pair<String, String>> commonIterator(@NotNull Headers $this$commonIterator) {
        Intrinsics.checkNotNullParameter($this$commonIterator, "<this>");
        int n = 0;
        int n2 = $this$commonIterator.size();
        Pair[] pairArray = new Pair[n2];
        while (n < n2) {
            int n3 = n++;
            pairArray[n3] = TuplesKt.to($this$commonIterator.name(n3), $this$commonIterator.value(n3));
        }
        return ArrayIteratorKt.iterator(pairArray);
    }

    @NotNull
    public static final Headers.Builder commonNewBuilder(@NotNull Headers $this$commonNewBuilder) {
        Intrinsics.checkNotNullParameter($this$commonNewBuilder, "<this>");
        Headers.Builder result2 = new Headers.Builder();
        CollectionsKt.addAll((Collection)result2.getNamesAndValues$okhttp(), $this$commonNewBuilder.getNamesAndValues$okhttp());
        return result2;
    }

    public static final boolean commonEquals(@NotNull Headers $this$commonEquals, @Nullable Object other) {
        Intrinsics.checkNotNullParameter($this$commonEquals, "<this>");
        return other instanceof Headers && Arrays.equals($this$commonEquals.getNamesAndValues$okhttp(), ((Headers)other).getNamesAndValues$okhttp());
    }

    public static final int commonHashCode(@NotNull Headers $this$commonHashCode) {
        Intrinsics.checkNotNullParameter($this$commonHashCode, "<this>");
        return Arrays.hashCode($this$commonHashCode.getNamesAndValues$okhttp());
    }

    @NotNull
    public static final String commonToString(@NotNull Headers $this$commonToString) {
        StringBuilder stringBuilder;
        Intrinsics.checkNotNullParameter($this$commonToString, "<this>");
        StringBuilder $this$commonToString_u24lambda_u240 = stringBuilder = new StringBuilder();
        boolean bl = false;
        int n = $this$commonToString.size();
        for (int i2 = 0; i2 < n; ++i2) {
            String name = $this$commonToString.name(i2);
            String value = $this$commonToString.value(i2);
            $this$commonToString_u24lambda_u240.append(name);
            $this$commonToString_u24lambda_u240.append(": ");
            $this$commonToString_u24lambda_u240.append(_UtilCommonKt.isSensitiveHeader(name) ? "\u2588\u2588" : value);
            $this$commonToString_u24lambda_u240.append("\n");
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public static final String commonHeadersGet(@NotNull String[] namesAndValues, @NotNull String name) {
        int n;
        Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
        Intrinsics.checkNotNullParameter(name, "name");
        int i2 = n = namesAndValues.length - 2;
        int n2 = ProgressionUtilKt.getProgressionLastElement(n, 0, -2);
        if (n2 <= i2) {
            while (true) {
                if (StringsKt.equals(name, namesAndValues[i2], true)) {
                    return namesAndValues[i2 + 1];
                }
                if (i2 == n2) break;
                i2 -= 2;
            }
        }
        return null;
    }

    @NotNull
    public static final Headers.Builder commonAdd(@NotNull Headers.Builder $this$commonAdd, @NotNull String name, @NotNull String value) {
        Headers.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonAdd, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Headers.Builder $this$commonAdd_u24lambda_u241 = builder = $this$commonAdd;
        boolean bl = false;
        _HeadersCommonKt.headersCheckName(name);
        _HeadersCommonKt.headersCheckValue(value, name);
        _HeadersCommonKt.commonAddLenient($this$commonAdd_u24lambda_u241, name, value);
        return builder;
    }

    @NotNull
    public static final Headers.Builder commonAddAll(@NotNull Headers.Builder $this$commonAddAll, @NotNull Headers headers2) {
        Headers.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonAddAll, "<this>");
        Intrinsics.checkNotNullParameter(headers2, "headers");
        Headers.Builder $this$commonAddAll_u24lambda_u242 = builder = $this$commonAddAll;
        boolean bl = false;
        int n = headers2.size();
        for (int i2 = 0; i2 < n; ++i2) {
            _HeadersCommonKt.commonAddLenient($this$commonAddAll_u24lambda_u242, headers2.name(i2), headers2.value(i2));
        }
        return builder;
    }

    @NotNull
    public static final Headers.Builder commonAddLenient(@NotNull Headers.Builder $this$commonAddLenient, @NotNull String name, @NotNull String value) {
        Headers.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonAddLenient, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Headers.Builder $this$commonAddLenient_u24lambda_u243 = builder = $this$commonAddLenient;
        boolean bl = false;
        $this$commonAddLenient_u24lambda_u243.getNamesAndValues$okhttp().add(name);
        $this$commonAddLenient_u24lambda_u243.getNamesAndValues$okhttp().add(((Object)StringsKt.trim((CharSequence)value)).toString());
        return builder;
    }

    @NotNull
    public static final Headers.Builder commonRemoveAll(@NotNull Headers.Builder $this$commonRemoveAll, @NotNull String name) {
        Headers.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonRemoveAll, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Headers.Builder $this$commonRemoveAll_u24lambda_u244 = builder = $this$commonRemoveAll;
        boolean bl = false;
        for (int i2 = 0; i2 < $this$commonRemoveAll_u24lambda_u244.getNamesAndValues$okhttp().size(); i2 += 2) {
            if (!StringsKt.equals(name, $this$commonRemoveAll_u24lambda_u244.getNamesAndValues$okhttp().get(i2), true)) continue;
            $this$commonRemoveAll_u24lambda_u244.getNamesAndValues$okhttp().remove(i2);
            $this$commonRemoveAll_u24lambda_u244.getNamesAndValues$okhttp().remove(i2);
            i2 -= 2;
        }
        return builder;
    }

    @NotNull
    public static final Headers.Builder commonSet(@NotNull Headers.Builder $this$commonSet, @NotNull String name, @NotNull String value) {
        Headers.Builder builder;
        Intrinsics.checkNotNullParameter($this$commonSet, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Headers.Builder $this$commonSet_u24lambda_u245 = builder = $this$commonSet;
        boolean bl = false;
        _HeadersCommonKt.headersCheckName(name);
        _HeadersCommonKt.headersCheckValue(value, name);
        $this$commonSet_u24lambda_u245.removeAll(name);
        _HeadersCommonKt.commonAddLenient($this$commonSet_u24lambda_u245, name, value);
        return builder;
    }

    @Nullable
    public static final String commonGet(@NotNull Headers.Builder $this$commonGet, @NotNull String name) {
        int n;
        Intrinsics.checkNotNullParameter($this$commonGet, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int i2 = n = $this$commonGet.getNamesAndValues$okhttp().size() - 2;
        int n2 = ProgressionUtilKt.getProgressionLastElement(n, 0, -2);
        if (n2 <= i2) {
            while (true) {
                if (StringsKt.equals(name, $this$commonGet.getNamesAndValues$okhttp().get(i2), true)) {
                    return $this$commonGet.getNamesAndValues$okhttp().get(i2 + 1);
                }
                if (i2 == n2) break;
                i2 -= 2;
            }
        }
        return null;
    }

    @NotNull
    public static final Headers commonBuild(@NotNull Headers.Builder $this$commonBuild) {
        Intrinsics.checkNotNullParameter($this$commonBuild, "<this>");
        Collection $this$toTypedArray$iv = $this$commonBuild.getNamesAndValues$okhttp();
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        return new Headers(thisCollection$iv.toArray(new String[0]));
    }

    public static final void headersCheckName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!(((CharSequence)name).length() > 0)) {
            boolean bl = false;
            String string = "name is empty";
            throw new IllegalArgumentException(string.toString());
        }
        int n = name.length();
        for (int i2 = 0; i2 < n; ++i2) {
            char c2 = name.charAt(i2);
            if ('!' <= c2 ? c2 < '\u007f' : false) continue;
            boolean bl = false;
            String string = "Unexpected char 0x" + _HeadersCommonKt.charCode(c2) + " at " + i2 + " in header name: " + name;
            throw new IllegalArgumentException(string.toString());
        }
    }

    /*
     * Unable to fully structure code
     */
    public static final void headersCheckValue(@NotNull String value, @NotNull String name) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(name, "name");
        var3_3 = value.length();
        for (i = 0; i < var3_3; ++i) {
            c = value.charAt(i);
            if (c == '\t') ** GOTO lbl-1000
            v0 = ' ' <= c ? c < '\u007f' : false;
            if (v0) lbl-1000:
            // 2 sources

            {
                v1 = true;
            } else {
                v1 = false;
            }
            if (v1) continue;
            $i$a$-require-_HeadersCommonKt$headersCheckValue$1 = false;
            var5_6 = "Unexpected char 0x" + _HeadersCommonKt.charCode(c) + " at " + i + " in " + name + " value" + (_UtilCommonKt.isSensitiveHeader(name) != false ? "" : ": " + value);
            throw new IllegalArgumentException(var5_6.toString());
        }
    }

    private static final String charCode(char $this$charCode) {
        String string = Integer.toString($this$charCode, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String it = string;
        boolean bl = false;
        return it.length() < 2 ? '0' + it : it;
    }

    @NotNull
    public static final Headers commonHeadersOf(String ... inputNamesAndValues) {
        Intrinsics.checkNotNullParameter(inputNamesAndValues, "inputNamesAndValues");
        if (!(inputNamesAndValues.length % 2 == 0)) {
            boolean $i$a$-require-_HeadersCommonKt$commonHeadersOf$32 = false;
            String $i$a$-require-_HeadersCommonKt$commonHeadersOf$32 = "Expected alternating header names and values";
            throw new IllegalArgumentException($i$a$-require-_HeadersCommonKt$commonHeadersOf$32.toString());
        }
        String[] namesAndValues = Arrays.copyOf(inputNamesAndValues, inputNamesAndValues.length);
        int n = namesAndValues.length;
        for (int i2 = 0; i2 < n; ++i2) {
            if (!(namesAndValues[i2] != null)) {
                boolean $i$a$-require-_HeadersCommonKt$commonHeadersOf$42 = false;
                String $i$a$-require-_HeadersCommonKt$commonHeadersOf$42 = "Headers cannot be null";
                throw new IllegalArgumentException($i$a$-require-_HeadersCommonKt$commonHeadersOf$42.toString());
            }
            namesAndValues[i2] = ((Object)StringsKt.trim((CharSequence)inputNamesAndValues[i2])).toString();
        }
        int i3 = 0;
        int n2 = namesAndValues.length + -1;
        int n3 = ProgressionUtilKt.getProgressionLastElement(0, n2, 2);
        if (i3 <= n3) {
            while (true) {
                String name = namesAndValues[i3];
                String value = namesAndValues[i3 + 1];
                _HeadersCommonKt.headersCheckName(name);
                _HeadersCommonKt.headersCheckValue(value, name);
                if (i3 == n3) break;
                i3 += 2;
            }
        }
        return new Headers(namesAndValues);
    }

    @NotNull
    public static final Headers commonToHeaders(@NotNull Map<String, String> $this$commonToHeaders) {
        Intrinsics.checkNotNullParameter($this$commonToHeaders, "<this>");
        String[] namesAndValues = new String[$this$commonToHeaders.size() * 2];
        int i2 = 0;
        for (Map.Entry<String, String> entry : $this$commonToHeaders.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            String name = ((Object)StringsKt.trim((CharSequence)k)).toString();
            String value = ((Object)StringsKt.trim((CharSequence)v)).toString();
            _HeadersCommonKt.headersCheckName(name);
            _HeadersCommonKt.headersCheckValue(value, name);
            namesAndValues[i2] = name;
            namesAndValues[i2 + 1] = value;
            i2 += 2;
        }
        return new Headers(namesAndValues);
    }
}

