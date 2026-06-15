/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.record;

import org.junit.jupiter.params.shadow.com.univocity.parsers.conversions.Conversion;

class MetaData {
    public final int index;
    public Class<?> type = String.class;
    public Object defaultValue = null;
    private Conversion[] conversions = null;

    MetaData(int index) {
        this.index = index;
    }

    public Conversion[] getConversions() {
        return this.conversions;
    }

    public void setDefaultConversions(Conversion[] conversions) {
        this.conversions = conversions;
    }

    public Object convert(Object out) {
        if (this.conversions == null) {
            return out;
        }
        for (int i2 = 0; i2 < this.conversions.length; ++i2) {
            out = this.conversions[i2].execute(out);
        }
        return out;
    }
}

