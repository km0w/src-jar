/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.DefaultConversionProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowWriterProcessor;

public class ObjectRowWriterProcessor
extends DefaultConversionProcessor
implements RowWriterProcessor<Object[]> {
    private NormalizedString[] normalizedHeaders;
    private String[] previousHeaders;

    public Object[] write(Object[] input, String[] headers2, int[] indexesToWrite) {
        if (this.previousHeaders != headers2) {
            this.previousHeaders = headers2;
            this.normalizedHeaders = NormalizedString.toArray(headers2);
        }
        return this.write(input, this.normalizedHeaders, indexesToWrite);
    }

    @Override
    public Object[] write(Object[] input, NormalizedString[] headers2, int[] indexesToWrite) {
        if (input == null) {
            return null;
        }
        Object[] output = new Object[input.length];
        System.arraycopy(input, 0, output, 0, input.length);
        if (this.reverseConversions(false, output, headers2, indexesToWrite)) {
            return output;
        }
        return null;
    }
}

