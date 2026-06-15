/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractBeanListProcessor;

public class BeanListProcessor<T>
extends AbstractBeanListProcessor<T, ParsingContext>
implements RowProcessor {
    public BeanListProcessor(Class<T> beanType) {
        super(beanType);
    }

    public BeanListProcessor(Class<T> beanType, int expectedBeanCount) {
        super(beanType, expectedBeanCount);
    }
}

