/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.parser;

import jdk.nashorn.internal.parser.TokenKind;
import jdk.nashorn.internal.parser.TokenType;
import jdk.nashorn.internal.runtime.Source;

public class Token {
    private Token() {
    }

    public static long toDesc(TokenType type, int position, int length) {
        return (long)position << 32 | (long)length << 8 | (long)type.ordinal();
    }

    public static int descPosition(long token2) {
        return (int)(token2 >>> 32);
    }

    public static long withDelimiter(long token2) {
        TokenType tokenType = Token.descType(token2);
        switch (tokenType) {
            case STRING: 
            case ESCSTRING: 
            case EXECSTRING: {
                int start = Token.descPosition(token2) - 1;
                int len = Token.descLength(token2) + 2;
                return Token.toDesc(tokenType, start, len);
            }
        }
        return token2;
    }

    public static int descLength(long token2) {
        return (int)token2 >>> 8;
    }

    public static TokenType descType(long token2) {
        return TokenType.getValues()[(int)token2 & 0xFF];
    }

    public static long recast(long token2, TokenType newType) {
        return token2 & 0xFFFFFFFFFFFFFF00L | (long)newType.ordinal();
    }

    public static String toString(Source source2, long token2, boolean verbose) {
        TokenType type = Token.descType(token2);
        String result2 = source2 != null && type.getKind() == TokenKind.LITERAL ? source2.getString(token2) : type.getNameOrType();
        if (verbose) {
            int position = Token.descPosition(token2);
            int length = Token.descLength(token2);
            result2 = result2 + " (" + position + ", " + length + ")";
        }
        return result2;
    }

    public static String toString(Source source2, long token2) {
        return Token.toString(source2, token2, false);
    }

    public static String toString(long token2) {
        return Token.toString(null, token2, false);
    }

    public static int hashCode(long token2) {
        return (int)(token2 ^ token2 >>> 32);
    }
}

