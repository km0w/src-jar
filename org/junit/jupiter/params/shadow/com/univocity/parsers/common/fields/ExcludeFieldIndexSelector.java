/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields;

import java.util.HashSet;
import java.util.Iterator;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSet;

public class ExcludeFieldIndexSelector
extends FieldSet<Integer>
implements FieldSelector {
    @Override
    public int[] getFieldIndexes(NormalizedString[] columns) {
        if (columns == null) {
            return null;
        }
        HashSet chosenFields = new HashSet(this.get());
        Iterator it = chosenFields.iterator();
        while (it.hasNext()) {
            Integer chosenIndex = (Integer)it.next();
            if (chosenIndex < columns.length && chosenIndex >= 0) continue;
            it.remove();
        }
        int[] out = new int[columns.length - chosenFields.size()];
        int j = 0;
        for (int i2 = 0; i2 < columns.length; ++i2) {
            if (chosenFields.contains(i2)) continue;
            out[j++] = i2;
        }
        return out;
    }

    @Override
    public String describe() {
        return "undesired " + super.describe();
    }

    @Override
    public int[] getFieldIndexes(String[] headers2) {
        return this.getFieldIndexes(NormalizedString.toIdentifierGroupArray(headers2));
    }
}

