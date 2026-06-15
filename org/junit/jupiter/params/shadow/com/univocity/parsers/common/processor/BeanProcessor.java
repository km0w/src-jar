/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.helpers.MethodFilter;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractBeanProcessor;

public abstract class BeanProcessor<T>
extends AbstractBeanProcessor<T, ParsingContext>
implements RowProcessor {
    public BeanProcessor(Class<T> beanType) {
        super(beanType, MethodFilter.ONLY_SETTERS);
    }
}

