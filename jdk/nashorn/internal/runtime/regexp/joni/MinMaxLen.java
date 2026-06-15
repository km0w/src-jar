/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.runtime.regexp.joni;

final class MinMaxLen {
    int min;
    int max;
    private static final short[] distValues = new short[]{1000, 500, 333, 250, 200, 167, 143, 125, 111, 100, 91, 83, 77, 71, 67, 63, 59, 56, 53, 50, 48, 45, 43, 42, 40, 38, 37, 36, 34, 33, 32, 31, 30, 29, 29, 28, 27, 26, 26, 25, 24, 24, 23, 23, 22, 22, 21, 21, 20, 20, 20, 19, 19, 19, 18, 18, 18, 17, 17, 17, 16, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 14, 14, 14, 13, 13, 13, 13, 13, 13, 12, 12, 12, 12, 12, 12, 11, 11, 11, 11, 11, 11, 11, 11, 11, 10, 10, 10, 10, 10};
    static final int INFINITE_DISTANCE = Integer.MAX_VALUE;

    MinMaxLen() {
    }

    MinMaxLen(int min, int max) {
        this.min = min;
        this.max = max;
    }

    int distanceValue() {
        if (this.max == Integer.MAX_VALUE) {
            return 0;
        }
        int d2 = this.max - this.min;
        return d2 < distValues.length ? distValues[d2] : 1;
    }

    int compareDistanceValue(MinMaxLen other, int v1p, int v2p) {
        int v1 = v1p;
        int v2 = v2p;
        if (v2 <= 0) {
            return -1;
        }
        if (v1 <= 0) {
            return 1;
        }
        if ((v2 *= other.distanceValue()) > (v1 *= this.distanceValue())) {
            return 1;
        }
        if (v2 < v1) {
            return -1;
        }
        if (other.min < this.min) {
            return 1;
        }
        if (other.min > this.min) {
            return -1;
        }
        return 0;
    }

    boolean equal(MinMaxLen other) {
        return this.min == other.min && this.max == other.max;
    }

    void set(int min, int max) {
        this.min = min;
        this.max = max;
    }

    void clear() {
        this.max = 0;
        this.min = 0;
    }

    void copy(MinMaxLen other) {
        this.min = other.min;
        this.max = other.max;
    }

    void add(MinMaxLen other) {
        this.min = MinMaxLen.distanceAdd(this.min, other.min);
        this.max = MinMaxLen.distanceAdd(this.max, other.max);
    }

    void addLength(int len) {
        this.min = MinMaxLen.distanceAdd(this.min, len);
        this.max = MinMaxLen.distanceAdd(this.max, len);
    }

    void altMerge(MinMaxLen other) {
        if (this.min > other.min) {
            this.min = other.min;
        }
        if (this.max < other.max) {
            this.max = other.max;
        }
    }

    static int distanceAdd(int d1, int d2) {
        if (d1 == Integer.MAX_VALUE || d2 == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (d1 <= Integer.MAX_VALUE - d2) {
            return d1 + d2;
        }
        return Integer.MAX_VALUE;
    }

    static int distanceMultiply(int d2, int m) {
        if (m == 0) {
            return 0;
        }
        if (d2 < Integer.MAX_VALUE / m) {
            return d2 * m;
        }
        return Integer.MAX_VALUE;
    }

    static String distanceRangeToString(int a2, int b2) {
        String s = "";
        s = a2 == Integer.MAX_VALUE ? s + "inf" : s + "(" + a2 + ")";
        s = s + "-";
        s = b2 == Integer.MAX_VALUE ? s + "inf" : s + "(" + b2 + ")";
        return s;
    }
}

