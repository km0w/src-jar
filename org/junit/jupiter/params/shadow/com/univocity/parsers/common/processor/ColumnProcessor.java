/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractColumnProcessor;

public class ColumnProcessor
extends AbstractColumnProcessor<ParsingContext>
implements RowProcessor {
    public ColumnProcessor() {
        super(1000);
    }

    public ColumnProcessor(int expectedRowCount) {
        super(expectedRowCount);
    }
}

