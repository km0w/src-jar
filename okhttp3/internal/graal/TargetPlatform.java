/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.oracle.svm.core.annotate.Substitute
 *  com.oracle.svm.core.annotate.TargetClass
 */
package okhttp3.internal.graal;

import com.oracle.svm.core.annotate.Substitute;
import com.oracle.svm.core.annotate.TargetClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.platform.Jdk9Platform;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

@TargetClass(value=Platform.Companion.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2={"Lokhttp3/internal/graal/TargetPlatform;", "", "()V", "findPlatform", "Lokhttp3/internal/platform/Platform;", "okhttp"})
public final class TargetPlatform {
    @Substitute
    @NotNull
    public final Platform findPlatform() {
        Jdk9Platform jdk9Platform = Jdk9Platform.Companion.buildIfSupported();
        Intrinsics.checkNotNull(jdk9Platform);
        return jdk9Platform;
    }
}

