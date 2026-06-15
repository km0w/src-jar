/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractListProcessor;

public class RowListProcessor
extends AbstractListProcessor<ParsingContext>
implements RowProcessor {
    public RowListProcessor() {
    }

    public RowListProcessor(int expectedRowCount) {
        super(expectedRowCount);
    }
}

