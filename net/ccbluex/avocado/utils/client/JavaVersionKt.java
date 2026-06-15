/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.JavaVersion;
import net.ccbluex.avocado.utils.io.MiscUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0000\u001a\u0004\u0018\u00010\u00018FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2={"javaVersion", "Lnet/ccbluex/avocado/utils/client/JavaVersion;", "getJavaVersion", "()Lnet/ccbluex/avocado/utils/client/JavaVersion;", "javaVersion$delegate", "Lkotlin/Lazy;", "Avocado"})
public final class JavaVersionKt {
    @NotNull
    private static final Lazy javaVersion$delegate = LazyKt.lazy(JavaVersionKt::javaVersion_delegate$lambda$1);

    @Nullable
    public static final JavaVersion getJavaVersion() {
        Lazy lazy = javaVersion$delegate;
        return (JavaVersion)lazy.getValue();
    }

    private static final JavaVersion javaVersion_delegate$lambda$1() {
        JavaVersion javaVersion;
        String javaVersion2 = System.getProperty("java.version");
        Regex regex = new Regex("(\\d+)(?:\\.(\\d+))?(?:\\.(\\d+))?_?(\\d+)?");
        try {
            Intrinsics.checkNotNull(javaVersion2);
            MatchResult matchResult = regex.matchEntire(javaVersion2);
            Intrinsics.checkNotNull(matchResult);
            MatchResult matchResult2 = matchResult;
            MatchResult.Destructured destructured = matchResult2.getDestructured();
            String major = destructured.getMatch().getGroupValues().get(1);
            String minor = destructured.getMatch().getGroupValues().get(2);
            String patch = destructured.getMatch().getGroupValues().get(3);
            String update = destructured.getMatch().getGroupValues().get(4);
            javaVersion = new JavaVersion(javaVersion2, Integer.parseInt(major), Integer.parseInt(minor), patch, Integer.parseInt(update));
        }
        catch (Exception e2) {
            ClientUtils.INSTANCE.getLOGGER().error("Failed to parse Java version " + javaVersion2);
            return null;
        }
        JavaVersion it = javaVersion;
        boolean bl = false;
        if (it.getMajor() == 1 && it.getMinor() < 8) {
            MiscUtils.showURL("https://www.java.com/download/manual.jsp");
            throw new IllegalStateException("You should start Avocado with Java 8! Get it from https://www.java.com/download/manual.jsp".toString());
        }
        return javaVersion;
    }
}

