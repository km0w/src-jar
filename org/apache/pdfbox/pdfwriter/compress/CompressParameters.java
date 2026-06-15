/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdfwriter.compress;

public class CompressParameters {
    public static final CompressParameters DEFAULT_COMPRESSION = new CompressParameters();
    public static final CompressParameters NO_COMPRESSION = new CompressParameters(0);
    public static final int DEFAULT_OBJECT_STREAM_SIZE = 200;
    private final int objectStreamSize;

    public CompressParameters() {
        this(200);
    }

    public CompressParameters(int objectStreamSize) {
        if (objectStreamSize < 0) {
            throw new IllegalArgumentException("Object stream size can't be a negative value");
        }
        this.objectStreamSize = objectStreamSize;
    }

    public int getObjectStreamSize() {
        return this.objectStreamSize;
    }

    public boolean isCompress() {
        return this.objectStreamSize > 0;
    }
}

