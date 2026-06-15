/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render.animation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.render.animation.AnimationType;
import net.ccbluex.avocado.utils.render.animation.AnimationUtil;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0018\u001a\u00020\u0016J\u0006\u0010\u0019\u001a\u00020\u0016J&\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/utils/render/animation/Animation;", "", "<init>", "()V", "duration", "", "startTime", "start", "", "value", "getValue", "()D", "setValue", "(D)V", "end", "getEnd", "setEnd", "type", "Lnet/ccbluex/avocado/utils/render/animation/AnimationType;", "", "isStarted", "()Z", "", "", "update", "reset", "fstart", "Avocado"})
public final class Animation {
    private long duration;
    private long startTime;
    private double start;
    private double value;
    private double end;
    @NotNull
    private AnimationType type = AnimationType.LINEAR;
    private boolean isStarted;

    public final double getValue() {
        return this.value;
    }

    public final void setValue(double d2) {
        this.value = d2;
    }

    public final double getEnd() {
        return this.end;
    }

    public final void setEnd(double d2) {
        this.end = d2;
    }

    public final boolean isStarted() {
        return this.isStarted;
    }

    public final void start(double start, double end, float duration, @NotNull AnimationType type) {
        Intrinsics.checkNotNullParameter((Object)type, "type");
        if (this.isStarted) {
            return;
        }
        if (!(start == this.start) || !(end == this.end) || (long)(duration * (float)1000) != this.duration || type != this.type) {
            this.duration = (long)(duration * (float)1000);
            this.start = start;
            this.startTime = System.currentTimeMillis();
            this.value = start;
            this.end = end;
            this.type = type;
            this.isStarted = true;
        }
    }

    public final void update() {
        double result2;
        if (!this.isStarted) {
            return;
        }
        this.value = result2 = (switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
            case 1 -> AnimationUtil.INSTANCE.linear(this.startTime, this.duration, this.start, this.end);
            case 2 -> AnimationUtil.INSTANCE.easeInQuad(this.startTime, this.duration, this.start, this.end);
            case 3 -> AnimationUtil.INSTANCE.easeOutQuad(this.startTime, this.duration, this.start, this.end);
            case 4 -> AnimationUtil.INSTANCE.easeInOutQuad(this.startTime, this.duration, this.start, this.end);
            case 5 -> AnimationUtil.INSTANCE.easeInElastic(System.currentTimeMillis() - this.startTime, this.start, this.end - this.start, this.duration);
            case 6 -> AnimationUtil.INSTANCE.easeOutElastic(System.currentTimeMillis() - this.startTime, this.start, this.end - this.start, this.duration);
            case 7 -> AnimationUtil.INSTANCE.easeInOutElastic(System.currentTimeMillis() - this.startTime, this.start, this.end - this.start, this.duration);
            case 8 -> AnimationUtil.INSTANCE.easeInBack(System.currentTimeMillis() - this.startTime, this.start, this.end - this.start, this.duration);
            case 9 -> AnimationUtil.INSTANCE.easeOutBack(System.currentTimeMillis() - this.startTime, this.start, this.end - this.start, this.duration);
            default -> this.value;
        });
        if (System.currentTimeMillis() - this.startTime > this.duration) {
            this.isStarted = false;
            this.value = this.end;
        }
    }

    public final void reset() {
        this.value = 0.0;
        this.start = 0.0;
        this.end = 0.0;
        this.startTime = System.currentTimeMillis();
        this.isStarted = false;
    }

    public final void fstart(double start, double end, float duration, @NotNull AnimationType type) {
        Intrinsics.checkNotNullParameter((Object)type, "type");
        this.isStarted = false;
        this.start(start, end, duration, type);
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AnimationType.values().length];
            try {
                nArray[AnimationType.LINEAR.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_IN_QUAD.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_OUT_QUAD.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_IN_OUT_QUAD.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_IN_ELASTIC.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_OUT_ELASTIC.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_IN_OUT_ELASTIC.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_IN_BACK.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AnimationType.EASE_OUT_BACK.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

