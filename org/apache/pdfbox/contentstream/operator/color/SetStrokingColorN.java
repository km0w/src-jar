/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.color.SetStrokingColor;

public class SetStrokingColorN
extends SetStrokingColor {
    public SetStrokingColorN(PDFStreamEngine context) {
        super(context);
    }

    @Override
    public String getName() {
        return "SCN";
    }
}

