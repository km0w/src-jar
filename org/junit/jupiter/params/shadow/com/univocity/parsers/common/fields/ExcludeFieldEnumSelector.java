/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ArgumentUtils;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.ExcludeFieldNameSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSet;

public class ExcludeFieldEnumSelector
extends FieldSet<Enum>
implements FieldSelector {
    private ExcludeFieldNameSelector names = new ExcludeFieldNameSelector();

    @Override
    public int[] getFieldIndexes(NormalizedString[] headers2) {
        if (headers2 == null) {
            return null;
        }
        this.names.set(ArgumentUtils.toArray(this.get()));
        return this.names.getFieldIndexes(headers2);
    }

    @Override
    public String describe() {
        return "undesired " + super.describe();
    }

    @Override
    public ExcludeFieldEnumSelector clone() {
        ExcludeFieldEnumSelector out = (ExcludeFieldEnumSelector)super.clone();
        out.names = (ExcludeFieldNameSelector)this.names.clone();
        return out;
    }

    @Override
    public int[] getFieldIndexes(String[] headers2) {
        return this.getFieldIndexes(NormalizedString.toIdentifierGroupArray(headers2));
    }
}

