/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.DataProcessingException;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ProcessorErrorHandler;

public final class NoopProcessorErrorHandler<T extends Context>
implements ProcessorErrorHandler<T> {
    public static final ProcessorErrorHandler instance = new NoopProcessorErrorHandler();

    private NoopProcessorErrorHandler() {
    }

    @Override
    public void handleError(DataProcessingException error, Object[] inputRow, T context) {
        throw error;
    }
}

