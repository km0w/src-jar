/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  java.lang.Module
 *  org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
 *  org.graalvm.nativeimage.hosted.Feature
 *  org.graalvm.nativeimage.hosted.Feature$BeforeAnalysisAccess
 *  org.graalvm.nativeimage.hosted.RuntimeResourceAccess
 */
package okhttp3.internal.graal;

import kotlin.Metadata;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.graalvm.nativeimage.hosted.Feature;
import org.graalvm.nativeimage.hosted.RuntimeResourceAccess;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0017\u00a8\u0006\u0007"}, d2={"Lokhttp3/internal/graal/OkHttpFeature;", "Lorg/graalvm/nativeimage/hosted/Feature;", "()V", "beforeAnalysis", "", "access", "Lorg/graalvm/nativeimage/hosted/Feature$BeforeAnalysisAccess;", "okhttp"})
public final class OkHttpFeature
implements Feature {
    @IgnoreJRERequirement
    public void beforeAnalysis(@Nullable Feature.BeforeAnalysisAccess access) {
        RuntimeResourceAccess.addResource((Module)ClassLoader.getSystemClassLoader().getUnnamedModule(), (String)"okhttp3/internal/publicsuffix/PublicSuffixDatabase.gz");
    }
}

