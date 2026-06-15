/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.DataProcessingException;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.RowProcessorErrorHandler;

final class NoopRowProcessorErrorHandler
implements RowProcessorErrorHandler {
    public static final RowProcessorErrorHandler instance = new NoopRowProcessorErrorHandler();

    private NoopRowProcessorErrorHandler() {
    }

    @Override
    public void handleError(DataProcessingException error, Object[] inputRow, ParsingContext context) {
        throw error;
    }
}

