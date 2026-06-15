/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.rotation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.rotation.Rotation;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/utils/rotation/VecRotation;", "", "vec", "Lnet/minecraft/util/Vec3;", "rotation", "Lnet/ccbluex/avocado/utils/rotation/Rotation;", "<init>", "(Lnet/minecraft/util/Vec3;Lnet/ccbluex/avocado/utils/rotation/Rotation;)V", "getVec", "()Lnet/minecraft/util/Vec3;", "getRotation", "()Lnet/ccbluex/avocado/utils/rotation/Rotation;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
public final class VecRotation {
    @NotNull
    private final Vec3 vec;
    @NotNull
    private final Rotation rotation;

    public VecRotation(@NotNull Vec3 vec, @NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(vec, "vec");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        this.vec = vec;
        this.rotation = rotation;
    }

    @NotNull
    public final Vec3 getVec() {
        return this.vec;
    }

    @NotNull
    public final Rotation getRotation() {
        return this.rotation;
    }

    @NotNull
    public final Vec3 component1() {
        return this.vec;
    }

    @NotNull
    public final Rotation component2() {
        return this.rotation;
    }

    @NotNull
    public final VecRotation copy(@NotNull Vec3 vec, @NotNull Rotation rotation) {
        Intrinsics.checkNotNullParameter(vec, "vec");
        Intrinsics.checkNotNullParameter(rotation, "rotation");
        return new VecRotation(vec, rotation);
    }

    public static /* synthetic */ VecRotation copy$default(VecRotation vecRotation, Vec3 vec3, Rotation rotation, int n, Object object) {
        if ((n & 1) != 0) {
            vec3 = vecRotation.vec;
        }
        if ((n & 2) != 0) {
            rotation = vecRotation.rotation;
        }
        return vecRotation.copy(vec3, rotation);
    }

    @NotNull
    public String toString() {
        return "VecRotation(vec=" + this.vec + ", rotation=" + this.rotation + ")";
    }

    public int hashCode() {
        int result2 = this.vec.hashCode();
        result2 = result2 * 31 + this.rotation.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VecRotation)) {
            return false;
        }
        VecRotation vecRotation = (VecRotation)other;
        if (!Intrinsics.areEqual(this.vec, vecRotation.vec)) {
            return false;
        }
        return Intrinsics.areEqual(this.rotation, vecRotation.rotation);
    }
}

