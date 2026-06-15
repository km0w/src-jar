/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields;

import java.util.HashSet;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ArgumentUtils;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSet;

public class ExcludeFieldNameSelector
extends FieldSet<String>
implements FieldSelector,
Cloneable {
    @Override
    public int[] getFieldIndexes(NormalizedString[] headers2) {
        if (headers2 == null) {
            return null;
        }
        Object[] normalizedHeaders = headers2;
        HashSet<NormalizedString> chosenFields = NormalizedString.toHashSet(this.get());
        Object[] unknownFields = ArgumentUtils.findMissingElements(normalizedHeaders, chosenFields);
        int[] out = new int[normalizedHeaders.length - (chosenFields.size() - unknownFields.length)];
        int j = 0;
        for (int i2 = 0; i2 < normalizedHeaders.length; ++i2) {
            if (chosenFields.contains(normalizedHeaders[i2])) continue;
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

