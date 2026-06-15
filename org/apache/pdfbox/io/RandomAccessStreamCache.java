/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.io;

import java.io.Closeable;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccess;

public interface RandomAccessStreamCache
extends Closeable {
    public RandomAccess createBuffer() throws IOException;

    @FunctionalInterface
    public static interface StreamCacheCreateFunction {
        public RandomAccessStreamCache create() throws IOException;
    }
}

