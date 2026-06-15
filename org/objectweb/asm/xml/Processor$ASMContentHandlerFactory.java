/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import java.io.OutputStream;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.Processor$ContentHandlerFactory;
import org.xml.sax.ContentHandler;

final class Processor$ASMContentHandlerFactory
implements Processor.ContentHandlerFactory {
    private OutputStream os;
    private final boolean computeMax;

    Processor$ASMContentHandlerFactory(OutputStream outputStream2, boolean bl) {
        this.os = outputStream2;
        this.computeMax = bl;
    }

    public final ContentHandler createContentHandler() {
        return new ASMContentHandler(this.os, this.computeMax);
    }
}

