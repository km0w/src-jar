/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d;

import java.io.IOException;
import java.io.OutputStream;

public interface Document {
    public void writeTo(OutputStream var1) throws IOException;

    public boolean isCompressed();
}

