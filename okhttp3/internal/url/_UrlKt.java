/*
 * Decompiled with CFR 0.152.
 */
package okhttp3.internal.url;

import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal._UtilCommonKt;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aP\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0016H\u0000\u001a\\\u0010\u001a\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0000\u001a\u001c\u0010\u001d\u001a\u00020\u0016*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0000\u001a*\u0010\u001e\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0016H\u0000\u001aV\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0000\u001a,\u0010#\u001a\u00020 *\u00020!2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0016H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\b\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0080T\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2={"FORM_ENCODE_SET", "", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "HEX_DIGITS", "", "getHEX_DIGITS", "()[C", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "canonicalize", "pos", "", "limit", "encodeSet", "alreadyEncoded", "", "strict", "plusIsSpace", "unicodeAllowed", "canonicalizeWithCharset", "charset", "Ljava/nio/charset/Charset;", "isPercentEncoded", "percentDecode", "writeCanonicalized", "", "Lokio/Buffer;", "input", "writePercentDecoded", "encoded", "okhttp"})
public final class _UrlKt {
    @NotNull
    private static final char[] HEX_DIGITS;
    @NotNull
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @NotNull
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    @NotNull
    public static final String QUERY_ENCODE_SET = " \"'<>#";
    @NotNull
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    @NotNull
    public static final String FORM_ENCODE_SET = " !\"#$&'()+,/:;<=>?@[\\]^`{|}~";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET = "";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";

    @NotNull
    public static final char[] getHEX_DIGITS() {
        return HEX_DIGITS;
    }

    public static final void writeCanonicalized(@NotNull Buffer $this$writeCanonicalized, @NotNull String input, int pos, int limit, @NotNull String encodeSet, boolean alreadyEncoded, boolean strict, boolean plusIsSpace, boolean unicodeAllowed, @Nullable Charset charset) {
        Intrinsics.checkNotNullParameter($this$writeCanonicalized, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        Buffer encodedCharBuffer = null;
        int codePoint = 0;
        for (int i2 = pos; i2 < limit; i2 += Character.charCount(codePoint)) {
            codePoint = input.codePointAt(i2);
            if (alreadyEncoded && (codePoint == 9 || codePoint == 10 || codePoint == 12 || codePoint == 13)) continue;
            if (codePoint == 32 && encodeSet == FORM_ENCODE_SET) {
                $this$writeCanonicalized.writeUtf8("+");
                continue;
            }
            if (codePoint == 43 && plusIsSpace) {
                $this$writeCanonicalized.writeUtf8(alreadyEncoded ? "+" : "%2B");
                continue;
            }
            if (codePoint < 32 || codePoint == 127 || codePoint >= 128 && !unicodeAllowed || StringsKt.contains$default((CharSequence)encodeSet, (char)codePoint, false, 2, null) || codePoint == 37 && (!alreadyEncoded || strict && !_UrlKt.isPercentEncoded(input, i2, limit))) {
                if (encodedCharBuffer == null) {
                    encodedCharBuffer = new Buffer();
                }
                if (charset == null || Intrinsics.areEqual(charset, Charsets.UTF_8)) {
                    encodedCharBuffer.writeUtf8CodePoint(codePoint);
                } else {
                    encodedCharBuffer.writeString(input, i2, i2 + Character.charCount(codePoint), charset);
                }
                while (!encodedCharBuffer.exhausted()) {
                    int b2 = encodedCharBuffer.readByte() & 0xFF;
                    $this$writeCanonicalized.writeByte(37);
                    $this$writeCanonicalized.writeByte(HEX_DIGITS[b2 >> 4 & 0xF]);
                    $this$writeCanonicalized.writeByte(HEX_DIGITS[b2 & 0xF]);
                }
                continue;
            }
            $this$writeCanonicalized.writeUtf8CodePoint(codePoint);
        }
    }

    @NotNull
    public static final String canonicalizeWithCharset(@NotNull String $this$canonicalizeWithCharset, int pos, int limit, @NotNull String encodeSet, boolean alreadyEncoded, boolean strict, boolean plusIsSpace, boolean unicodeAllowed, @Nullable Charset charset) {
        Intrinsics.checkNotNullParameter($this$canonicalizeWithCharset, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        int codePoint = 0;
        for (int i2 = pos; i2 < limit; i2 += Character.charCount(codePoint)) {
            codePoint = $this$canonicalizeWithCharset.codePointAt(i2);
            if (!(codePoint < 32 || codePoint == 127 || codePoint >= 128 && !unicodeAllowed || StringsKt.contains$default((CharSequence)encodeSet, (char)codePoint, false, 2, null) || codePoint == 37 && (!alreadyEncoded || strict && !_UrlKt.isPercentEncoded($this$canonicalizeWithCharset, i2, limit))) && (codePoint != 43 || !plusIsSpace)) continue;
            Buffer out = new Buffer();
            out.writeUtf8($this$canonicalizeWithCharset, pos, i2);
            _UrlKt.writeCanonicalized(out, $this$canonicalizeWithCharset, i2, limit, encodeSet, alreadyEncoded, strict, plusIsSpace, unicodeAllowed, charset);
            return out.readUtf8();
        }
        String string = $this$canonicalizeWithCharset.substring(pos, limit);
        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        return string;
    }

    public static /* synthetic */ String canonicalizeWithCharset$default(String string, int n, int n2, String string2, boolean bl, boolean bl2, boolean bl3, boolean bl4, Charset charset, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = string.length();
        }
        if ((n3 & 8) != 0) {
            bl = false;
        }
        if ((n3 & 0x10) != 0) {
            bl2 = false;
        }
        if ((n3 & 0x20) != 0) {
            bl3 = false;
        }
        if ((n3 & 0x40) != 0) {
            bl4 = false;
        }
        if ((n3 & 0x80) != 0) {
            charset = null;
        }
        return _UrlKt.canonicalizeWithCharset(string, n, n2, string2, bl, bl2, bl3, bl4, charset);
    }

    public static final void writePercentDecoded(@NotNull Buffer $this$writePercentDecoded, @NotNull String encoded, int pos, int limit, boolean plusIsSpace) {
        Intrinsics.checkNotNullParameter($this$writePercentDecoded, "<this>");
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        int codePoint = 0;
        int i2 = pos;
        while (i2 < limit) {
            codePoint = encoded.codePointAt(i2);
            if (codePoint == 37 && i2 + 2 < limit) {
                int d1 = _UtilCommonKt.parseHexDigit(encoded.charAt(i2 + 1));
                int d2 = _UtilCommonKt.parseHexDigit(encoded.charAt(i2 + 2));
                if (d1 != -1 && d2 != -1) {
                    $this$writePercentDecoded.writeByte((d1 << 4) + d2);
                    i2 += 2;
                    i2 += Character.charCount(codePoint);
                    continue;
                }
            } else if (codePoint == 43 && plusIsSpace) {
                $this$writePercentDecoded.writeByte(32);
                ++i2;
                continue;
            }
            $this$writePercentDecoded.writeUtf8CodePoint(codePoint);
            i2 += Character.charCount(codePoint);
        }
    }

    @NotNull
    public static final String canonicalize(@NotNull String $this$canonicalize, int pos, int limit, @NotNull String encodeSet, boolean alreadyEncoded, boolean strict, boolean plusIsSpace, boolean unicodeAllowed) {
        Intrinsics.checkNotNullParameter($this$canonicalize, "<this>");
        Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
        return _UrlKt.canonicalizeWithCharset$default($this$canonicalize, pos, limit, encodeSet, alreadyEncoded, strict, plusIsSpace, unicodeAllowed, null, 128, null);
    }

    public static /* synthetic */ String canonicalize$default(String string, int n, int n2, String string2, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = string.length();
        }
        if ((n3 & 8) != 0) {
            bl = false;
        }
        if ((n3 & 0x10) != 0) {
            bl2 = false;
        }
        if ((n3 & 0x20) != 0) {
            bl3 = false;
        }
        if ((n3 & 0x40) != 0) {
            bl4 = false;
        }
        return _UrlKt.canonicalize(string, n, n2, string2, bl, bl2, bl3, bl4);
    }

    @NotNull
    public static final String percentDecode(@NotNull String $this$percentDecode, int pos, int limit, boolean plusIsSpace) {
        Intrinsics.checkNotNullParameter($this$percentDecode, "<this>");
        for (int i2 = pos; i2 < limit; ++i2) {
            char c2 = $this$percentDecode.charAt(i2);
            if (c2 != '%' && (c2 != '+' || !plusIsSpace)) continue;
            Buffer out = new Buffer();
            out.writeUtf8($this$percentDecode, pos, i2);
            _UrlKt.writePercentDecoded(out, $this$percentDecode, i2, limit, plusIsSpace);
            return out.readUtf8();
        }
        String string = $this$percentDecode.substring(pos, limit);
        Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        return string;
    }

    public static /* synthetic */ String percentDecode$default(String string, int n, int n2, boolean bl, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = string.length();
        }
        if ((n3 & 4) != 0) {
            bl = false;
        }
        return _UrlKt.percentDecode(string, n, n2, bl);
    }

    public static final boolean isPercentEncoded(@NotNull String $this$isPercentEncoded, int pos, int limit) {
        Intrinsics.checkNotNullParameter($this$isPercentEncoded, "<this>");
        return pos + 2 < limit && $this$isPercentEncoded.charAt(pos) == '%' && _UtilCommonKt.parseHexDigit($this$isPercentEncoded.charAt(pos + 1)) != -1 && _UtilCommonKt.parseHexDigit($this$isPercentEncoded.charAt(pos + 2)) != -1;
    }

    static {
        char[] cArray = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        HEX_DIGITS = cArray;
    }
}

