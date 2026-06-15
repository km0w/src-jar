/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.kotlin;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005J\"\u0010\u000f\u001a\u00020\u0010*\u0004\u0018\u00010\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0086\u0002\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/utils/kotlin/StringUtils;", "", "<init>", "()V", "toCompleteString", "", "args", "", "start", "", "([Ljava/lang/String;I)Ljava/lang/String;", "replace", "string", "searchChars", "replaceChars", "contains", "", "substrings", "(Ljava/lang/String;[Ljava/lang/String;)Z", "Avocado"})
@SourceDebugExtension(value={"SMAP\nStringUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringUtils.kt\nnet/ccbluex/avocado/utils/kotlin/StringUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,46:1\n12574#2,2:47\n*S KotlinDebug\n*F\n+ 1 StringUtils.kt\nnet/ccbluex/avocado/utils/kotlin/StringUtils\n*L\n43#1:47,2\n*E\n"})
public final class StringUtils {
    @NotNull
    public static final StringUtils INSTANCE = new StringUtils();

    private StringUtils() {
    }

    @NotNull
    public final String toCompleteString(@NotNull String[] args2, int start) {
        Intrinsics.checkNotNullParameter(args2, "args");
        return args2.length <= start ? "" : CollectionsKt.joinToString$default(ArraysKt.drop(args2, start), " ", null, null, 0, null, null, 62, null);
    }

    @NotNull
    public final String replace(@NotNull String string, @NotNull String searchChars, @NotNull String replaceChars) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(searchChars, "searchChars");
        Intrinsics.checkNotNullParameter(replaceChars, "replaceChars");
        if (((CharSequence)string).length() == 0 || ((CharSequence)searchChars).length() == 0 || Intrinsics.areEqual(searchChars, replaceChars)) {
            return string;
        }
        int stringLength = string.length();
        int searchCharsLength = searchChars.length();
        StringBuilder stringBuilder = new StringBuilder(string);
        for (int i2 = 0; i2 < stringLength; ++i2) {
            int start = stringBuilder.indexOf(searchChars, i2);
            if (start == -1) {
                String string2;
                if (i2 == 0) {
                    string2 = string;
                } else {
                    String string3 = stringBuilder.toString();
                    string2 = string3;
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                }
                return string2;
            }
            stringBuilder.replace(start, start + searchCharsLength, replaceChars);
        }
        String string4 = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        return string4;
    }

    public static /* synthetic */ String replace$default(StringUtils stringUtils, String string, String string2, String string3, int n, Object object) {
        if ((n & 4) != 0) {
            string3 = "";
        }
        return stringUtils.replace(string, string2, string3);
    }

    public final boolean contains(@Nullable String $this$contains, @NotNull String[] substrings) {
        boolean bl;
        block3: {
            String string;
            block5: {
                block4: {
                    Intrinsics.checkNotNullParameter(substrings, "substrings");
                    string = $this$contains;
                    if (string == null) break block4;
                    String string2 = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                    string = string2;
                    if (string2 != null) break block5;
                }
                return false;
            }
            String lowerCaseString = string;
            String[] $this$any$iv = substrings;
            boolean $i$f$any = false;
            int n = $this$any$iv.length;
            for (int j = 0; j < n; ++j) {
                String element$iv;
                String it = element$iv = $this$any$iv[j];
                boolean bl2 = false;
                if (!StringsKt.contains$default((CharSequence)lowerCaseString, it, false, 2, null)) continue;
                bl = true;
                break block3;
            }
            bl = false;
        }
        return bl;
    }
}

