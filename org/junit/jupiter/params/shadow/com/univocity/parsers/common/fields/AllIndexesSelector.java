/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;

public class AllIndexesSelector
implements FieldSelector {
    @Override
    public int[] getFieldIndexes(NormalizedString[] headers2) {
        if (headers2 == null) {
            return null;
        }
        int[] out = new int[headers2.length];
        for (int i2 = 0; i2 < out.length; ++i2) {
            out[i2] = i2;
        }
        return out;
    }

    @Override
    public String describe() {
        return "all fields";
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Override
    public int[] getFieldIndexes(String[] headers2) {
        return this.getFieldIndexes(NormalizedString.toIdentifierGroupArray(headers2));
    }
}

