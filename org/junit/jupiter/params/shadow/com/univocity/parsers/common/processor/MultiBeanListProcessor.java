/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractMultiBeanListProcessor;

public class MultiBeanListProcessor
extends AbstractMultiBeanListProcessor<ParsingContext>
implements RowProcessor {
    public MultiBeanListProcessor(int expectedBeanCount, Class ... beanTypes) {
        super(expectedBeanCount, beanTypes);
    }

    public MultiBeanListProcessor(Class ... beanTypes) {
        super(beanTypes);
    }
}

