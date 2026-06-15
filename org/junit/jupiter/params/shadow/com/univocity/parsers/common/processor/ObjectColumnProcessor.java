/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractObjectColumnProcessor;

public class ObjectColumnProcessor
extends AbstractObjectColumnProcessor<ParsingContext>
implements RowProcessor {
    public ObjectColumnProcessor() {
        this(1000);
    }

    public ObjectColumnProcessor(int expectedRowCount) {
        super(expectedRowCount);
    }
}

