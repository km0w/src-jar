/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.io;

import java.io.IOException;
import org.apache.pdfbox.io.RandomAccess;
import org.apache.pdfbox.io.RandomAccessReadWriteBuffer;
import org.apache.pdfbox.io.RandomAccessStreamCache;

public class RandomAccessStreamCacheImpl
implements RandomAccessStreamCache {
    @Override
    public void close() throws IOException {
    }

    @Override
    public RandomAccess createBuffer() throws IOException {
        return new RandomAccessReadWriteBuffer();
    }
}

