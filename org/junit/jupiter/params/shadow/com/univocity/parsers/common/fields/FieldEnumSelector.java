/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ArgumentUtils;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldNameSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSet;

public class FieldEnumSelector
extends FieldSet<Enum>
implements FieldSelector {
    private FieldNameSelector names = new FieldNameSelector();

    public int getFieldIndex(Enum column) {
        return this.names.getFieldIndex(column.toString());
    }

    @Override
    public int[] getFieldIndexes(NormalizedString[] headers2) {
        if (headers2 == null) {
            return null;
        }
        this.names.set(ArgumentUtils.toArray(this.get()));
        return this.names.getFieldIndexes(headers2);
    }

    @Override
    public FieldEnumSelector clone() {
        FieldEnumSelector out = (FieldEnumSelector)super.clone();
        out.names = (FieldNameSelector)this.names.clone();
        return out;
    }

    @Override
    public int[] getFieldIndexes(String[] headers2) {
        return this.getFieldIndexes(NormalizedString.toIdentifierGroupArray(headers2));
    }
}

