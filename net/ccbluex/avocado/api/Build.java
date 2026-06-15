/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.api;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\nH\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001J\t\u0010)\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/api/Build;", "", "buildId", "", "commitId", "", "branch", "lbVersion", "mcVersion", "release", "", "date", "message", "url", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBuildId", "()I", "getCommitId", "()Ljava/lang/String;", "getBranch", "getLbVersion", "getMcVersion", "getRelease", "()Z", "getDate", "getMessage", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Avocado"})
public final class Build {
    @SerializedName(value="build_id")
    private final int buildId;
    @SerializedName(value="commit_id")
    @NotNull
    private final String commitId;
    @NotNull
    private final String branch;
    @SerializedName(value="lb_version")
    @NotNull
    private final String lbVersion;
    @SerializedName(value="mc_version")
    @NotNull
    private final String mcVersion;
    private final boolean release;
    @NotNull
    private final String date;
    @NotNull
    private final String message;
    @NotNull
    private final String url;

    public Build(int buildId, @NotNull String commitId, @NotNull String branch, @NotNull String lbVersion, @NotNull String mcVersion, boolean release, @NotNull String date, @NotNull String message, @NotNull String url) {
        Intrinsics.checkNotNullParameter(commitId, "commitId");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(lbVersion, "lbVersion");
        Intrinsics.checkNotNullParameter(mcVersion, "mcVersion");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(url, "url");
        this.buildId = buildId;
        this.commitId = commitId;
        this.branch = branch;
        this.lbVersion = lbVersion;
        this.mcVersion = mcVersion;
        this.release = release;
        this.date = date;
        this.message = message;
        this.url = url;
    }

    public final int getBuildId() {
        return this.buildId;
    }

    @NotNull
    public final String getCommitId() {
        return this.commitId;
    }

    @NotNull
    public final String getBranch() {
        return this.branch;
    }

    @NotNull
    public final String getLbVersion() {
        return this.lbVersion;
    }

    @NotNull
    public final String getMcVersion() {
        return this.mcVersion;
    }

    public final boolean getRelease() {
        return this.release;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int component1() {
        return this.buildId;
    }

    @NotNull
    public final String component2() {
        return this.commitId;
    }

    @NotNull
    public final String component3() {
        return this.branch;
    }

    @NotNull
    public final String component4() {
        return this.lbVersion;
    }

    @NotNull
    public final String component5() {
        return this.mcVersion;
    }

    public final boolean component6() {
        return this.release;
    }

    @NotNull
    public final String component7() {
        return this.date;
    }

    @NotNull
    public final String component8() {
        return this.message;
    }

    @NotNull
    public final String component9() {
        return this.url;
    }

    @NotNull
    public final Build copy(int buildId, @NotNull String commitId, @NotNull String branch, @NotNull String lbVersion, @NotNull String mcVersion, boolean release, @NotNull String date, @NotNull String message, @NotNull String url) {
        Intrinsics.checkNotNullParameter(commitId, "commitId");
        Intrinsics.checkNotNullParameter(branch, "branch");
        Intrinsics.checkNotNullParameter(lbVersion, "lbVersion");
        Intrinsics.checkNotNullParameter(mcVersion, "mcVersion");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(url, "url");
        return new Build(buildId, commitId, branch, lbVersion, mcVersion, release, date, message, url);
    }

    public static /* synthetic */ Build copy$default(Build build, int n, String string, String string2, String string3, String string4, boolean bl, String string5, String string6, String string7, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = build.buildId;
        }
        if ((n2 & 2) != 0) {
            string = build.commitId;
        }
        if ((n2 & 4) != 0) {
            string2 = build.branch;
        }
        if ((n2 & 8) != 0) {
            string3 = build.lbVersion;
        }
        if ((n2 & 0x10) != 0) {
            string4 = build.mcVersion;
        }
        if ((n2 & 0x20) != 0) {
            bl = build.release;
        }
        if ((n2 & 0x40) != 0) {
            string5 = build.date;
        }
        if ((n2 & 0x80) != 0) {
            string6 = build.message;
        }
        if ((n2 & 0x100) != 0) {
            string7 = build.url;
        }
        return build.copy(n, string, string2, string3, string4, bl, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "Build(buildId=" + this.buildId + ", commitId=" + this.commitId + ", branch=" + this.branch + ", lbVersion=" + this.lbVersion + ", mcVersion=" + this.mcVersion + ", release=" + this.release + ", date=" + this.date + ", message=" + this.message + ", url=" + this.url + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.buildId);
        result2 = result2 * 31 + this.commitId.hashCode();
        result2 = result2 * 31 + this.branch.hashCode();
        result2 = result2 * 31 + this.lbVersion.hashCode();
        result2 = result2 * 31 + this.mcVersion.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.release);
        result2 = result2 * 31 + this.date.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + this.url.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Build)) {
            return false;
        }
        Build build = (Build)other;
        if (this.buildId != build.buildId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.commitId, build.commitId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.branch, build.branch)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.lbVersion, build.lbVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.mcVersion, build.mcVersion)) {
            return false;
        }
        if (this.release != build.release) {
            return false;
        }
        if (!Intrinsics.areEqual(this.date, build.date)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.message, build.message)) {
            return false;
        }
        return Intrinsics.areEqual(this.url, build.url);
    }
}

