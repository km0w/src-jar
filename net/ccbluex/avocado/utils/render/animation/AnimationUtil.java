/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.animation;

import kotlin.Metadata;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tJ&\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ&\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ&\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ&\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tJ&\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ&\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ&\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ&\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ&\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006 "}, d2={"Lnet/ccbluex/avocado/utils/render/animation/AnimationUtil;", "", "<init>", "()V", "debugFPS", "", "getDebugFPS", "()F", "base", "", "current", "target", "speed", "linear", "startTime", "", "duration", "start", "end", "easeInQuad", "easeOutQuad", "easeInOutQuad", "easeInElastic", "t", "b", "c", "d", "easeOutElastic", "easeInOutElastic", "easeInBack", "easeOutBack", "breathe", "Avocado"})
public final class AnimationUtil {
    @NotNull
    public static final AnimationUtil INSTANCE = new AnimationUtil();

    private AnimationUtil() {
    }

    public final float getDebugFPS() {
        return Math.max((float)Minecraft.getDebugFPS(), 60.0f);
    }

    public final double base(double current, double target, double speed) {
        return (double)((int)((current + (target - current) * (speed / ((double)this.getDebugFPS() / 60.0))) * (double)1000)) / 1000.0;
    }

    public final double linear(long startTime, long duration, double start, double end) {
        return (end - start) * ((double)(System.currentTimeMillis() - startTime) * 1.0 / (double)duration) + start;
    }

    public final double easeInQuad(long startTime, long duration, double start, double end) {
        return (end - start) * Math.pow((double)(System.currentTimeMillis() - startTime) * 1.0 / (double)duration, 2.0) + start;
    }

    public final double easeOutQuad(long startTime, long duration, double start, double end) {
        float x = (float)(System.currentTimeMillis() - startTime) * 1.0f / (float)duration;
        float y = -x * x + (float)2 * x;
        return start + (end - start) * (double)y;
    }

    public final double easeInOutQuad(long startTime, long duration, double start, double end) {
        double d2;
        float t = (float)(System.currentTimeMillis() - startTime) * 1.0f / (float)duration;
        if ((t *= 2.0f) < 1.0f) {
            d2 = (end - start) / (double)2 * (double)t * (double)t + start;
        } else {
            float f = t;
            t = f + -1.0f;
            d2 = -(end - start) / (double)2 * (double)(t * (t - (float)2) - 1.0f) + start;
        }
        return d2;
    }

    public final double easeInElastic(double t, double b2, double c2, double d2) {
        double t2 = t;
        double s = 1.70158;
        double p = 0.0;
        double a2 = c2;
        if (t2 == 0.0) {
            return b2;
        }
        if ((t2 /= d2) == 1.0) {
            return b2 + c2;
        }
        p = d2 * 0.3;
        if (a2 < Math.abs(c2)) {
            a2 = c2;
            s = p / 4.0;
        } else {
            s = p / (Math.PI * 2) * Math.asin(c2 / a2);
        }
        double d3 = t2;
        t2 = d3 + -1.0;
        return -(a2 * Math.pow(2.0, (double)10 * t2) * Math.sin((t2 * d2 - s) * (Math.PI * 2) / p)) + b2;
    }

    public final double easeOutElastic(double t, double b2, double c2, double d2) {
        double t2 = t;
        double s = 1.70158;
        double p = 0.0;
        double a2 = c2;
        if (t2 == 0.0) {
            return b2;
        }
        if ((t2 /= d2) == 1.0) {
            return b2 + c2;
        }
        p = d2 * 0.3;
        if (a2 < Math.abs(c2)) {
            a2 = c2;
            s = p / 4.0;
        } else {
            s = p / (Math.PI * 2) * Math.asin(c2 / a2);
        }
        return a2 * Math.pow(2.0, (double)-10 * t2) * Math.sin((t2 * d2 - s) * (Math.PI * 2) / p) + c2 + b2;
    }

    public final double easeInOutElastic(double t, double b2, double c2, double d2) {
        double d3;
        double t2 = t;
        double s = 1.70158;
        double p = 0.0;
        double a2 = c2;
        if (t2 == 0.0) {
            return b2;
        }
        if ((t2 /= d2 / (double)2) == 2.0) {
            return b2 + c2;
        }
        p = d2 * 0.44999999999999996;
        if (a2 < Math.abs(c2)) {
            a2 = c2;
            s = p / 4.0;
        } else {
            s = p / (Math.PI * 2) * Math.asin(c2 / a2);
        }
        if (t2 < 1.0) {
            double d4 = t2;
            t2 = d4 + -1.0;
            d3 = -0.5 * (a2 * Math.pow(2.0, (double)10 * t2) * Math.sin((t2 * d2 - s) * (Math.PI * 2) / p)) + b2;
        } else {
            double d5 = t2;
            t2 = d5 + -1.0;
            d3 = a2 * Math.pow(2.0, (double)-10 * t2) * Math.sin((t2 * d2 - s) * (Math.PI * 2) / p) * 0.5 + c2 + b2;
        }
        return d3;
    }

    public final double easeInBack(double t, double b2, double c2, double d2) {
        double t2 = t;
        double s = 1.70158;
        return c2 * (t2 /= d2) * t2 * ((s + 1.0) * t2 - s) + b2;
    }

    public final double easeOutBack(double t, double b2, double c2, double d2) {
        double t2 = t;
        double s = 1.70158;
        t2 = t2 / d2 - 1.0;
        return c2 * (t2 * t2 * ((s + 1.0) * t2 + s) + 1.0) + b2;
    }

    public final float breathe(float duration) {
        float progress = (float)(System.currentTimeMillis() % (long)duration) / duration;
        return 0.5f * (float)(Math.sin(Math.PI * 2 * (double)progress) + 1.0);
    }
}

