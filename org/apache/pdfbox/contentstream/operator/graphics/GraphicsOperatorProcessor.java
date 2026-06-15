/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.graphics;

import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public abstract class GraphicsOperatorProcessor
extends OperatorProcessor {
    protected GraphicsOperatorProcessor(PDFGraphicsStreamEngine context) {
        super(context);
    }

    protected PDFGraphicsStreamEngine getGraphicsContext() {
        return (PDFGraphicsStreamEngine)this.getContext();
    }
}

