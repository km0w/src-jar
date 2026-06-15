/*
 * Decompiled with CFR 0.152.
 */
package net.optifine.util;

public class NumUtils {
    public static float limit(float val2, float min, float max) {
        return val2 < min ? min : (val2 > max ? max : val2);
    }

    public static int mod(int x, int y) {
        int i2 = x % y;
        if (i2 < 0) {
            i2 += y;
        }
        return i2;
    }
}

