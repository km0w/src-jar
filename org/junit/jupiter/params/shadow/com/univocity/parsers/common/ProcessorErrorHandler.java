/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.DataProcessingException;

public interface ProcessorErrorHandler<T extends Context> {
    public void handleError(DataProcessingException var1, Object[] var2, T var3);
}

