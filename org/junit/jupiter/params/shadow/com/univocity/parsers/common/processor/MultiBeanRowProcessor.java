/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractMultiBeanRowProcessor;

public abstract class MultiBeanRowProcessor
extends AbstractMultiBeanRowProcessor<ParsingContext>
implements RowProcessor {
    public MultiBeanRowProcessor(Class ... beanTypes) {
        super(beanTypes);
    }
}

