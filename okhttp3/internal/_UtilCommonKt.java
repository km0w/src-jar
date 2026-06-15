/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.FileSystem;
import okio.Options;
import okio.Path;
import okio.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u00f0\u0001\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0000\u001a\u001a\u0010\u001a\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u001cH\u0080\b\u00f8\u0001\u0000\u001a0\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001e\"\u0004\b\u0000\u0010\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001f0!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001f0!H\u0000\u001a\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0007H\u0000\u001a%\u0010&\u001a\u00020\u0015\"\u0004\b\u0000\u0010'*\b\u0012\u0004\u0012\u0002H'0(2\u0006\u0010)\u001a\u0002H'H\u0000\u00a2\u0006\u0002\u0010*\u001a\u0015\u0010+\u001a\u00020,*\u00020-2\u0006\u0010.\u001a\u00020,H\u0080\u0004\u001a\u0015\u0010+\u001a\u00020\u0017*\u00020,2\u0006\u0010.\u001a\u00020\u0017H\u0080\u0004\u001a\u0015\u0010+\u001a\u00020,*\u00020/2\u0006\u0010.\u001a\u00020,H\u0080\u0004\u001a\u000e\u00100\u001a\u00020\u0015*\u000601j\u0002`2\u001a%\u00103\u001a\b\u0012\u0004\u0012\u00020\u000704*\b\u0012\u0004\u0012\u00020\u0007042\u0006\u00105\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u00106\u001a\u0014\u00107\u001a\u00020\u0015*\u0002082\u0006\u00109\u001a\u00020:H\u0000\u001a\u0014\u0010;\u001a\u00020\u0015*\u0002082\u0006\u0010<\u001a\u00020:H\u0000\u001a&\u0010=\u001a\u00020,*\u00020\u00072\u0006\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020,2\b\b\u0002\u0010A\u001a\u00020,\u001a&\u0010=\u001a\u00020,*\u00020\u00072\u0006\u0010B\u001a\u00020\u00072\b\b\u0002\u0010@\u001a\u00020,2\b\b\u0002\u0010A\u001a\u00020,\u001a;\u0010C\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001e\"\u0004\b\u0000\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0!2\u0017\u0010D\u001a\u0013\u0012\u0004\u0012\u0002H\u001f\u0012\u0004\u0012\u00020$0E\u00a2\u0006\u0002\bFH\u0080\b\u00f8\u0001\u0000\u001aC\u0010G\u001a\u00020$*\b\u0012\u0004\u0012\u00020\u0007042\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001042\u001a\u0010I\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00070Jj\n\u0012\u0006\b\u0000\u0012\u00020\u0007`KH\u0000\u00a2\u0006\u0002\u0010L\u001a7\u0010M\u001a\u00020,*\b\u0012\u0004\u0012\u00020\u0007042\u0006\u00105\u001a\u00020\u00072\u0016\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\u00070Jj\b\u0012\u0004\u0012\u00020\u0007`KH\u0000\u00a2\u0006\u0002\u0010N\u001a\f\u0010O\u001a\u00020,*\u00020\u0007H\u0000\u001a \u0010P\u001a\u00020,*\u00020\u00072\b\b\u0002\u0010@\u001a\u00020,2\b\b\u0002\u0010A\u001a\u00020,H\u0000\u001a \u0010Q\u001a\u00020,*\u00020\u00072\b\b\u0002\u0010@\u001a\u00020,2\b\b\u0002\u0010A\u001a\u00020,H\u0000\u001a\u0016\u0010R\u001a\u00020,*\u00020\u00072\b\b\u0002\u0010@\u001a\u00020,H\u0000\u001aG\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000704*\b\u0012\u0004\u0012\u00020\u0007042\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u0007042\u001a\u0010I\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00070Jj\n\u0012\u0006\b\u0000\u0012\u00020\u0007`KH\u0000\u00a2\u0006\u0002\u0010T\u001a\u0014\u0010U\u001a\u00020$*\u0002082\u0006\u0010V\u001a\u00020:H\u0000\u001a\u001e\u0010W\u001a\u0004\u0018\u00010X*\u00020Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020,H\u0000\u001a\f\u0010]\u001a\u00020,*\u00020?H\u0000\u001a\f\u0010^\u001a\u00020,*\u00020_H\u0000\u001a\u001c\u0010`\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001e\"\u0004\b\u0000\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0\u001e\u001a\u001c\u0010`\u001a\b\u0012\u0004\u0012\u0002H\u001f0a\"\u0004\b\u0000\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0a\u001a\u0014\u0010b\u001a\u00020,*\u00020c2\u0006\u0010\"\u001a\u00020-H\u0000\u001a\u0012\u0010d\u001a\u00020\u0017*\u00020\u00072\u0006\u0010e\u001a\u00020\u0017\u001a\u0016\u0010f\u001a\u00020,*\u0004\u0018\u00010\u00072\u0006\u0010e\u001a\u00020,H\u0000\u001a\u001e\u0010g\u001a\u00020\u0007*\u00020\u00072\b\b\u0002\u0010@\u001a\u00020,2\b\b\u0002\u0010A\u001a\u00020,\u001a\"\u0010h\u001a\u00020i*\u00060jj\u0002`k2\u0010\u0010l\u001a\f\u0012\b\u0012\u00060jj\u0002`k0\u001eH\u0000\u001a\u0014\u0010m\u001a\u00020\u0015*\u00020n2\u0006\u0010o\u001a\u00020,H\u0000\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T\u00a2\u0006\u0002\n\u0000\"\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006p"}, d2={"EMPTY_BYTE_ARRAY", "", "UNICODE_BOMS", "Lokio/Options;", "getUNICODE_BOMS", "()Lokio/Options;", "USER_AGENT", "", "commonEmptyHeaders", "Lokhttp3/Headers;", "getCommonEmptyHeaders", "()Lokhttp3/Headers;", "commonEmptyRequestBody", "Lokhttp3/RequestBody;", "getCommonEmptyRequestBody", "()Lokhttp3/RequestBody;", "commonEmptyResponse", "Lokhttp3/ResponseBody;", "getCommonEmptyResponse", "()Lokhttp3/ResponseBody;", "checkOffsetAndCount", "", "arrayLength", "", "offset", "count", "ignoreIoExceptions", "block", "Lkotlin/Function0;", "interleave", "", "T", "a", "", "b", "isSensitiveHeader", "", "name", "addIfAbsent", "E", "", "element", "(Ljava/util/List;Ljava/lang/Object;)V", "and", "", "", "mask", "", "closeQuietly", "Ljava/io/Closeable;", "Lokio/Closeable;", "concat", "", "value", "([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "deleteContents", "Lokio/FileSystem;", "directory", "Lokio/Path;", "deleteIfExists", "path", "delimiterOffset", "delimiter", "", "startIndex", "endIndex", "delimiters", "filterList", "predicate", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "hasIntersection", "other", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z", "indexOf", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I", "indexOfControlOrNonAscii", "indexOfFirstNonAsciiWhitespace", "indexOfLastNonAsciiWhitespace", "indexOfNonWhitespace", "intersect", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;", "isCivilized", "file", "matchAtPolyfill", "Lkotlin/text/MatchResult;", "Lkotlin/text/Regex;", "input", "", "index", "parseHexDigit", "readMedium", "Lokio/BufferedSource;", "readOnly", "", "skipAll", "Lokio/Buffer;", "toLongOrDefault", "defaultValue", "toNonNegativeInt", "trimSubstring", "withSuppressed", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "suppressed", "writeMedium", "Lokio/BufferedSink;", "medium", "okhttp"})
@SourceDebugExtension(value={"SMAP\n-UtilCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 -UtilCommon.kt\nokhttp3/internal/_UtilCommonKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,428:1\n37#2,2:429\n1627#3,6:431\n66#4:437\n52#4,22:438\n*S KotlinDebug\n*F\n+ 1 -UtilCommon.kt\nokhttp3/internal/_UtilCommonKt\n*L\n83#1:429,2\n112#1:431,6\n321#1:437\n321#1:438,22\n*E\n"})
public final class _UtilCommonKt {
    @JvmField
    @NotNull
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    @NotNull
    private static final Options UNICODE_BOMS;
    @NotNull
    public static final String USER_AGENT = "okhttp/5.0.0-alpha.14";
    @NotNull
    private static final Headers commonEmptyHeaders;
    @NotNull
    private static final RequestBody commonEmptyRequestBody;
    @NotNull
    private static final ResponseBody commonEmptyResponse;

    @Nullable
    public static final MatchResult matchAtPolyfill(@NotNull Regex $this$matchAtPolyfill, @NotNull CharSequence input, int index) {
        Intrinsics.checkNotNullParameter($this$matchAtPolyfill, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        MatchResult matchResult = $this$matchAtPolyfill.find(input, index);
        if (matchResult == null) {
            return null;
        }
        MatchResult candidate = matchResult;
        if (candidate.getRange().getFirst() != index) {
            return null;
        }
        return candidate;
    }

    @NotNull
    public static final Options getUNICODE_BOMS() {
        return UNICODE_BOMS;
    }

    @NotNull
    public static final String[] intersect(@NotNull String[] $this$intersect, @NotNull String[] other, @NotNull Comparator<? super String> comparator) {
        Intrinsics.checkNotNullParameter($this$intersect, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        List result2 = new ArrayList();
        block0: for (String a2 : $this$intersect) {
            for (String b2 : other) {
                if (comparator.compare(a2, b2) != 0) continue;
                result2.add(a2);
                continue block0;
            }
        }
        Collection $this$toTypedArray$iv = result2;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        return thisCollection$iv.toArray(new String[0]);
    }

    public static final boolean hasIntersection(@NotNull String[] $this$hasIntersection, @Nullable String[] other, @NotNull Comparator<? super String> comparator) {
        Intrinsics.checkNotNullParameter($this$hasIntersection, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if ($this$hasIntersection.length == 0 || other == null || other.length == 0) {
            return false;
        }
        for (String a2 : $this$hasIntersection) {
            Iterator<String> iterator2 = ArrayIteratorKt.iterator(other);
            while (iterator2.hasNext()) {
                String b2 = iterator2.next();
                if (comparator.compare(a2, b2) != 0) continue;
                return true;
            }
        }
        return false;
    }

    public static final int indexOf(@NotNull String[] $this$indexOf, @NotNull String value, @NotNull Comparator<String> comparator) {
        int n;
        block1: {
            Intrinsics.checkNotNullParameter($this$indexOf, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            String[] $this$indexOfFirst$iv = $this$indexOf;
            boolean $i$f$indexOfFirst = false;
            int n2 = $this$indexOfFirst$iv.length;
            for (int index$iv = 0; index$iv < n2; ++index$iv) {
                String it = $this$indexOfFirst$iv[index$iv];
                boolean bl = false;
                if (!(comparator.compare(it, value) == 0)) continue;
                n = index$iv;
                break block1;
            }
            n = -1;
        }
        return n;
    }

    @NotNull
    public static final String[] concat(@NotNull String[] $this$concat, @NotNull String value) {
        Intrinsics.checkNotNullParameter($this$concat, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        String[] stringArray = Arrays.copyOf($this$concat, $this$concat.length + 1);
        Intrinsics.checkNotNullExpressionValue(stringArray, "copyOf(...)");
        String[] result2 = stringArray;
        result2[ArraysKt.getLastIndex(result2)] = value;
        return result2;
    }

    public static final int indexOfFirstNonAsciiWhitespace(@NotNull String $this$indexOfFirstNonAsciiWhitespace, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter($this$indexOfFirstNonAsciiWhitespace, "<this>");
        for (int i2 = startIndex; i2 < endIndex; ++i2) {
            char c2 = $this$indexOfFirstNonAsciiWhitespace.charAt(i2);
            if ((((c2 == '\t' ? true : c2 == '\n') ? true : c2 == '\f') ? true : c2 == '\r') ? true : c2 == ' ') continue;
            return i2;
        }
        return endIndex;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String string, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = string.length();
        }
        return _UtilCommonKt.indexOfFirstNonAsciiWhitespace(string, n, n2);
    }

    public static final int indexOfLastNonAsciiWhitespace(@NotNull String $this$indexOfLastNonAsciiWhitespace, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter($this$indexOfLastNonAsciiWhitespace, "<this>");
        int i2 = endIndex - 1;
        if (startIndex <= i2) {
            while (true) {
                char c2;
                if (!(((((c2 = $this$indexOfLastNonAsciiWhitespace.charAt(i2)) == '\t' ? true : c2 == '\n') ? true : c2 == '\f') ? true : c2 == '\r') ? true : c2 == ' ')) {
                    return i2 + 1;
                }
                if (i2 == startIndex) break;
                --i2;
            }
        }
        return startIndex;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String string, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = string.length();
        }
        return _UtilCommonKt.indexOfLastNonAsciiWhitespace(string, n, n2);
    }

    @NotNull
    public static final String trimSubstring(@NotNull String $this$trimSubstring, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter($this$trimSubstring, "<this>");
        int start = _UtilCommonKt.indexOfFirstNonAsciiWhitespace($this$trimSubstring, startIndex, endIndex);
        int end = _UtilCommonKt.indexOfLastNonAsciiWhitespace($this$trimSubstring, start, endIndex);
        String string = $this$trimSubstring.substring(start, end);
        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        return string;
    }

    public static /* synthetic */ String trimSubstring$default(String string, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = string.length();
        }
        return _UtilCommonKt.trimSubstring(string, n, n2);
    }

    public static final int delimiterOffset(@NotNull String $this$delimiterOffset, @NotNull String delimiters, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter($this$delimiterOffset, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        for (int i2 = startIndex; i2 < endIndex; ++i2) {
            if (!StringsKt.contains$default((CharSequence)delimiters, $this$delimiterOffset.charAt(i2), false, 2, null)) continue;
            return i2;
        }
        return endIndex;
    }

    public static /* synthetic */ int delimiterOffset$default(String string, String string2, int n, int n2, int n3, Object object) {
        if ((n3 & 2) != 0) {
            n = 0;
        }
        if ((n3 & 4) != 0) {
            n2 = string.length();
        }
        return _UtilCommonKt.delimiterOffset(string, string2, n, n2);
    }

    public static final int delimiterOffset(@NotNull String $this$delimiterOffset, char delimiter, int startIndex, int endIndex) {
        Intrinsics.checkNotNullParameter($this$delimiterOffset, "<this>");
        for (int i2 = startIndex; i2 < endIndex; ++i2) {
            if ($this$delimiterOffset.charAt(i2) != delimiter) continue;
            return i2;
        }
        return endIndex;
    }

    public static /* synthetic */ int delimiterOffset$default(String string, char c2, int n, int n2, int n3, Object object) {
        if ((n3 & 2) != 0) {
            n = 0;
        }
        if ((n3 & 4) != 0) {
            n2 = string.length();
        }
        return _UtilCommonKt.delimiterOffset(string, c2, n, n2);
    }

    public static final int indexOfControlOrNonAscii(@NotNull String $this$indexOfControlOrNonAscii) {
        Intrinsics.checkNotNullParameter($this$indexOfControlOrNonAscii, "<this>");
        int n = $this$indexOfControlOrNonAscii.length();
        for (int i2 = 0; i2 < n; ++i2) {
            char c2 = $this$indexOfControlOrNonAscii.charAt(i2);
            if (Intrinsics.compare(c2, 31) > 0 && Intrinsics.compare(c2, 127) < 0) continue;
            return i2;
        }
        return -1;
    }

    public static final boolean isSensitiveHeader(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt.equals(name, "Authorization", true) || StringsKt.equals(name, "Cookie", true) || StringsKt.equals(name, "Proxy-Authorization", true) || StringsKt.equals(name, "Set-Cookie", true);
    }

    public static final int parseHexDigit(char $this$parseHexDigit) {
        int n;
        block1: {
            char c2;
            block0: {
                c2 = $this$parseHexDigit;
                boolean bl = '0' <= c2 ? c2 < ':' : false;
                if (!bl) break block0;
                n = $this$parseHexDigit - 48;
                break block1;
            }
            n = ('a' <= c2 ? c2 < 'g' : false) ? $this$parseHexDigit - 97 + 10 : (('A' <= c2 ? c2 < 'G' : false) ? $this$parseHexDigit - 65 + 10 : -1);
        }
        return n;
    }

    public static final int and(byte $this$and, int mask) {
        return $this$and & mask;
    }

    public static final int and(short $this$and, int mask) {
        return $this$and & mask;
    }

    public static final long and(int $this$and, long mask) {
        return (long)$this$and & mask;
    }

    public static final void writeMedium(@NotNull BufferedSink $this$writeMedium, int medium) throws IOException {
        Intrinsics.checkNotNullParameter($this$writeMedium, "<this>");
        $this$writeMedium.writeByte(medium >>> 16 & 0xFF);
        $this$writeMedium.writeByte(medium >>> 8 & 0xFF);
        $this$writeMedium.writeByte(medium & 0xFF);
    }

    public static final int readMedium(@NotNull BufferedSource $this$readMedium) throws IOException {
        Intrinsics.checkNotNullParameter($this$readMedium, "<this>");
        return _UtilCommonKt.and($this$readMedium.readByte(), 255) << 16 | _UtilCommonKt.and($this$readMedium.readByte(), 255) << 8 | _UtilCommonKt.and($this$readMedium.readByte(), 255);
    }

    public static final void ignoreIoExceptions(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        boolean $i$f$ignoreIoExceptions = false;
        try {
            block.invoke();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static final int skipAll(@NotNull Buffer $this$skipAll, byte b2) {
        Intrinsics.checkNotNullParameter($this$skipAll, "<this>");
        int count2 = 0;
        while (!$this$skipAll.exhausted() && $this$skipAll.getByte(0L) == b2) {
            ++count2;
            $this$skipAll.readByte();
        }
        return count2;
    }

    public static final int indexOfNonWhitespace(@NotNull String $this$indexOfNonWhitespace, int startIndex) {
        Intrinsics.checkNotNullParameter($this$indexOfNonWhitespace, "<this>");
        int n = $this$indexOfNonWhitespace.length();
        for (int i2 = startIndex; i2 < n; ++i2) {
            char c2 = $this$indexOfNonWhitespace.charAt(i2);
            if (c2 == ' ' || c2 == '\t') continue;
            return i2;
        }
        return $this$indexOfNonWhitespace.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String string, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = 0;
        }
        return _UtilCommonKt.indexOfNonWhitespace(string, n);
    }

    public static final long toLongOrDefault(@NotNull String $this$toLongOrDefault, long defaultValue) {
        long l;
        Intrinsics.checkNotNullParameter($this$toLongOrDefault, "<this>");
        try {
            l = Long.parseLong($this$toLongOrDefault);
        }
        catch (NumberFormatException _) {
            l = defaultValue;
        }
        return l;
    }

    public static final int toNonNegativeInt(@Nullable String $this$toNonNegativeInt, int defaultValue) {
        try {
            String string = $this$toNonNegativeInt;
            if (string == null) {
                return defaultValue;
            }
            long value = Long.parseLong(string);
            return value > Integer.MAX_VALUE ? Integer.MAX_VALUE : (value < 0L ? 0 : (int)value);
        }
        catch (NumberFormatException _) {
            return defaultValue;
        }
    }

    public static final void closeQuietly(@NotNull Closeable $this$closeQuietly) {
        Intrinsics.checkNotNullParameter($this$closeQuietly, "<this>");
        try {
            $this$closeQuietly.close();
        }
        catch (RuntimeException rethrown) {
            throw rethrown;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static final boolean isCivilized(@NotNull FileSystem $this$isCivilized, @NotNull Path file) {
        Unit unit;
        Intrinsics.checkNotNullParameter($this$isCivilized, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Closeable $this$use$iv = $this$isCivilized.sink(file);
        boolean $i$f$use = false;
        Throwable thrown$iv = null;
        Sink it = (Sink)$this$use$iv;
        boolean $i$a$-use-_UtilCommonKt$isCivilized$23332 = false;
        $this$isCivilized.delete(file);
        boolean bl = true;
        try {
            Closeable closeable = $this$use$iv;
            if (closeable != null) {
                closeable.close();
            }
        }
        catch (Throwable $i$a$-use-_UtilCommonKt$isCivilized$23332) {
            // empty catch block
        }
        return bl;
        {
            catch (IOException iOException) {
                unit = Unit.INSTANCE;
                try {
                    Closeable closeable = $this$use$iv;
                    if (closeable != null) {
                        closeable.close();
                    }
                }
                catch (Throwable t$iv) {
                    thrown$iv = t$iv;
                }
                catch (Throwable t$iv) {
                    try {
                        thrown$iv = t$iv;
                        unit = null;
                    }
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                    finally {
                        block22: {
                            try {
                                Closeable closeable = $this$use$iv;
                                if (closeable != null) {
                                    closeable.close();
                                }
                            }
                            catch (Throwable t$iv2) {
                                if (thrown$iv == null) {
                                    thrown$iv = t$iv2;
                                    break block22;
                                }
                                ExceptionsKt.addSuppressed(thrown$iv, t$iv2);
                            }
                        }
                    }
                }
            }
        }
        Unit result$iv = unit;
        Throwable throwable = thrown$iv;
        if (throwable != null) {
            throw throwable;
        }
        $this$isCivilized.delete(file);
        return false;
    }

    public static final void deleteIfExists(@NotNull FileSystem $this$deleteIfExists, @NotNull Path path) {
        Intrinsics.checkNotNullParameter($this$deleteIfExists, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            $this$deleteIfExists.delete(path);
        }
        catch (FileNotFoundException fnfe) {
            return;
        }
    }

    public static final void deleteContents(@NotNull FileSystem $this$deleteContents, @NotNull Path directory) {
        List<Path> list;
        Intrinsics.checkNotNullParameter($this$deleteContents, "<this>");
        Intrinsics.checkNotNullParameter(directory, "directory");
        IOException exception = null;
        try {
            list = $this$deleteContents.list(directory);
        }
        catch (FileNotFoundException fnfe) {
            return;
        }
        List<Path> files = list;
        for (Path file : files) {
            try {
                if ($this$deleteContents.metadata(file).isDirectory()) {
                    _UtilCommonKt.deleteContents($this$deleteContents, file);
                }
                $this$deleteContents.delete(file);
            }
            catch (IOException ioe) {
                if (exception != null) continue;
                exception = ioe;
            }
        }
        if (exception != null) {
            throw exception;
        }
    }

    public static final <E> void addIfAbsent(@NotNull List<E> $this$addIfAbsent, E element) {
        Intrinsics.checkNotNullParameter($this$addIfAbsent, "<this>");
        if (!$this$addIfAbsent.contains(element)) {
            $this$addIfAbsent.add(element);
        }
    }

    @NotNull
    public static final Throwable withSuppressed(@NotNull Exception $this$withSuppressed, @NotNull List<? extends Exception> suppressed) {
        Exception exception;
        Intrinsics.checkNotNullParameter($this$withSuppressed, "<this>");
        Intrinsics.checkNotNullParameter(suppressed, "suppressed");
        Exception $this$withSuppressed_u24lambda_u242 = exception = $this$withSuppressed;
        boolean bl = false;
        for (Exception exception2 : suppressed) {
            ExceptionsKt.addSuppressed($this$withSuppressed_u24lambda_u242, exception2);
        }
        return exception;
    }

    @NotNull
    public static final <T> List<T> filterList(@NotNull Iterable<? extends T> $this$filterList, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$filterList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean $i$f$filterList = false;
        List result2 = CollectionsKt.emptyList();
        for (T i2 : $this$filterList) {
            if (!predicate.invoke(i2).booleanValue()) continue;
            if (result2.isEmpty()) {
                result2 = new ArrayList();
            }
            List list = result2;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal._UtilCommonKt.filterList>");
            TypeIntrinsics.asMutableList(list).add(i2);
        }
        return result2;
    }

    public static final void checkOffsetAndCount(long arrayLength, long offset, long count2) {
        if ((offset | count2) < 0L || offset > arrayLength || arrayLength - offset < count2) {
            throw new ArrayIndexOutOfBoundsException("length=" + arrayLength + ", offset=" + offset + ", count=" + offset);
        }
    }

    @NotNull
    public static final Headers getCommonEmptyHeaders() {
        return commonEmptyHeaders;
    }

    @NotNull
    public static final RequestBody getCommonEmptyRequestBody() {
        return commonEmptyRequestBody;
    }

    @NotNull
    public static final ResponseBody getCommonEmptyResponse() {
        return commonEmptyResponse;
    }

    @NotNull
    public static final <T> List<T> interleave(@NotNull Iterable<? extends T> a2, @NotNull Iterable<? extends T> b2) {
        List<T> list;
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b2, "b");
        Iterator<T> ia = a2.iterator();
        Iterator<T> ib = b2.iterator();
        List<T> $this$interleave_u24lambda_u243 = list = CollectionsKt.createListBuilder();
        boolean bl = false;
        while (ia.hasNext() || ib.hasNext()) {
            if (ia.hasNext()) {
                $this$interleave_u24lambda_u243.add(ia.next());
            }
            if (!ib.hasNext()) continue;
            $this$interleave_u24lambda_u243.add(ib.next());
        }
        return CollectionsKt.build(list);
    }

    @NotNull
    public static final <T> List<T> readOnly(@NotNull List<? extends T> $this$readOnly) {
        Intrinsics.checkNotNullParameter($this$readOnly, "<this>");
        return CollectionsKt.toList((Iterable)$this$readOnly);
    }

    @NotNull
    public static final <T> Set<T> readOnly(@NotNull Set<? extends T> $this$readOnly) {
        Intrinsics.checkNotNullParameter($this$readOnly, "<this>");
        return CollectionsKt.toSet((Iterable)$this$readOnly);
    }

    static {
        ByteString[] byteStringArray = new ByteString[]{ByteString.Companion.decodeHex("efbbbf"), ByteString.Companion.decodeHex("feff"), ByteString.Companion.decodeHex("fffe"), ByteString.Companion.decodeHex("0000ffff"), ByteString.Companion.decodeHex("ffff0000")};
        UNICODE_BOMS = Options.Companion.of(byteStringArray);
        commonEmptyHeaders = Headers.Companion.of(new String[0]);
        commonEmptyRequestBody = RequestBody.Companion.create$default(RequestBody.Companion, EMPTY_BYTE_ARRAY, null, 0, 0, 7, null);
        commonEmptyResponse = ResponseBody.Companion.create$default(ResponseBody.Companion, EMPTY_BYTE_ARRAY, null, 1, null);
    }
}

