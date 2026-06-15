/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.shortcuts;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.PrimitiveIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.shortcuts.Literal;
import net.ccbluex.avocado.features.command.shortcuts.StatementEnd;
import net.ccbluex.avocado.features.command.shortcuts.Token;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0002J\"\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f2\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/features/command/shortcuts/ShortcutParser;", "", "<init>", "()V", "SEPARATOR", "", "parse", "", "", "script", "tokenize", "Lnet/ccbluex/avocado/features/command/shortcuts/Token;", "finishLiteral", "", "tokens", "", "tokenBuf", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Avocado"})
public final class ShortcutParser {
    @NotNull
    public static final ShortcutParser INSTANCE = new ShortcutParser();
    private static final int SEPARATOR = ";".codePointAt(0);

    private ShortcutParser() {
    }

    @NotNull
    public final List<List<String>> parse(@NotNull String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        List<Token> tokens = this.tokenize(script);
        List parsed = new ArrayList();
        List tmpStatement = new ArrayList();
        for (Token token2 : tokens) {
            Token token3 = token2;
            if (token3 instanceof Literal) {
                ((Collection)tmpStatement).add(((Literal)token2).getLiteral());
                continue;
            }
            if (!(token3 instanceof StatementEnd)) continue;
            ((Collection)parsed).add(CollectionsKt.toList(tmpStatement));
            tmpStatement.clear();
        }
        if (!((Collection)tmpStatement).isEmpty()) {
            throw new IllegalArgumentException("Unexpected end of statement!");
        }
        return parsed;
    }

    private final List<Token> tokenize(String script) {
        List tokens = new ArrayList();
        StringBuilder tokenBuf = new StringBuilder();
        PrimitiveIterator.OfInt ofInt = script.codePoints().iterator();
        while (ofInt.hasNext()) {
            Integer code = ofInt.next();
            Intrinsics.checkNotNull(code);
            if (Character.isWhitespace(code)) {
                this.finishLiteral(tokens, tokenBuf);
                continue;
            }
            int n = SEPARATOR;
            if (code == n) {
                this.finishLiteral(tokens, tokenBuf);
                ((Collection)tokens).add(new StatementEnd());
                continue;
            }
            tokenBuf.appendCodePoint(code);
        }
        if (((CharSequence)tokenBuf).length() > 0) {
            throw new IllegalArgumentException("Unexpected end of literal!");
        }
        return tokens;
    }

    private final void finishLiteral(List<Token> tokens, StringBuilder tokenBuf) {
        if (((CharSequence)tokenBuf).length() > 0) {
            Collection collection = tokens;
            String string = tokenBuf.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            collection.add(new Literal(string));
            StringsKt.clear(tokenBuf);
        }
    }
}

