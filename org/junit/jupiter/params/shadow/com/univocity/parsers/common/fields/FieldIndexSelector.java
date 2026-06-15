/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields;

import java.util.List;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSet;

public class FieldIndexSelector
extends FieldSet<Integer>
implements FieldSelector {
    @Override
    public int[] getFieldIndexes(NormalizedString[] columns) {
        List chosenIndexes = this.get();
        int[] out = new int[chosenIndexes.size()];
        int i2 = 0;
        for (Integer index : chosenIndexes) {
            out[i2++] = index;
        }
        return out;
    }

    @Override
    public int[] getFieldIndexes(String[] headers2) {
        return this.getFieldIndexes(NormalizedString.toIdentifierGroupArray(headers2));
    }
}

