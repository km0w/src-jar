/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.io;

import java.io.Closeable;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessReadView;

public interface RandomAccessRead
extends Closeable {
    public int read() throws IOException;

    default public int read(byte[] b2) throws IOException {
        return this.read(b2, 0, b2.length);
    }

    public int read(byte[] var1, int var2, int var3) throws IOException;

    public long getPosition() throws IOException;

    public void seek(long var1) throws IOException;

    public long length() throws IOException;

    public boolean isClosed();

    default public int peek() throws IOException {
        int result2 = this.read();
        if (result2 != -1) {
            this.rewind(1);
        }
        return result2;
    }

    default public void rewind(int bytes) throws IOException {
        this.seek(this.getPosition() - (long)bytes);
    }

    public boolean isEOF() throws IOException;

    default public int available() throws IOException {
        return (int)Math.min(this.length() - this.getPosition(), Integer.MAX_VALUE);
    }

    default public void skip(int length) throws IOException {
        this.seek(this.getPosition() + (long)length);
    }

    public RandomAccessReadView createView(long var1, long var3) throws IOException;
}

