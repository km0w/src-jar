/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSet;
import org.junit.jupiter.params.shadow.com.univocity.parsers.conversions.Conversion;

public interface ConversionProcessor {
    public FieldSet<Integer> convertIndexes(Conversion ... var1);

    public void convertAll(Conversion ... var1);

    public FieldSet<String> convertFields(Conversion ... var1);

    public void convertType(Class<?> var1, Conversion ... var2);
}

