/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.lang;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CharSequences {
    public static int matchAfter(CharSequence a2, CharSequence b2, int aIndex, int bIndex) {
        char cb;
        char ca;
        int j;
        int i2 = aIndex;
        int alen = a2.length();
        int blen = b2.length();
        for (j = bIndex; i2 < alen && j < blen && (ca = a2.charAt(i2)) == (cb = b2.charAt(j)); ++i2, ++j) {
        }
        int result2 = i2 - aIndex;
        if (result2 != 0 && !CharSequences.onCharacterBoundary(a2, i2) && !CharSequences.onCharacterBoundary(b2, j)) {
            --result2;
        }
        return result2;
    }

    public int codePointLength(CharSequence s) {
        return Character.codePointCount(s, 0, s.length());
    }

    public static final boolean equals(int codepoint, CharSequence other) {
        if (other == null) {
            return false;
        }
        switch (other.length()) {
            case 1: {
                return codepoint == other.charAt(0);
            }
            case 2: {
                return codepoint > 65535 && codepoint == Character.codePointAt(other, 0);
            }
        }
        return false;
    }

    public static final boolean equals(CharSequence other, int codepoint) {
        return CharSequences.equals(codepoint, other);
    }

    public static int compare(CharSequence string, int codePoint) {
        if (codePoint < 0 || codePoint > 0x10FFFF) {
            throw new IllegalArgumentException();
        }
        int stringLength = string.length();
        if (stringLength == 0) {
            return -1;
        }
        char firstChar = string.charAt(0);
        int offset = codePoint - 65536;
        if (offset < 0) {
            int result2 = firstChar - codePoint;
            if (result2 != 0) {
                return result2;
            }
            return stringLength - 1;
        }
        char lead = (char)((offset >>> 10) + 55296);
        int result3 = firstChar - lead;
        if (result3 != 0) {
            return result3;
        }
        if (stringLength > 1) {
            char trail = (char)((offset & 0x3FF) + 56320);
            result3 = string.charAt(1) - trail;
            if (result3 != 0) {
                return result3;
            }
        }
        return stringLength - 2;
    }

    public static int compare(int codepoint, CharSequence a2) {
        return -CharSequences.compare(a2, codepoint);
    }

    public static int getSingleCodePoint(CharSequence s) {
        int length = s.length();
        if (length < 1 || length > 2) {
            return Integer.MAX_VALUE;
        }
        int result2 = Character.codePointAt(s, 0);
        return result2 < 65536 == (length == 1) ? result2 : Integer.MAX_VALUE;
    }

    public static final <T> boolean equals(T a2, T b2) {
        return a2 == null ? b2 == null : (b2 == null ? false : a2.equals(b2));
    }

    public static int compare(CharSequence a2, CharSequence b2) {
        int blength;
        int alength = a2.length();
        int min = alength <= (blength = b2.length()) ? alength : blength;
        for (int i2 = 0; i2 < min; ++i2) {
            int diff = a2.charAt(i2) - b2.charAt(i2);
            if (diff == 0) continue;
            return diff;
        }
        return alength - blength;
    }

    public static boolean equalsChars(CharSequence a2, CharSequence b2) {
        return a2.length() == b2.length() && CharSequences.compare(a2, b2) == 0;
    }

    public static boolean onCharacterBoundary(CharSequence s, int i2) {
        return i2 <= 0 || i2 >= s.length() || !Character.isHighSurrogate(s.charAt(i2 - 1)) || !Character.isLowSurrogate(s.charAt(i2));
    }

    public static int indexOf(CharSequence s, int codePoint) {
        int cp;
        for (int i2 = 0; i2 < s.length(); i2 += Character.charCount(cp)) {
            cp = Character.codePointAt(s, i2);
            if (cp != codePoint) continue;
            return i2;
        }
        return -1;
    }

    public static int[] codePoints(CharSequence s) {
        int[] result2 = new int[s.length()];
        int j = 0;
        for (int i2 = 0; i2 < s.length(); ++i2) {
            char last2;
            char cp = s.charAt(i2);
            if (cp >= '\udc00' && cp <= '\udfff' && i2 != 0 && (last2 = (char)result2[j - 1]) >= '\ud800' && last2 <= '\udbff') {
                result2[j - 1] = Character.toCodePoint(last2, cp);
                continue;
            }
            result2[j++] = cp;
        }
        if (j == result2.length) {
            return result2;
        }
        int[] shortResult = new int[j];
        System.arraycopy(result2, 0, shortResult, 0, j);
        return shortResult;
    }

    private CharSequences() {
    }
}

