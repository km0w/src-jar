/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.client;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u00a8\u0006\u001e"}, d2={"Lnet/ccbluex/avocado/utils/client/JavaVersion;", "", "raw", "", "major", "", "minor", "patch", "update", "<init>", "(Ljava/lang/String;IILjava/lang/String;I)V", "getRaw", "()Ljava/lang/String;", "getMajor", "()I", "getMinor", "getPatch", "getUpdate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "Avocado"})
public final class JavaVersion {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String raw;
    private final int major;
    private final int minor;
    @NotNull
    private final String patch;
    private final int update;
    @NotNull
    public static final String DOWNLOAD_PAGE = "https://www.java.com/download/manual.jsp";

    public JavaVersion(@NotNull String raw, int major, int minor, @NotNull String patch, int update) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(patch, "patch");
        this.raw = raw;
        this.major = major;
        this.minor = minor;
        this.patch = patch;
        this.update = update;
    }

    @NotNull
    public final String getRaw() {
        return this.raw;
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    @NotNull
    public final String getPatch() {
        return this.patch;
    }

    public final int getUpdate() {
        return this.update;
    }

    @NotNull
    public final String component1() {
        return this.raw;
    }

    public final int component2() {
        return this.major;
    }

    public final int component3() {
        return this.minor;
    }

    @NotNull
    public final String component4() {
        return this.patch;
    }

    public final int component5() {
        return this.update;
    }

    @NotNull
    public final JavaVersion copy(@NotNull String raw, int major, int minor, @NotNull String patch, int update) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(patch, "patch");
        return new JavaVersion(raw, major, minor, patch, update);
    }

    public static /* synthetic */ JavaVersion copy$default(JavaVersion javaVersion, String string, int n, int n2, String string2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = javaVersion.raw;
        }
        if ((n4 & 2) != 0) {
            n = javaVersion.major;
        }
        if ((n4 & 4) != 0) {
            n2 = javaVersion.minor;
        }
        if ((n4 & 8) != 0) {
            string2 = javaVersion.patch;
        }
        if ((n4 & 0x10) != 0) {
            n3 = javaVersion.update;
        }
        return javaVersion.copy(string, n, n2, string2, n3);
    }

    @NotNull
    public String toString() {
        return "JavaVersion(raw=" + this.raw + ", major=" + this.major + ", minor=" + this.minor + ", patch=" + this.patch + ", update=" + this.update + ")";
    }

    public int hashCode() {
        int result2 = this.raw.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.major);
        result2 = result2 * 31 + Integer.hashCode(this.minor);
        result2 = result2 * 31 + this.patch.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.update);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JavaVersion)) {
            return false;
        }
        JavaVersion javaVersion = (JavaVersion)other;
        if (!Intrinsics.areEqual(this.raw, javaVersion.raw)) {
            return false;
        }
        if (this.major != javaVersion.major) {
            return false;
        }
        if (this.minor != javaVersion.minor) {
            return false;
        }
        if (!Intrinsics.areEqual(this.patch, javaVersion.patch)) {
            return false;
        }
        return this.update == javaVersion.update;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/utils/client/JavaVersion$Companion;", "", "<init>", "()V", "DOWNLOAD_PAGE", "", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

