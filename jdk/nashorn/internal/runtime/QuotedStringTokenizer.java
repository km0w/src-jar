/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.runtime;

import java.util.LinkedList;
import java.util.Stack;
import java.util.StringTokenizer;

public final class QuotedStringTokenizer {
    private final LinkedList<String> tokens;
    private final char[] quotes;

    public QuotedStringTokenizer(String str) {
        this(str, " ");
    }

    public QuotedStringTokenizer(String str, String delim) {
        this(str, delim, new char[]{'\"', '\''});
    }

    private QuotedStringTokenizer(String str, String delim, char[] quotes) {
        this.quotes = quotes;
        boolean delimIsWhitespace = true;
        for (int i2 = 0; i2 < delim.length(); ++i2) {
            if (Character.isWhitespace(delim.charAt(i2))) continue;
            delimIsWhitespace = false;
            break;
        }
        StringTokenizer st = new StringTokenizer(str, delim);
        this.tokens = new LinkedList();
        while (st.hasMoreTokens()) {
            String token2 = st.nextToken();
            while (this.unmatchedQuotesIn(token2)) {
                if (!st.hasMoreTokens()) {
                    throw new IndexOutOfBoundsException(token2);
                }
                token2 = token2 + (delimIsWhitespace ? " " : delim) + st.nextToken();
            }
            this.tokens.add(this.stripQuotes(token2));
        }
    }

    public int countTokens() {
        return this.tokens.size();
    }

    public boolean hasMoreTokens() {
        return this.countTokens() > 0;
    }

    public String nextToken() {
        return this.tokens.removeFirst();
    }

    private String stripQuotes(String value0) {
        String value = value0.trim();
        for (char q : this.quotes) {
            if (value.length() < 2 || !value.startsWith("" + q) || !value.endsWith("" + q)) continue;
            value = value.substring(1, value.length() - 1);
            value = value.replace("\\" + q, "" + q);
        }
        return value;
    }

    private boolean unmatchedQuotesIn(String str) {
        Stack<Character> quoteStack = new Stack<Character>();
        for (int i2 = 0; i2 < str.length(); ++i2) {
            char c2 = str.charAt(i2);
            for (char q : this.quotes) {
                if (c2 != q) continue;
                if (quoteStack.isEmpty()) {
                    quoteStack.push(Character.valueOf(c2));
                    continue;
                }
                char top = ((Character)quoteStack.pop()).charValue();
                if (top == c2) continue;
                quoteStack.push(Character.valueOf(top));
                quoteStack.push(Character.valueOf(c2));
            }
        }
        return !quoteStack.isEmpty();
    }
}

