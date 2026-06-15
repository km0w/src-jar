/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/BacktrackData;", "", "x", "", "y", "z", "time", "", "<init>", "(DDDJ)V", "getX", "()D", "getY", "getZ", "getTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
public final class BacktrackData {
    private final double x;
    private final double y;
    private final double z;
    private final long time;

    public BacktrackData(double x, double y, double z, long time) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.time = time;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final double getZ() {
        return this.z;
    }

    public final long getTime() {
        return this.time;
    }

    public final double component1() {
        return this.x;
    }

    public final double component2() {
        return this.y;
    }

    public final double component3() {
        return this.z;
    }

    public final long component4() {
        return this.time;
    }

    @NotNull
    public final BacktrackData copy(double x, double y, double z, long time) {
        return new BacktrackData(x, y, z, time);
    }

    public static /* synthetic */ BacktrackData copy$default(BacktrackData backtrackData, double d2, double d3, double d4, long l, int n, Object object) {
        if ((n & 1) != 0) {
            d2 = backtrackData.x;
        }
        if ((n & 2) != 0) {
            d3 = backtrackData.y;
        }
        if ((n & 4) != 0) {
            d4 = backtrackData.z;
        }
        if ((n & 8) != 0) {
            l = backtrackData.time;
        }
        return backtrackData.copy(d2, d3, d4, l);
    }

    @NotNull
    public String toString() {
        return "BacktrackData(x=" + this.x + ", y=" + this.y + ", z=" + this.z + ", time=" + this.time + ")";
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.x);
        result2 = result2 * 31 + Double.hashCode(this.y);
        result2 = result2 * 31 + Double.hashCode(this.z);
        result2 = result2 * 31 + Long.hashCode(this.time);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BacktrackData)) {
            return false;
        }
        BacktrackData backtrackData = (BacktrackData)other;
        if (Double.compare(this.x, backtrackData.x) != 0) {
            return false;
        }
        if (Double.compare(this.y, backtrackData.y) != 0) {
            return false;
        }
        if (Double.compare(this.z, backtrackData.z) != 0) {
            return false;
        }
        return this.time == backtrackData.time;
    }
}

