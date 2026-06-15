/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.impl;

import com.ibm.icu.impl.IllegalIcuArgumentException;
import com.ibm.icu.impl.PatternProps;
import com.ibm.icu.impl.UCharacterProperty;
import com.ibm.icu.lang.UCharacter;
import com.ibm.icu.text.Replaceable;
import com.ibm.icu.text.UTF16;
import com.ibm.icu.text.UnicodeMatcher;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Pattern;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class Utility {
    private static final char APOSTROPHE = '\'';
    private static final char BACKSLASH = '\\';
    private static final int MAGIC_UNSIGNED = Integer.MIN_VALUE;
    private static final char ESCAPE = '\ua5a5';
    static final byte ESCAPE_BYTE = -91;
    public static String LINE_SEPARATOR = System.getProperty("line.separator");
    static final char[] HEX_DIGIT = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] UNESCAPE_MAP = new char[]{'a', '\u0007', 'b', '\b', 'e', '\u001b', 'f', '\f', 'n', '\n', 'r', '\r', 't', '\t', 'v', '\u000b'};
    static final char[] DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    public static final boolean arrayEquals(Object[] source2, Object target) {
        if (source2 == null) {
            return target == null;
        }
        if (!(target instanceof Object[])) {
            return false;
        }
        Object[] targ = (Object[])target;
        return source2.length == targ.length && Utility.arrayRegionMatches(source2, 0, targ, 0, source2.length);
    }

    public static final boolean arrayEquals(int[] source2, Object target) {
        if (source2 == null) {
            return target == null;
        }
        if (!(target instanceof int[])) {
            return false;
        }
        int[] targ = (int[])target;
        return source2.length == targ.length && Utility.arrayRegionMatches(source2, 0, targ, 0, source2.length);
    }

    public static final boolean arrayEquals(double[] source2, Object target) {
        if (source2 == null) {
            return target == null;
        }
        if (!(target instanceof double[])) {
            return false;
        }
        double[] targ = (double[])target;
        return source2.length == targ.length && Utility.arrayRegionMatches(source2, 0, targ, 0, source2.length);
    }

    public static final boolean arrayEquals(byte[] source2, Object target) {
        if (source2 == null) {
            return target == null;
        }
        if (!(target instanceof byte[])) {
            return false;
        }
        byte[] targ = (byte[])target;
        return source2.length == targ.length && Utility.arrayRegionMatches(source2, 0, targ, 0, source2.length);
    }

    public static final boolean arrayEquals(Object source2, Object target) {
        if (source2 == null) {
            return target == null;
        }
        if (source2 instanceof Object[]) {
            return Utility.arrayEquals((Object[])source2, target);
        }
        if (source2 instanceof int[]) {
            return Utility.arrayEquals((int[])source2, target);
        }
        if (source2 instanceof double[]) {
            return Utility.arrayEquals((double[])source2, target);
        }
        if (source2 instanceof byte[]) {
            return Utility.arrayEquals((byte[])source2, target);
        }
        return source2.equals(target);
    }

    public static final boolean arrayRegionMatches(Object[] source2, int sourceStart, Object[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i2 = sourceStart; i2 < sourceEnd; ++i2) {
            if (Utility.arrayEquals(source2[i2], target[i2 + delta])) continue;
            return false;
        }
        return true;
    }

    public static final boolean arrayRegionMatches(char[] source2, int sourceStart, char[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i2 = sourceStart; i2 < sourceEnd; ++i2) {
            if (source2[i2] == target[i2 + delta]) continue;
            return false;
        }
        return true;
    }

    public static final boolean arrayRegionMatches(int[] source2, int sourceStart, int[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i2 = sourceStart; i2 < sourceEnd; ++i2) {
            if (source2[i2] == target[i2 + delta]) continue;
            return false;
        }
        return true;
    }

    public static final boolean arrayRegionMatches(double[] source2, int sourceStart, double[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i2 = sourceStart; i2 < sourceEnd; ++i2) {
            if (source2[i2] == target[i2 + delta]) continue;
            return false;
        }
        return true;
    }

    public static final boolean arrayRegionMatches(byte[] source2, int sourceStart, byte[] target, int targetStart, int len) {
        int sourceEnd = sourceStart + len;
        int delta = targetStart - sourceStart;
        for (int i2 = sourceStart; i2 < sourceEnd; ++i2) {
            if (source2[i2] == target[i2 + delta]) continue;
            return false;
        }
        return true;
    }

    public static final boolean objectEquals(Object a2, Object b2) {
        return a2 == null ? b2 == null : (b2 == null ? false : a2.equals(b2));
    }

    public static <T extends Comparable<T>> int checkCompare(T a2, T b2) {
        return a2 == null ? (b2 == null ? 0 : -1) : (b2 == null ? 1 : a2.compareTo(b2));
    }

    public static int checkHash(Object a2) {
        return a2 == null ? 0 : a2.hashCode();
    }

    public static final String arrayToRLEString(int[] a2) {
        StringBuilder buffer = new StringBuilder();
        Utility.appendInt(buffer, a2.length);
        int runValue = a2[0];
        int runLength = 1;
        for (int i2 = 1; i2 < a2.length; ++i2) {
            int s = a2[i2];
            if (s == runValue && runLength < 65535) {
                ++runLength;
                continue;
            }
            Utility.encodeRun(buffer, runValue, runLength);
            runValue = s;
            runLength = 1;
        }
        Utility.encodeRun(buffer, runValue, runLength);
        return buffer.toString();
    }

    public static final String arrayToRLEString(short[] a2) {
        StringBuilder buffer = new StringBuilder();
        buffer.append((char)(a2.length >> 16));
        buffer.append((char)a2.length);
        short runValue = a2[0];
        int runLength = 1;
        for (int i2 = 1; i2 < a2.length; ++i2) {
            short s = a2[i2];
            if (s == runValue && runLength < 65535) {
                ++runLength;
                continue;
            }
            Utility.encodeRun(buffer, runValue, runLength);
            runValue = s;
            runLength = 1;
        }
        Utility.encodeRun(buffer, runValue, runLength);
        return buffer.toString();
    }

    public static final String arrayToRLEString(char[] a2) {
        StringBuilder buffer = new StringBuilder();
        buffer.append((char)(a2.length >> 16));
        buffer.append((char)a2.length);
        char runValue = a2[0];
        int runLength = 1;
        for (int i2 = 1; i2 < a2.length; ++i2) {
            char s = a2[i2];
            if (s == runValue && runLength < 65535) {
                ++runLength;
                continue;
            }
            Utility.encodeRun(buffer, (short)runValue, runLength);
            runValue = s;
            runLength = 1;
        }
        Utility.encodeRun(buffer, (short)runValue, runLength);
        return buffer.toString();
    }

    public static final String arrayToRLEString(byte[] a2) {
        StringBuilder buffer = new StringBuilder();
        buffer.append((char)(a2.length >> 16));
        buffer.append((char)a2.length);
        byte runValue = a2[0];
        int runLength = 1;
        byte[] state = new byte[2];
        for (int i2 = 1; i2 < a2.length; ++i2) {
            byte b2 = a2[i2];
            if (b2 == runValue && runLength < 255) {
                ++runLength;
                continue;
            }
            Utility.encodeRun(buffer, runValue, runLength, state);
            runValue = b2;
            runLength = 1;
        }
        Utility.encodeRun(buffer, runValue, runLength, state);
        if (state[0] != 0) {
            Utility.appendEncodedByte(buffer, (byte)0, state);
        }
        return buffer.toString();
    }

    private static final <T extends Appendable> void encodeRun(T buffer, int value, int length) {
        if (length < 4) {
            for (int j = 0; j < length; ++j) {
                if (value == 42405) {
                    Utility.appendInt(buffer, value);
                }
                Utility.appendInt(buffer, value);
            }
        } else {
            if (length == 42405) {
                if (value == 42405) {
                    Utility.appendInt(buffer, 42405);
                }
                Utility.appendInt(buffer, value);
                --length;
            }
            Utility.appendInt(buffer, 42405);
            Utility.appendInt(buffer, length);
            Utility.appendInt(buffer, value);
        }
    }

    private static final <T extends Appendable> void appendInt(T buffer, int value) {
        try {
            buffer.append((char)(value >>> 16));
            buffer.append((char)(value & 0xFFFF));
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    private static final <T extends Appendable> void encodeRun(T buffer, short value, int length) {
        try {
            if (length < 4) {
                for (int j = 0; j < length; ++j) {
                    if (value == 42405) {
                        buffer.append('\ua5a5');
                    }
                    buffer.append((char)value);
                }
            } else {
                if (length == 42405) {
                    if (value == 42405) {
                        buffer.append('\ua5a5');
                    }
                    buffer.append((char)value);
                    --length;
                }
                buffer.append('\ua5a5');
                buffer.append((char)length);
                buffer.append((char)value);
            }
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    private static final <T extends Appendable> void encodeRun(T buffer, byte value, int length, byte[] state) {
        if (length < 4) {
            for (int j = 0; j < length; ++j) {
                if (value == -91) {
                    Utility.appendEncodedByte(buffer, (byte)-91, state);
                }
                Utility.appendEncodedByte(buffer, value, state);
            }
        } else {
            if (length == -91) {
                if (value == -91) {
                    Utility.appendEncodedByte(buffer, (byte)-91, state);
                }
                Utility.appendEncodedByte(buffer, value, state);
                --length;
            }
            Utility.appendEncodedByte(buffer, (byte)-91, state);
            Utility.appendEncodedByte(buffer, (byte)length, state);
            Utility.appendEncodedByte(buffer, value, state);
        }
    }

    private static final <T extends Appendable> void appendEncodedByte(T buffer, byte value, byte[] state) {
        try {
            if (state[0] != 0) {
                char c2 = (char)(state[1] << 8 | value & 0xFF);
                buffer.append(c2);
                state[0] = 0;
            } else {
                state[0] = 1;
                state[1] = value;
            }
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    public static final int[] RLEStringToIntArray(String s) {
        int length = Utility.getInt(s, 0);
        int[] array = new int[length];
        int ai = 0;
        int i2 = 1;
        int maxI = s.length() / 2;
        while (ai < length && i2 < maxI) {
            int c2;
            if ((c2 = Utility.getInt(s, i2++)) == 42405) {
                if ((c2 = Utility.getInt(s, i2++)) == 42405) {
                    array[ai++] = c2;
                    continue;
                }
                int runLength = c2;
                int runValue = Utility.getInt(s, i2++);
                for (int j = 0; j < runLength; ++j) {
                    array[ai++] = runValue;
                }
                continue;
            }
            array[ai++] = c2;
        }
        if (ai != length || i2 != maxI) {
            throw new IllegalStateException("Bad run-length encoded int array");
        }
        return array;
    }

    static final int getInt(String s, int i2) {
        return s.charAt(2 * i2) << 16 | s.charAt(2 * i2 + 1);
    }

    public static final short[] RLEStringToShortArray(String s) {
        int length = s.charAt(0) << 16 | s.charAt(1);
        short[] array = new short[length];
        int ai = 0;
        for (int i2 = 2; i2 < s.length(); ++i2) {
            int c2 = s.charAt(i2);
            if (c2 == 42405) {
                if ((c2 = s.charAt(++i2)) == 42405) {
                    array[ai++] = (short)c2;
                    continue;
                }
                int runLength = c2;
                short runValue = (short)s.charAt(++i2);
                for (int j = 0; j < runLength; ++j) {
                    array[ai++] = runValue;
                }
                continue;
            }
            array[ai++] = (short)c2;
        }
        if (ai != length) {
            throw new IllegalStateException("Bad run-length encoded short array");
        }
        return array;
    }

    public static final char[] RLEStringToCharArray(String s) {
        int length = s.charAt(0) << 16 | s.charAt(1);
        char[] array = new char[length];
        int ai = 0;
        for (int i2 = 2; i2 < s.length(); ++i2) {
            int c2 = s.charAt(i2);
            if (c2 == 42405) {
                if ((c2 = s.charAt(++i2)) == 42405) {
                    array[ai++] = c2;
                    continue;
                }
                int runLength = c2;
                char runValue = s.charAt(++i2);
                for (int j = 0; j < runLength; ++j) {
                    array[ai++] = runValue;
                }
                continue;
            }
            array[ai++] = c2;
        }
        if (ai != length) {
            throw new IllegalStateException("Bad run-length encoded short array");
        }
        return array;
    }

    public static final byte[] RLEStringToByteArray(String s) {
        int length = s.charAt(0) << 16 | s.charAt(1);
        byte[] array = new byte[length];
        boolean nextChar = true;
        int c2 = 0;
        int node = 0;
        int runLength = 0;
        int i2 = 2;
        int ai = 0;
        while (ai < length) {
            int b2;
            if (nextChar) {
                c2 = s.charAt(i2++);
                b2 = (byte)(c2 >> 8);
                nextChar = false;
            } else {
                b2 = c2 & 0xFF;
                nextChar = true;
            }
            switch (node) {
                case 0: {
                    if (b2 == -91) {
                        node = 1;
                        break;
                    }
                    array[ai++] = b2;
                    break;
                }
                case 1: {
                    if (b2 == -91) {
                        array[ai++] = -91;
                        node = 0;
                        break;
                    }
                    runLength = b2;
                    if (runLength < 0) {
                        runLength += 256;
                    }
                    node = 2;
                    break;
                }
                case 2: {
                    for (int j = 0; j < runLength; ++j) {
                        array[ai++] = b2;
                    }
                    node = 0;
                }
            }
        }
        if (node != 0) {
            throw new IllegalStateException("Bad run-length encoded byte array");
        }
        if (i2 != s.length()) {
            throw new IllegalStateException("Excess data in RLE byte array string");
        }
        return array;
    }

    public static final String formatForSource(String s) {
        StringBuilder buffer = new StringBuilder();
        int i2 = 0;
        while (i2 < s.length()) {
            if (i2 > 0) {
                buffer.append('+').append(LINE_SEPARATOR);
            }
            buffer.append("        \"");
            int count2 = 11;
            while (i2 < s.length() && count2 < 80) {
                char c2;
                if ((c2 = s.charAt(i2++)) < ' ' || c2 == '\"' || c2 == '\\') {
                    if (c2 == '\n') {
                        buffer.append("\\n");
                        count2 += 2;
                        continue;
                    }
                    if (c2 == '\t') {
                        buffer.append("\\t");
                        count2 += 2;
                        continue;
                    }
                    if (c2 == '\r') {
                        buffer.append("\\r");
                        count2 += 2;
                        continue;
                    }
                    buffer.append('\\');
                    buffer.append(HEX_DIGIT[(c2 & 0x1C0) >> 6]);
                    buffer.append(HEX_DIGIT[(c2 & 0x38) >> 3]);
                    buffer.append(HEX_DIGIT[c2 & 7]);
                    count2 += 4;
                    continue;
                }
                if (c2 <= '~') {
                    buffer.append(c2);
                    ++count2;
                    continue;
                }
                buffer.append("\\u");
                buffer.append(HEX_DIGIT[(c2 & 0xF000) >> 12]);
                buffer.append(HEX_DIGIT[(c2 & 0xF00) >> 8]);
                buffer.append(HEX_DIGIT[(c2 & 0xF0) >> 4]);
                buffer.append(HEX_DIGIT[c2 & 0xF]);
                count2 += 6;
            }
            buffer.append('\"');
        }
        return buffer.toString();
    }

    public static final String format1ForSource(String s) {
        StringBuilder buffer = new StringBuilder();
        buffer.append("\"");
        int i2 = 0;
        while (i2 < s.length()) {
            char c2;
            if ((c2 = s.charAt(i2++)) < ' ' || c2 == '\"' || c2 == '\\') {
                if (c2 == '\n') {
                    buffer.append("\\n");
                    continue;
                }
                if (c2 == '\t') {
                    buffer.append("\\t");
                    continue;
                }
                if (c2 == '\r') {
                    buffer.append("\\r");
                    continue;
                }
                buffer.append('\\');
                buffer.append(HEX_DIGIT[(c2 & 0x1C0) >> 6]);
                buffer.append(HEX_DIGIT[(c2 & 0x38) >> 3]);
                buffer.append(HEX_DIGIT[c2 & 7]);
                continue;
            }
            if (c2 <= '~') {
                buffer.append(c2);
                continue;
            }
            buffer.append("\\u");
            buffer.append(HEX_DIGIT[(c2 & 0xF000) >> 12]);
            buffer.append(HEX_DIGIT[(c2 & 0xF00) >> 8]);
            buffer.append(HEX_DIGIT[(c2 & 0xF0) >> 4]);
            buffer.append(HEX_DIGIT[c2 & 0xF]);
        }
        buffer.append('\"');
        return buffer.toString();
    }

    public static final String escape(String s) {
        int c2;
        StringBuilder buf = new StringBuilder();
        for (int i2 = 0; i2 < s.length(); i2 += UTF16.getCharCount(c2)) {
            c2 = Character.codePointAt(s, i2);
            if (c2 >= 32 && c2 <= 127) {
                if (c2 == 92) {
                    buf.append("\\\\");
                    continue;
                }
                buf.append((char)c2);
                continue;
            }
            boolean four = c2 <= 65535;
            buf.append(four ? "\\u" : "\\U");
            buf.append(Utility.hex(c2, four ? 4 : 8));
        }
        return buf.toString();
    }

    public static int unescapeAt(String s, int[] offset16) {
        int dig;
        int result2 = 0;
        int n = 0;
        int minDig = 0;
        int maxDig = 0;
        int bitsPerDigit = 4;
        boolean braces = false;
        int offset = offset16[0];
        int length = s.length();
        if (offset < 0 || offset >= length) {
            return -1;
        }
        int c2 = Character.codePointAt(s, offset);
        offset += UTF16.getCharCount(c2);
        switch (c2) {
            case 117: {
                maxDig = 4;
                minDig = 4;
                break;
            }
            case 85: {
                maxDig = 8;
                minDig = 8;
                break;
            }
            case 120: {
                minDig = 1;
                if (offset < length && UTF16.charAt(s, offset) == 123) {
                    ++offset;
                    braces = true;
                    maxDig = 8;
                    break;
                }
                maxDig = 2;
                break;
            }
            default: {
                dig = UCharacter.digit(c2, 8);
                if (dig < 0) break;
                minDig = 1;
                maxDig = 3;
                n = 1;
                bitsPerDigit = 3;
                result2 = dig;
            }
        }
        if (minDig != 0) {
            while (offset < length && n < maxDig && (dig = UCharacter.digit(c2 = UTF16.charAt(s, offset), bitsPerDigit == 3 ? 8 : 16)) >= 0) {
                result2 = result2 << bitsPerDigit | dig;
                offset += UTF16.getCharCount(c2);
                ++n;
            }
            if (n < minDig) {
                return -1;
            }
            if (braces) {
                if (c2 != 125) {
                    return -1;
                }
                ++offset;
            }
            if (result2 < 0 || result2 >= 0x110000) {
                return -1;
            }
            if (offset < length && UTF16.isLeadSurrogate((char)result2)) {
                int ahead = offset + 1;
                c2 = s.charAt(offset);
                if (c2 == 92 && ahead < length) {
                    int[] o = new int[]{ahead};
                    c2 = Utility.unescapeAt(s, o);
                    ahead = o[0];
                }
                if (UTF16.isTrailSurrogate((char)c2)) {
                    offset = ahead;
                    result2 = UCharacterProperty.getRawSupplementary((char)result2, (char)c2);
                }
            }
            offset16[0] = offset;
            return result2;
        }
        for (int i2 = 0; i2 < UNESCAPE_MAP.length; i2 += 2) {
            if (c2 == UNESCAPE_MAP[i2]) {
                offset16[0] = offset;
                return UNESCAPE_MAP[i2 + 1];
            }
            if (c2 < UNESCAPE_MAP[i2]) break;
        }
        if (c2 == 99 && offset < length) {
            c2 = UTF16.charAt(s, offset);
            offset16[0] = offset + UTF16.getCharCount(c2);
            return 0x1F & c2;
        }
        offset16[0] = offset;
        return c2;
    }

    public static String unescape(String s) {
        StringBuilder buf = new StringBuilder();
        int[] pos = new int[1];
        int i2 = 0;
        while (i2 < s.length()) {
            char c2;
            if ((c2 = s.charAt(i2++)) == '\\') {
                pos[0] = i2;
                int e2 = Utility.unescapeAt(s, pos);
                if (e2 < 0) {
                    throw new IllegalArgumentException("Invalid escape sequence " + s.substring(i2 - 1, Math.min(i2 + 8, s.length())));
                }
                buf.appendCodePoint(e2);
                i2 = pos[0];
                continue;
            }
            buf.append(c2);
        }
        return buf.toString();
    }

    public static String unescapeLeniently(String s) {
        StringBuilder buf = new StringBuilder();
        int[] pos = new int[1];
        int i2 = 0;
        while (i2 < s.length()) {
            char c2;
            if ((c2 = s.charAt(i2++)) == '\\') {
                pos[0] = i2;
                int e2 = Utility.unescapeAt(s, pos);
                if (e2 < 0) {
                    buf.append(c2);
                    continue;
                }
                buf.appendCodePoint(e2);
                i2 = pos[0];
                continue;
            }
            buf.append(c2);
        }
        return buf.toString();
    }

    public static String hex(long ch) {
        return Utility.hex(ch, 4);
    }

    public static String hex(long i2, int places) {
        String result2;
        boolean negative;
        if (i2 == Long.MIN_VALUE) {
            return "-8000000000000000";
        }
        boolean bl = negative = i2 < 0L;
        if (negative) {
            i2 = -i2;
        }
        if ((result2 = Long.toString(i2, 16).toUpperCase(Locale.ENGLISH)).length() < places) {
            result2 = "0000000000000000".substring(result2.length(), places) + result2;
        }
        if (negative) {
            return '-' + result2;
        }
        return result2;
    }

    public static String hex(CharSequence s) {
        return Utility.hex(s, 4, ",", true, new StringBuilder()).toString();
    }

    public static <S extends CharSequence, U extends CharSequence, T extends Appendable> T hex(S s, int width, U separator, boolean useCodePoints, T result2) {
        try {
            if (useCodePoints) {
                int cp;
                for (int i2 = 0; i2 < s.length(); i2 += UTF16.getCharCount(cp)) {
                    cp = Character.codePointAt(s, i2);
                    if (i2 != 0) {
                        result2.append(separator);
                    }
                    result2.append(Utility.hex(cp, width));
                }
            } else {
                for (int i3 = 0; i3 < s.length(); ++i3) {
                    if (i3 != 0) {
                        result2.append(separator);
                    }
                    result2.append(Utility.hex(s.charAt(i3), width));
                }
            }
            return result2;
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    public static String hex(byte[] o, int start, int end, String separator) {
        StringBuilder result2 = new StringBuilder();
        for (int i2 = start; i2 < end; ++i2) {
            if (i2 != 0) {
                result2.append(separator);
            }
            result2.append(Utility.hex(o[i2]));
        }
        return result2.toString();
    }

    public static <S extends CharSequence> String hex(S s, int width, S separator) {
        return Utility.hex(s, width, separator, true, new StringBuilder()).toString();
    }

    public static void split(String s, char divider, String[] output) {
        int i2;
        int last2 = 0;
        int current = 0;
        for (i2 = 0; i2 < s.length(); ++i2) {
            if (s.charAt(i2) != divider) continue;
            output[current++] = s.substring(last2, i2);
            last2 = i2 + 1;
        }
        output[current++] = s.substring(last2, i2);
        while (current < output.length) {
            output[current++] = "";
        }
    }

    public static String[] split(String s, char divider) {
        int i2;
        int last2 = 0;
        ArrayList<String> output = new ArrayList<String>();
        for (i2 = 0; i2 < s.length(); ++i2) {
            if (s.charAt(i2) != divider) continue;
            output.add(s.substring(last2, i2));
            last2 = i2 + 1;
        }
        output.add(s.substring(last2, i2));
        return output.toArray(new String[output.size()]);
    }

    public static int lookup(String source2, String[] target) {
        for (int i2 = 0; i2 < target.length; ++i2) {
            if (!source2.equals(target[i2])) continue;
            return i2;
        }
        return -1;
    }

    public static boolean parseChar(String id, int[] pos, char ch) {
        int start = pos[0];
        pos[0] = PatternProps.skipWhiteSpace(id, pos[0]);
        if (pos[0] == id.length() || id.charAt(pos[0]) != ch) {
            pos[0] = start;
            return false;
        }
        pos[0] = pos[0] + 1;
        return true;
    }

    public static int parsePattern(String rule, int pos, int limit, String pattern, int[] parsedInts) {
        int[] p = new int[1];
        int intCount = 0;
        block5: for (int i2 = 0; i2 < pattern.length(); ++i2) {
            char cpat = pattern.charAt(i2);
            switch (cpat) {
                case ' ': {
                    char c2;
                    if (pos >= limit) {
                        return -1;
                    }
                    if (!PatternProps.isWhiteSpace(c2 = rule.charAt(pos++))) {
                        return -1;
                    }
                }
                case '~': {
                    pos = PatternProps.skipWhiteSpace(rule, pos);
                    continue block5;
                }
                case '#': {
                    p[0] = pos;
                    parsedInts[intCount++] = Utility.parseInteger(rule, p, limit);
                    if (p[0] == pos) {
                        return -1;
                    }
                    pos = p[0];
                    continue block5;
                }
                default: {
                    char c2;
                    if (pos >= limit) {
                        return -1;
                    }
                    if ((c2 = (char)UCharacter.toLowerCase(rule.charAt(pos++))) == cpat) continue block5;
                    return -1;
                }
            }
        }
        return pos;
    }

    public static int parsePattern(String pat, Replaceable text, int index, int limit) {
        int ipat = 0;
        if (ipat == pat.length()) {
            return index;
        }
        int cpat = Character.codePointAt(pat, ipat);
        while (index < limit) {
            int c2 = text.char32At(index);
            if (cpat == 126) {
                if (PatternProps.isWhiteSpace(c2)) {
                    index += UTF16.getCharCount(c2);
                    continue;
                }
                if (++ipat == pat.length()) {
                    return index;
                }
            } else if (c2 == cpat) {
                int n = UTF16.getCharCount(c2);
                index += n;
                if ((ipat += n) == pat.length()) {
                    return index;
                }
            } else {
                return -1;
            }
            cpat = UTF16.charAt(pat, ipat);
        }
        return -1;
    }

    public static int parseInteger(String rule, int[] pos, int limit) {
        int count2 = 0;
        int value = 0;
        int p = pos[0];
        int radix = 10;
        if (rule.regionMatches(true, p, "0x", 0, 2)) {
            p += 2;
            radix = 16;
        } else if (p < limit && rule.charAt(p) == '0') {
            ++p;
            count2 = 1;
            radix = 8;
        }
        while (p < limit) {
            int d2;
            if ((d2 = UCharacter.digit(rule.charAt(p++), radix)) < 0) {
                --p;
                break;
            }
            ++count2;
            int v = value * radix + d2;
            if (v <= value) {
                return 0;
            }
            value = v;
        }
        if (count2 > 0) {
            pos[0] = p;
        }
        return value;
    }

    public static String parseUnicodeIdentifier(String str, int[] pos) {
        int p;
        int ch;
        StringBuilder buf = new StringBuilder();
        for (p = pos[0]; p < str.length(); p += UTF16.getCharCount(ch)) {
            ch = Character.codePointAt(str, p);
            if (buf.length() == 0) {
                if (UCharacter.isUnicodeIdentifierStart(ch)) {
                    buf.appendCodePoint(ch);
                    continue;
                }
                return null;
            }
            if (!UCharacter.isUnicodeIdentifierPart(ch)) break;
            buf.appendCodePoint(ch);
        }
        pos[0] = p;
        return buf.toString();
    }

    private static <T extends Appendable> void recursiveAppendNumber(T result2, int n, int radix, int minDigits) {
        try {
            int digit = n % radix;
            if (n >= radix || minDigits > 1) {
                Utility.recursiveAppendNumber(result2, n / radix, radix, minDigits - 1);
            }
            result2.append(DIGITS[digit]);
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    public static <T extends Appendable> T appendNumber(T result2, int n, int radix, int minDigits) {
        try {
            if (radix < 2 || radix > 36) {
                throw new IllegalArgumentException("Illegal radix " + radix);
            }
            int abs = n;
            if (n < 0) {
                abs = -n;
                result2.append("-");
            }
            Utility.recursiveAppendNumber(result2, abs, radix, minDigits);
            return result2;
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    public static int parseNumber(String text, int[] pos, int radix) {
        int ch;
        int d2;
        int p;
        int n = 0;
        for (p = pos[0]; p < text.length() && (d2 = UCharacter.digit(ch = Character.codePointAt(text, p), radix)) >= 0; ++p) {
            if ((n = radix * n + d2) >= 0) continue;
            return -1;
        }
        if (p == pos[0]) {
            return -1;
        }
        pos[0] = p;
        return n;
    }

    public static boolean isUnprintable(int c2) {
        return c2 < 32 || c2 > 126;
    }

    public static <T extends Appendable> boolean escapeUnprintable(T result2, int c2) {
        try {
            if (Utility.isUnprintable(c2)) {
                result2.append('\\');
                if ((c2 & 0xFFFF0000) != 0) {
                    result2.append('U');
                    result2.append(DIGITS[0xF & c2 >> 28]);
                    result2.append(DIGITS[0xF & c2 >> 24]);
                    result2.append(DIGITS[0xF & c2 >> 20]);
                    result2.append(DIGITS[0xF & c2 >> 16]);
                } else {
                    result2.append('u');
                }
                result2.append(DIGITS[0xF & c2 >> 12]);
                result2.append(DIGITS[0xF & c2 >> 8]);
                result2.append(DIGITS[0xF & c2 >> 4]);
                result2.append(DIGITS[0xF & c2]);
                return true;
            }
            return false;
        }
        catch (IOException e2) {
            throw new IllegalIcuArgumentException(e2);
        }
    }

    public static int quotedIndexOf(String text, int start, int limit, String setOfChars) {
        for (int i2 = start; i2 < limit; ++i2) {
            char c2 = text.charAt(i2);
            if (c2 == '\\') {
                ++i2;
                continue;
            }
            if (c2 == '\'') {
                while (++i2 < limit && text.charAt(i2) != '\'') {
                }
                continue;
            }
            if (setOfChars.indexOf(c2) < 0) continue;
            return i2;
        }
        return -1;
    }

    public static void appendToRule(StringBuffer rule, int c2, boolean isLiteral, boolean escapeUnprintable, StringBuffer quoteBuf) {
        if (isLiteral || escapeUnprintable && Utility.isUnprintable(c2)) {
            if (quoteBuf.length() > 0) {
                while (quoteBuf.length() >= 2 && quoteBuf.charAt(0) == '\'' && quoteBuf.charAt(1) == '\'') {
                    rule.append('\\').append('\'');
                    quoteBuf.delete(0, 2);
                }
                int trailingCount = 0;
                while (quoteBuf.length() >= 2 && quoteBuf.charAt(quoteBuf.length() - 2) == '\'' && quoteBuf.charAt(quoteBuf.length() - 1) == '\'') {
                    quoteBuf.setLength(quoteBuf.length() - 2);
                    ++trailingCount;
                }
                if (quoteBuf.length() > 0) {
                    rule.append('\'');
                    rule.append(quoteBuf);
                    rule.append('\'');
                    quoteBuf.setLength(0);
                }
                while (trailingCount-- > 0) {
                    rule.append('\\').append('\'');
                }
            }
            if (c2 != -1) {
                if (c2 == 32) {
                    int len = rule.length();
                    if (len > 0 && rule.charAt(len - 1) != ' ') {
                        rule.append(' ');
                    }
                } else if (!escapeUnprintable || !Utility.escapeUnprintable(rule, c2)) {
                    rule.appendCodePoint(c2);
                }
            }
        } else if (quoteBuf.length() == 0 && (c2 == 39 || c2 == 92)) {
            rule.append('\\').append((char)c2);
        } else if (!(quoteBuf.length() <= 0 && (c2 < 33 || c2 > 126 || c2 >= 48 && c2 <= 57 || c2 >= 65 && c2 <= 90 || c2 >= 97 && c2 <= 122) && !PatternProps.isWhiteSpace(c2))) {
            quoteBuf.appendCodePoint(c2);
            if (c2 == 39) {
                quoteBuf.append((char)c2);
            }
        } else {
            rule.appendCodePoint(c2);
        }
    }

    public static void appendToRule(StringBuffer rule, String text, boolean isLiteral, boolean escapeUnprintable, StringBuffer quoteBuf) {
        for (int i2 = 0; i2 < text.length(); ++i2) {
            Utility.appendToRule(rule, text.charAt(i2), isLiteral, escapeUnprintable, quoteBuf);
        }
    }

    public static void appendToRule(StringBuffer rule, UnicodeMatcher matcher, boolean escapeUnprintable, StringBuffer quoteBuf) {
        if (matcher != null) {
            Utility.appendToRule(rule, matcher.toPattern(escapeUnprintable), true, escapeUnprintable, quoteBuf);
        }
    }

    public static final int compareUnsigned(int source2, int target) {
        if ((source2 -= Integer.MIN_VALUE) < (target -= Integer.MIN_VALUE)) {
            return -1;
        }
        if (source2 > target) {
            return 1;
        }
        return 0;
    }

    public static final byte highBit(int n) {
        if (n <= 0) {
            return -1;
        }
        byte bit = 0;
        if (n >= 65536) {
            n >>= 16;
            bit = (byte)(bit + 16);
        }
        if (n >= 256) {
            n >>= 8;
            bit = (byte)(bit + 8);
        }
        if (n >= 16) {
            n >>= 4;
            bit = (byte)(bit + 4);
        }
        if (n >= 4) {
            n >>= 2;
            bit = (byte)(bit + 2);
        }
        if (n >= 2) {
            n >>= 1;
            bit = (byte)(bit + 1);
        }
        return bit;
    }

    public static String valueOf(int[] source2) {
        StringBuilder result2 = new StringBuilder(source2.length);
        for (int i2 = 0; i2 < source2.length; ++i2) {
            result2.appendCodePoint(source2[i2]);
        }
        return result2.toString();
    }

    public static String repeat(String s, int count2) {
        if (count2 <= 0) {
            return "";
        }
        if (count2 == 1) {
            return s;
        }
        StringBuilder result2 = new StringBuilder();
        for (int i2 = 0; i2 < count2; ++i2) {
            result2.append(s);
        }
        return result2.toString();
    }

    public static String[] splitString(String src, String target) {
        return src.split("\\Q" + target + "\\E");
    }

    public static String[] splitWhitespace(String src) {
        return src.split("\\s+");
    }

    public static String fromHex(String string, int minLength, String separator) {
        return Utility.fromHex(string, minLength, Pattern.compile(separator != null ? separator : "\\s+"));
    }

    public static String fromHex(String string, int minLength, Pattern separator) {
        String[] parts;
        StringBuilder buffer = new StringBuilder();
        for (String part : parts = separator.split(string)) {
            if (part.length() < minLength) {
                throw new IllegalArgumentException("code point too short: " + part);
            }
            int cp = Integer.parseInt(part, 16);
            buffer.appendCodePoint(cp);
        }
        return buffer.toString();
    }

    public static ClassLoader getFallbackClassLoader() {
        ClassLoader cl = Thread.currentThread().getContextClassLoader();
        if (cl == null && (cl = ClassLoader.getSystemClassLoader()) == null) {
            throw new RuntimeException("No accessible class loader is available.");
        }
        return cl;
    }
}

