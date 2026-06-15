/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractBatchedObjectColumnProcessor;

public abstract class BatchedObjectColumnProcessor
extends AbstractBatchedObjectColumnProcessor<ParsingContext>
implements RowProcessor {
    public BatchedObjectColumnProcessor(int rowsPerBatch) {
        super(rowsPerBatch);
    }
}

