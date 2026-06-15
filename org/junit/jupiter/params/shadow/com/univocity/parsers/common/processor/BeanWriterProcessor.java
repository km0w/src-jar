/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.helpers.MethodFilter;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldConversionMapping;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowWriterProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.BeanConversionProcessor;

public class BeanWriterProcessor<T>
extends BeanConversionProcessor<T>
implements RowWriterProcessor<T> {
    private NormalizedString[] normalizedHeaders;
    private String[] previousHeaders;

    public BeanWriterProcessor(Class<T> beanType) {
        super(beanType, MethodFilter.ONLY_GETTERS);
    }

    public Object[] write(T input, String[] headers2, int[] indexesToWrite) {
        if (this.previousHeaders != headers2) {
            this.previousHeaders = headers2;
            this.normalizedHeaders = NormalizedString.toArray(headers2);
        }
        return this.write(input, this.normalizedHeaders, indexesToWrite);
    }

    @Override
    public Object[] write(T input, NormalizedString[] headers2, int[] indexesToWrite) {
        if (!this.initialized) {
            super.initialize(headers2);
        }
        return this.reverseConversions(input, headers2, indexesToWrite);
    }

    @Override
    protected FieldConversionMapping cloneConversions() {
        return null;
    }
}

