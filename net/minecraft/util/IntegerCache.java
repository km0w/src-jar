/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class IntegerCache {
    private static final Integer[] CACHE = new Integer[65535];

    public static Integer getInteger(int value) {
        return value >= 0 && value < CACHE.length ? CACHE[value] : new Integer(value);
    }

    static {
        int j = CACHE.length;
        for (int i2 = 0; i2 < j; ++i2) {
            IntegerCache.CACHE[i2] = i2;
        }
    }
}

