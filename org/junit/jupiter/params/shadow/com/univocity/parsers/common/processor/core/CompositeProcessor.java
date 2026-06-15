/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.Processor;

public class CompositeProcessor<C extends Context>
implements Processor<C> {
    private final Processor[] processors;

    public CompositeProcessor(Processor ... processors) {
        this.processors = processors;
    }

    @Override
    public void processStarted(C context) {
        for (int i2 = 0; i2 < this.processors.length; ++i2) {
            this.processors[i2].processStarted(context);
        }
    }

    @Override
    public void rowProcessed(String[] row, C context) {
        for (int i2 = 0; i2 < this.processors.length; ++i2) {
            this.processors[i2].rowProcessed(row, context);
        }
    }

    @Override
    public void processEnded(C context) {
        for (int i2 = 0; i2 < this.processors.length; ++i2) {
            this.processors[i2].processEnded(context);
        }
    }
}

