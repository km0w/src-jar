/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.AbstractProcessor;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.processor.core.Processor;

public final class NoopProcessor
extends AbstractProcessor {
    public static final Processor instance = new NoopProcessor();

    private NoopProcessor() {
    }
}

