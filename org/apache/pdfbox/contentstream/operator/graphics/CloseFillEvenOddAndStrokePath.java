/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.graphics;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFGraphicsStreamEngine;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.graphics.GraphicsOperatorProcessor;
import org.apache.pdfbox.cos.COSBase;

public final class CloseFillEvenOddAndStrokePath
extends GraphicsOperatorProcessor {
    public CloseFillEvenOddAndStrokePath(PDFGraphicsStreamEngine context) {
        super(context);
    }

    @Override
    public void process(Operator operator, List<COSBase> operands) throws IOException {
        PDFStreamEngine context = this.getContext();
        context.processOperator("h", operands);
        context.processOperator("B*", operands);
    }

    @Override
    public String getName() {
        return "b*";
    }
}

