/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractBatchedColumnProcessor;

public abstract class BatchedColumnProcessor
extends AbstractBatchedColumnProcessor<ParsingContext>
implements RowProcessor {
    public BatchedColumnProcessor(int rowsPerBatch) {
        super(rowsPerBatch);
    }
}

