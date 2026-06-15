/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/utils/render/AnimationUtils;", "", "<init>", "()V", "easeOut", "", "t", "d", "easeOutElastic", "x", "Avocado"})
public final class AnimationUtils {
    @NotNull
    public static final AnimationUtils INSTANCE = new AnimationUtils();

    private AnimationUtils() {
    }

    public final float easeOut(float t, float d2) {
        return (float)Math.pow(t / d2 - 1.0f, 3) + 1.0f;
    }

    public final float easeOutElastic(float x) {
        float f = x;
        return f == 0.0f || f == 1.0f ? x : (float)Math.pow(2.0f, (float)-10 * x) * (float)Math.sin((x * (float)10 - 0.75f) * 2.0943952f) + 1.0f;
    }
}

