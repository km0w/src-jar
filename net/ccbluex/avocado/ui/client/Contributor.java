/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/ui/client/Contributor;", "", "name", "", "role", "contributions", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getRole", "getContributions", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Avocado"})
final class Contributor {
    @NotNull
    private final String name;
    @NotNull
    private final String role;
    @NotNull
    private final List<String> contributions;

    public Contributor(@NotNull String name, @NotNull String role, @NotNull List<String> contributions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(contributions, "contributions");
        this.name = name;
        this.role = role;
        this.contributions = contributions;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getRole() {
        return this.role;
    }

    @NotNull
    public final List<String> getContributions() {
        return this.contributions;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.role;
    }

    @NotNull
    public final List<String> component3() {
        return this.contributions;
    }

    @NotNull
    public final Contributor copy(@NotNull String name, @NotNull String role, @NotNull List<String> contributions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(contributions, "contributions");
        return new Contributor(name, role, contributions);
    }

    public static /* synthetic */ Contributor copy$default(Contributor contributor, String string, String string2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = contributor.name;
        }
        if ((n & 2) != 0) {
            string2 = contributor.role;
        }
        if ((n & 4) != 0) {
            list = contributor.contributions;
        }
        return contributor.copy(string, string2, list);
    }

    @NotNull
    public String toString() {
        return "Contributor(name=" + this.name + ", role=" + this.role + ", contributions=" + this.contributions + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + this.role.hashCode();
        result2 = result2 * 31 + ((Object)this.contributions).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contributor)) {
            return false;
        }
        Contributor contributor = (Contributor)other;
        if (!Intrinsics.areEqual(this.name, contributor.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.role, contributor.role)) {
            return false;
        }
        return Intrinsics.areEqual(this.contributions, contributor.contributions);
    }
}

