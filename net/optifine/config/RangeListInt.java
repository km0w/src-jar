/*
 * Decompiled with CFR 0.152.
 */
package net.optifine.config;

import net.minecraft.src.Config;
import net.optifine.config.RangeInt;

public class RangeListInt {
    private RangeInt[] ranges = new RangeInt[0];

    public RangeListInt() {
    }

    public RangeListInt(RangeInt ri) {
        this.addRange(ri);
    }

    public void addRange(RangeInt ri) {
        this.ranges = (RangeInt[])Config.addObjectToArray(this.ranges, ri);
    }

    public boolean isInRange(int val2) {
        for (int i2 = 0; i2 < this.ranges.length; ++i2) {
            RangeInt rangeint = this.ranges[i2];
            if (!rangeint.isInRange(val2)) continue;
            return true;
        }
        return false;
    }

    public int getCountRanges() {
        return this.ranges.length;
    }

    public RangeInt getRange(int i2) {
        return this.ranges[i2];
    }

    public String toString() {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append("[");
        for (int i2 = 0; i2 < this.ranges.length; ++i2) {
            RangeInt rangeint = this.ranges[i2];
            if (i2 > 0) {
                stringbuffer.append(", ");
            }
            stringbuffer.append(rangeint.toString());
        }
        stringbuffer.append("]");
        return stringbuffer.toString();
    }
}

