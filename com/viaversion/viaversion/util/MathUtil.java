/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.util;

public final class MathUtil {
    public static final float EPSILON = 1.0E-5f;

    public static int ceil(float value) {
        int intValue = (int)value;
        return value > (float)intValue ? intValue + 1 : intValue;
    }

    public static int ceilLog2(int i2) {
        return i2 > 0 ? 32 - Integer.numberOfLeadingZeros(i2 - 1) : 0;
    }

    public static long ceilLong(double d2) {
        long l = (long)d2;
        return d2 > (double)l ? l + 1L : l;
    }

    public static int clamp(int i2, int min, int max) {
        if (i2 < min) {
            return min;
        }
        return i2 > max ? max : i2;
    }

    public static double clamp(double d2, double min, double max) {
        if (d2 < min) {
            return min;
        }
        return d2 > max ? max : d2;
    }

    public static long clamp(long l, long min, long max) {
        if (l < min) {
            return min;
        }
        return l > max ? max : l;
    }
}

