/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;

public interface RowWriterProcessor<T> {
    public Object[] write(T var1, NormalizedString[] var2, int[] var3);
}

