/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ResultIterator;

public interface IterableResult<T, C extends Context>
extends Iterable<T> {
    public C getContext();

    public ResultIterator<T, C> iterator();
}

