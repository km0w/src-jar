/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.runtime;

import jdk.nashorn.api.scripting.NashornException;
import jdk.nashorn.internal.parser.Lexer;
import jdk.nashorn.internal.parser.Token;
import jdk.nashorn.internal.parser.TokenStream;
import jdk.nashorn.internal.parser.TokenType;
import jdk.nashorn.internal.runtime.ECMAErrors;
import jdk.nashorn.internal.runtime.Source;

public final class Debug {
    private Debug() {
    }

    public static String firstJSFrame(Throwable t) {
        for (StackTraceElement ste : t.getStackTrace()) {
            if (!ECMAErrors.isScriptFrame(ste)) continue;
            return ste.toString();
        }
        return "<native code>";
    }

    public static String firstJSFrame() {
        return Debug.firstJSFrame(new Throwable());
    }

    public static String scriptStack() {
        return NashornException.getScriptStackString(new Throwable());
    }

    public static String id(Object x) {
        return String.format("0x%08x", System.identityHashCode(x));
    }

    public static int intId(Object x) {
        return System.identityHashCode(x);
    }

    public static String stackTraceElementAt(int depth) {
        return new Throwable().getStackTrace()[depth + 1].toString();
    }

    public static String caller(int depth, int count2, String ... ignores) {
        String result2 = "";
        StackTraceElement[] callers = Thread.currentThread().getStackTrace();
        int c2 = count2;
        block0: for (int i2 = depth + 1; i2 < callers.length && c2 != 0; ++i2) {
            StackTraceElement element = callers[i2];
            String method = element.getMethodName();
            for (String ignore : ignores) {
                if (method.compareTo(ignore) == 0) continue block0;
            }
            result2 = result2 + (method + ":" + element.getLineNumber() + "                              ").substring(0, 30);
            --c2;
        }
        return result2.isEmpty() ? "<no caller>" : result2;
    }

    public static void dumpTokens(Source source2, Lexer lexer, TokenStream stream) {
        int k = 0;
        while (true) {
            if (k > stream.last()) {
                lexer.lexify();
                continue;
            }
            long token2 = stream.get(k);
            TokenType type = Token.descType(token2);
            System.out.println("" + k + ": " + Token.toString(source2, token2, true));
            ++k;
            if (type == TokenType.EOF) break;
        }
    }
}

