/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.contentstream.operator.color;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.contentstream.operator.color.SetNonStrokingColor;

public class SetNonStrokingColorN
extends SetNonStrokingColor {
    public SetNonStrokingColorN(PDFStreamEngine context) {
        super(context);
    }

    @Override
    public String getName() {
        return "scn";
    }
}

