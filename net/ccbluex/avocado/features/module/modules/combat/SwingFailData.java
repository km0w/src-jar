/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/SwingFailData;", "", "vec3", "Lnet/minecraft/util/Vec3;", "startTime", "", "<init>", "(Lnet/minecraft/util/Vec3;J)V", "getVec3", "()Lnet/minecraft/util/Vec3;", "getStartTime", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
public final class SwingFailData {
    @NotNull
    private final Vec3 vec3;
    private final long startTime;

    public SwingFailData(@NotNull Vec3 vec3, long startTime) {
        Intrinsics.checkNotNullParameter(vec3, "vec3");
        this.vec3 = vec3;
        this.startTime = startTime;
    }

    @NotNull
    public final Vec3 getVec3() {
        return this.vec3;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final Vec3 component1() {
        return this.vec3;
    }

    public final long component2() {
        return this.startTime;
    }

    @NotNull
    public final SwingFailData copy(@NotNull Vec3 vec3, long startTime) {
        Intrinsics.checkNotNullParameter(vec3, "vec3");
        return new SwingFailData(vec3, startTime);
    }

    public static /* synthetic */ SwingFailData copy$default(SwingFailData swingFailData, Vec3 vec3, long l, int n, Object object) {
        if ((n & 1) != 0) {
            vec3 = swingFailData.vec3;
        }
        if ((n & 2) != 0) {
            l = swingFailData.startTime;
        }
        return swingFailData.copy(vec3, l);
    }

    @NotNull
    public String toString() {
        return "SwingFailData(vec3=" + this.vec3 + ", startTime=" + this.startTime + ")";
    }

    public int hashCode() {
        int result2 = this.vec3.hashCode();
        result2 = result2 * 31 + Long.hashCode(this.startTime);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwingFailData)) {
            return false;
        }
        SwingFailData swingFailData = (SwingFailData)other;
        if (!Intrinsics.areEqual(this.vec3, swingFailData.vec3)) {
            return false;
        }
        return this.startTime == swingFailData.startTime;
    }
}

