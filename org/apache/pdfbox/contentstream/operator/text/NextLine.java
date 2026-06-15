/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;

public class NextLine
extends OperatorProcessor {
    public NextLine(PDFStreamEngine context) {
        super(context);
    }

    @Override
    public void process(Operator operator, List<COSBase> arguments) throws IOException {
        ArrayList<COSBase> args2 = new ArrayList<COSBase>(2);
        args2.add(new COSFloat(0.0f));
        PDFStreamEngine context = this.getContext();
        args2.add(new COSFloat(-context.getGraphicsState().getTextState().getLeading()));
        context.processOperator("Td", args2);
    }

    @Override
    public String getName() {
        return "T*";
    }
}

