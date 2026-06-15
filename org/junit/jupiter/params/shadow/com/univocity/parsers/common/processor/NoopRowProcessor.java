/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.AbstractRowProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.RowProcessor;

public final class NoopRowProcessor
extends AbstractRowProcessor {
    public static final RowProcessor instance = new NoopRowProcessor();

    private NoopRowProcessor() {
    }
}

