/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import java.util.Iterator;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.Context;

public interface ResultIterator<T, C extends Context>
extends Iterator<T> {
    public C getContext();
}

