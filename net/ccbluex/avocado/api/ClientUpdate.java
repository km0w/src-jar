/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.api;

import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.api.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/api/ClientUpdate;", "", "<init>", "()V", "gitInfo", "Ljava/util/Properties;", "getGitInfo", "()Ljava/util/Properties;", "reloadNewestVersion", "", "hasUpdate", "", "newestVersion", "Lnet/ccbluex/avocado/api/Build;", "getNewestVersion", "()Lnet/ccbluex/avocado/api/Build;", "Avocado"})
public final class ClientUpdate {
    @NotNull
    public static final ClientUpdate INSTANCE;
    @NotNull
    private static final Properties gitInfo;
    @Nullable
    private static final Build newestVersion;

    private ClientUpdate() {
    }

    @NotNull
    public final Properties getGitInfo() {
        return gitInfo;
    }

    public final void reloadNewestVersion() {
    }

    public final boolean hasUpdate() {
        return false;
    }

    @Nullable
    public final Build getNewestVersion() {
        return newestVersion;
    }

    static {
        Properties properties;
        INSTANCE = new ClientUpdate();
        Properties it = properties = new Properties();
        boolean bl = false;
        InputStream inputStream2 = Avocado.class.getClassLoader().getResourceAsStream("git.properties");
        if (inputStream2 != null) {
            it.load(inputStream2);
        } else {
            ((Map)it).put("git.build.version", "unofficial");
        }
        gitInfo = properties;
    }
}

