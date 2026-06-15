/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import java.util.TreeMap;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Format;

final class DummyFormat
extends Format {
    static final DummyFormat instance = new DummyFormat();

    private DummyFormat() {
    }

    @Override
    protected final TreeMap<String, Object> getConfiguration() {
        return new TreeMap<String, Object>();
    }
}

