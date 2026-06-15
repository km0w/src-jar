/*
 * Decompiled with CFR 0.152.
 */
package jdk.internal.dynalink.support;

public class NameCodec {
    private static final char ESCAPE_CHAR = '\\';
    private static final char EMPTY_ESCAPE = '=';
    private static final String EMPTY_NAME = new String(new char[]{'\\', '='});
    private static final char EMPTY_CHAR = '\ufeff';
    private static final int MIN_ENCODING = 36;
    private static final int MAX_ENCODING = 93;
    private static final char[] ENCODING = new char[58];
    private static final int MIN_DECODING = 33;
    private static final int MAX_DECODING = 125;
    private static final char[] DECODING = new char[93];

    private NameCodec() {
    }

    public static String encode(String name) {
        int l = name.length();
        if (l == 0) {
            return EMPTY_NAME;
        }
        StringBuilder b2 = null;
        int lastEscape = -1;
        for (int i2 = 0; i2 < l; ++i2) {
            char e2;
            int encodeIndex = name.charAt(i2) - 36;
            if (encodeIndex < 0 || encodeIndex >= ENCODING.length || (e2 = ENCODING[encodeIndex]) == '\u0000') continue;
            if (b2 == null) {
                b2 = new StringBuilder(name.length() + 3);
                if (name.charAt(0) != '\\' && i2 > 0) {
                    b2.append(EMPTY_NAME);
                }
                b2.append(name, 0, i2);
            } else {
                b2.append(name, lastEscape + 1, i2);
            }
            b2.append('\\').append(e2);
            lastEscape = i2;
        }
        if (b2 == null) {
            return name.toString();
        }
        assert (lastEscape != -1);
        b2.append(name, lastEscape + 1, l);
        return b2.toString();
    }

    public static String decode(String name) {
        int nextBackslash;
        if (name.charAt(0) != '\\') {
            return name;
        }
        int l = name.length();
        if (l == 2 && name.charAt(1) == '\ufeff') {
            return "";
        }
        StringBuilder b2 = new StringBuilder(name.length());
        int lastEscape = -2;
        int lastBackslash = -1;
        while ((nextBackslash = name.indexOf(92, lastBackslash + 1)) != -1 && nextBackslash != l - 1) {
            int decodeIndex = name.charAt(nextBackslash + 1) - 33;
            if (decodeIndex >= 0 && decodeIndex < DECODING.length) {
                char d2 = DECODING[decodeIndex];
                if (d2 == '\ufeff') {
                    if (nextBackslash == 0) {
                        lastEscape = 0;
                    }
                } else if (d2 != '\u0000') {
                    b2.append(name, lastEscape + 2, nextBackslash).append(d2);
                    lastEscape = nextBackslash;
                }
            }
            lastBackslash = nextBackslash;
        }
        b2.append(name, lastEscape + 2, l);
        return b2.toString();
    }

    private static void addEncoding(char from, char to) {
        NameCodec.ENCODING[from - 36] = to;
        NameCodec.DECODING[to - 33] = from;
    }

    static {
        NameCodec.addEncoding('/', '|');
        NameCodec.addEncoding('.', ',');
        NameCodec.addEncoding(';', '?');
        NameCodec.addEncoding('$', '%');
        NameCodec.addEncoding('<', '^');
        NameCodec.addEncoding('>', '_');
        NameCodec.addEncoding('[', '{');
        NameCodec.addEncoding(']', '}');
        NameCodec.addEncoding(':', '!');
        NameCodec.addEncoding('\\', '-');
        NameCodec.DECODING[28] = 65279;
    }
}

