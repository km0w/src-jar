/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSBase;

public abstract class OperatorProcessor {
    private final PDFStreamEngine context;

    protected OperatorProcessor(PDFStreamEngine context) {
        this.context = context;
    }

    protected final PDFStreamEngine getContext() {
        return this.context;
    }

    public abstract void process(Operator var1, List<COSBase> var2) throws IOException;

    public abstract String getName();

    public boolean checkArrayTypesClass(List<COSBase> operands, Class<?> clazz) {
        return operands.stream().allMatch(clazz::isInstance);
    }
}

