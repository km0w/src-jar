/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.text;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;

public class SetTextRenderingMode
extends OperatorProcessor {
    public SetTextRenderingMode(PDFStreamEngine context) {
        super(context);
    }

    @Override
    public void process(Operator operator, List<COSBase> arguments) throws IOException {
        if (arguments.isEmpty()) {
            throw new MissingOperandException(operator, arguments);
        }
        COSBase base0 = arguments.get(0);
        if (!(base0 instanceof COSNumber)) {
            return;
        }
        COSNumber mode = (COSNumber)base0;
        int val2 = mode.intValue();
        if (val2 < 0 || val2 >= RenderingMode.values().length) {
            return;
        }
        RenderingMode renderingMode = RenderingMode.fromInt(val2);
        this.getContext().getGraphicsState().getTextState().setRenderingMode(renderingMode);
    }

    @Override
    public String getName() {
        return "Tr";
    }
}

