/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractMultiBeanProcessor;

public abstract class MultiBeanProcessor
extends AbstractMultiBeanProcessor<ParsingContext>
implements RowProcessor {
    public MultiBeanProcessor(Class ... beanTypes) {
        super(beanTypes);
    }
}

