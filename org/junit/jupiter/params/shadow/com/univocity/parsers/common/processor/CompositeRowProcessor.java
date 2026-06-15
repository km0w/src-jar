/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.CompositeProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.Processor;

public class CompositeRowProcessor
extends CompositeProcessor<ParsingContext>
implements RowProcessor {
    public CompositeRowProcessor(Processor ... processors) {
        super(processors);
    }
}

