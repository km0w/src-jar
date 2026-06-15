/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContextSnapshot;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContextWrapper;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractConcurrentProcessor;

public class ConcurrentRowProcessor
extends AbstractConcurrentProcessor<ParsingContext>
implements RowProcessor {
    public ConcurrentRowProcessor(RowProcessor rowProcessor) {
        super(rowProcessor);
    }

    public ConcurrentRowProcessor(RowProcessor rowProcessor, int limit) {
        super(rowProcessor, limit);
    }

    @Override
    protected ParsingContext copyContext(ParsingContext context) {
        return new ParsingContextSnapshot(context);
    }

    @Override
    protected ParsingContext wrapContext(ParsingContext context) {
        return new ParsingContextWrapper(context){

            @Override
            public long currentRecord() {
                return ConcurrentRowProcessor.this.getRowCount();
            }
        };
    }
}

