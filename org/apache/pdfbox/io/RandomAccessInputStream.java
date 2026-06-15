/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.io.RandomAccessRead;

public class RandomAccessInputStream
extends InputStream {
    private static final Log LOG = LogFactory.getLog(RandomAccessInputStream.class);
    private final RandomAccessRead input;
    private long position;

    public RandomAccessInputStream(RandomAccessRead randomAccessRead) {
        this.input = randomAccessRead;
        this.position = 0L;
    }

    void restorePosition() throws IOException {
        this.input.seek(this.position);
    }

    @Override
    public int available() throws IOException {
        return (int)Math.max(0L, Math.min(this.input.length() - this.position, Integer.MAX_VALUE));
    }

    @Override
    public int read() throws IOException {
        this.restorePosition();
        if (this.input.isEOF()) {
            return -1;
        }
        int b2 = this.input.read();
        if (b2 != -1) {
            ++this.position;
        } else {
            LOG.error("read() returns -1, assumed position: " + this.position + ", actual position: " + this.input.getPosition());
        }
        return b2;
    }

    @Override
    public int read(byte[] b2, int off, int len) throws IOException {
        this.restorePosition();
        if (this.input.isEOF()) {
            return -1;
        }
        int n = this.input.read(b2, off, len);
        if (n != -1) {
            this.position += (long)n;
        } else {
            LOG.error("read() returns -1, assumed position: " + this.position + ", actual position: " + this.input.getPosition());
        }
        return n;
    }

    @Override
    public long skip(long n) throws IOException {
        if (n <= 0L) {
            return 0L;
        }
        this.restorePosition();
        this.input.seek(this.position + n);
        this.position += n;
        return n;
    }
}

